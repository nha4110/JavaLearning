package Tutorial;

import java.util.Scanner;

public class BreakandContinue {
    public static void main(String[] args) {
        Scanner MySC = new Scanner(System.in);
        System.out.println(" Chose the project: \n 1. project a \n 2. project b ");
        int Thechoice = MySC.nextInt();
        MySC.nextLine();
        if (Thechoice != 1 && Thechoice != 2) {
            System.out.println(" Please try again with 1 or 2");
        }
        else if (Thechoice == 1 ) {
            projectA(MySC);
        }
        else if (Thechoice == 2) {
            projectB(MySC);
        }
        MySC.close();
    }
    public static void projectA(Scanner MySC) {
        // skip num 5 and stop and 10
        for ( int i=0 ; i < 15 ; i++) {
            if (i == 5) {
                continue;
            } else if (i == 10) {
                break;
            }
            System.out.println(i);
        }
    }
    public static void projectB(Scanner MySC) {
        // correct pin exit loop incorrect continue
        int PinInput = -1;
        int pass = 1234;
        int Count = 0;
        for (; Count < 100; Count++) {
            System.out.print("Please enter the 4 pin number: ");
            String PinAttempt = MySC.nextLine();
            boolean vaild = PinAttempt.length() == 4 && PinAttempt.matches("\\d{4}");
            if (!vaild) {
                System.out.println("The pin is wrong \n Please enter a 4 number pin.");
                continue;
            } 
            PinInput = Integer.parseInt(PinAttempt);
            if (PinInput == pass) {
                System.out.println("You have enter the correct pin.");
                break;
            } 
            else {
                System.out.println(" you have enter the wrong pin");
            }
        }
    }
}
