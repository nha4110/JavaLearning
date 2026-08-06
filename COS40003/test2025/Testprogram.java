package test2025;

import java.text.SimpleDateFormat;
import java.util.*;

// Log entry data structure
class LogEntry {
    enum Category { INFO, WARNING, ERROR }

    long timestamp;
    Category category;
    String message;

    public LogEntry(long timestamp, Category category, String message) {
        this.timestamp = timestamp;
        this.category = category;
        this.message = message;
    }
}

// Custom Thread-Safe Bounded Queue without using Java's BlockingQueue
class CustomBoundedBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;
    private boolean finished = false;

    public CustomBoundedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void produce(T item) throws InterruptedException {
        while (queue.size() == capacity) {
            wait(); // Block producer if buffer is full (prevents busy waiting)
        }
        queue.add(item);
        notifyAll(); // Wake up waiting consumers
    }

    public synchronized T consume() throws InterruptedException {
        while (queue.isEmpty() && !finished) {
            wait(); // Block consumer if buffer is empty
        }
        if (queue.isEmpty() && finished) {
            return null; // Signal consumer to terminate
        }
        T item = queue.poll();
        notifyAll(); // Wake up waiting producers
        return item;
    }

    public synchronized void setFinished() {
        this.finished = true;
        notifyAll(); // Wake up any waiting threads so they can exit
    }
}

public class Testprogram {

    // Shared statistics counters
    private static int totalInfo = 0;
    private static int totalWarning = 0;
    private static int totalError = 0;
    private static final Object statLock = new Object();

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting LogProcessor demo with 2 producers for 5s... -----------------------------");

        CustomBoundedBuffer<LogEntry> rawBuffer = new CustomBoundedBuffer<>(50);
        CustomBoundedBuffer<LogEntry> filteredBuffer = new CustomBoundedBuffer<>(50);

        // 1. Producer Threads
        Thread p1 = new Thread(new Producer("Producer-1", rawBuffer));
        Thread p2 = new Thread(new Producer("Producer-2", rawBuffer));

        // 2. Filter Thread
        Thread filterThread = new Thread(new FilterTask(rawBuffer, filteredBuffer));

        // 3. Sorter Thread
        Thread sorterThread = new Thread(new SorterTask(filteredBuffer));

        p1.start();
        p2.start();
        filterThread.start();
        sorterThread.start();

        // Wait for producers to complete 5 seconds of log generation
        p1.join();
        p2.join();
        rawBuffer.setFinished();

        // Wait for filter to finish processing raw logs
        filterThread.join();
        filteredBuffer.setFinished();

        // Wait for sorter to finish printing remaining logs
        sorterThread.join();

        // Output final stats
        System.out.println("Final statistics:");
        System.out.println("Processed INFO = " + totalInfo);
        System.out.println("Processed WARNING = " + totalWarning);
        System.out.println("Processed ERROR = " + totalError);
    }

    // Producer Runnable
    static class Producer implements Runnable {
        private final String name;
        private final CustomBoundedBuffer<LogEntry> buffer;
        private final Random random = new Random();

        public Producer(String name, CustomBoundedBuffer<LogEntry> buffer) {
            this.name = name;
            this.buffer = buffer;
        }

        @Override
        public void run() {
            long startTime = System.currentTimeMillis();
            int messageCounter = 1;

            // Continuously generate logs for 5 seconds
            while (System.currentTimeMillis() - startTime < 5000) {
                try {
                    long now = System.currentTimeMillis();
                    LogEntry.Category category = getRandomCategory();
                    String msg = name + " message " + messageCounter + ".";

                    buffer.produce(new LogEntry(now, category, msg));
                    messageCounter++;

                    Thread.sleep(200); // 0.2 second generation interval
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        // 60% INFO, 30% WARNING, 10% ERROR
        private LogEntry.Category getRandomCategory() {
            int rand = random.nextInt(100);
            if (rand < 60) return LogEntry.Category.INFO;
            if (rand < 90) return LogEntry.Category.WARNING;
            return LogEntry.Category.ERROR;
        }
    }

    // Filter Runnable
    static class FilterTask implements Runnable {
        private final CustomBoundedBuffer<LogEntry> inBuffer;
        private final CustomBoundedBuffer<LogEntry> outBuffer;

        public FilterTask(CustomBoundedBuffer<LogEntry> inBuffer, CustomBoundedBuffer<LogEntry> outBuffer) {
            this.inBuffer = inBuffer;
            this.outBuffer = outBuffer;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    LogEntry log = inBuffer.consume();
                    if (log == null) break;

                    synchronized (statLock) {
                        if (log.category == LogEntry.Category.INFO) totalInfo++;
                        else if (log.category == LogEntry.Category.WARNING) totalWarning++;
                        else if (log.category == LogEntry.Category.ERROR) totalError++;
                    }

                    // Discard INFO logs, forward WARNING and ERROR
                    if (log.category != LogEntry.Category.INFO) {
                        outBuffer.produce(log);
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // Sorter Runnable
    static class SorterTask implements Runnable {
        private final CustomBoundedBuffer<LogEntry> inBuffer;
        private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

        public SorterTask(CustomBoundedBuffer<LogEntry> inBuffer) {
            this.inBuffer = inBuffer;
        }

        @Override
        public void run() {
            List<LogEntry> batch = new ArrayList<>();
            long lastFlushTime = System.currentTimeMillis();

            try {
                while (true) {
                    LogEntry log = inBuffer.consume();

                    if (log != null) {
                        batch.add(log);
                    }

                    // Flush and print every 1 second or when production ends
                    long now = System.currentTimeMillis();
                    if (now - lastFlushTime >= 1000 || (log == null && !batch.isEmpty())) {
                        flushLogs(batch);
                        lastFlushTime = now;
                    }

                    if (log == null) break;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private void flushLogs(List<LogEntry> batch) {
            if (batch.isEmpty()) return;

            // Sort logs chronologically by timestamp
            batch.sort(Comparator.comparingLong(l -> l.timestamp));

            for (LogEntry log : batch) {
                Date date = new Date(log.timestamp);
                System.out.println("[" + sdf.format(date) + "][" + log.category + "] " + log.message);
            }
            System.out.println("-----------------------------");

            batch.clear(); // Discard logs after outputting
        }
    }
}