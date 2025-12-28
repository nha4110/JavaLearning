package Tutorial;
import java.util.Scanner;

public class MathTest {
    public static void main(String[] args) {
        MathTester();
        CircleCal();
    }
    public static void MathTester() {
        System.out.println(Math.max(2, 100));
        System.out.println(Math.min(1.2, 6.7));
        System.out.println(Math.sqrt(144));
    }
    public static void CircleCal() {
        // User input
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Enter 1 number:");
        int TheNumber = myScanner.nextInt();
        myScanner.close();
        // Area and circumference Cal
        double Thearea = Math.PI * Math.pow(TheNumber, 2);
        double Thecircumference = 2 * Math.PI * TheNumber;
        // output
        System.out.println("The radius is: " + TheNumber);
        System.out.println("The area is: " + Thearea);
        System.out.println("The circumference: " + Thecircumference);

    }
}
