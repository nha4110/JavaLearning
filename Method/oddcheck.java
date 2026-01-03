package Method;

import java.util.Scanner;

public class oddcheck {
    public static void main(String[] args) {
        // user input
        int NumberInput = 0;
        Scanner Myobj = new Scanner(System.in);
        while (true) {
            System.out.print("Enter your number (-20000 to 20000): " );
            String input = Myobj.nextLine();
            if (input.matches("-?\\d+") && Integer.parseInt(input) != 0 && Integer.parseInt(input) >= -20000 && Integer.parseInt(input) <= 20000) {
                NumberInput = Integer.parseInt(input);
                break;
            }
            else {
                System.out.println("please enter again make sure it's a number.");
                continue;
            } 
        }
        odd(NumberInput);
        posi(NumberInput);


        Myobj.close();
    }
    public static void odd(int num) {
        System.out.println(num % 2 == 0 ? "Even" : "odd");
    }
    public static void posi(int num) {
        System.out.println(num < 0 ? "Negative" : "Positive");
    }
}
