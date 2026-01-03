package Tutorial;

import java.util.Scanner;

public class Whilejava {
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
        // print number from 1 - 10 using while loop
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }
    }
    public static void projectB(Scanner MySC) {
        // Correct pass
        int Attempt = 0;
        String pass = "bruh";
        // login
        System.out.println("Welcome back nha4110:");
        while (Attempt < 3) {
            System.out.println("  please enter your password: ");
            String Userpass = MySC.nextLine();
            if (!Userpass.equals(pass)) {
                System.out.println("Please try again");
                Attempt++;
            }
            else {
                System.out.println("Login successful");
                break;
            }
        }
    }
}
