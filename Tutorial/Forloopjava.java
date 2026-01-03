package Tutorial;

import java.util.Scanner;

public class Forloopjava {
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
        // print table of a number
        for (int E = 12; E < 16; E++) {
            for (int K = 1; K < 5; K++) {
                System.out.print(E * K + " ");
            }
        }
    }
    public static void projectB(Scanner MySC) {
        // ask for N and make a loop to get the array than use that to cal the aveage
        // get N
        int sum = 0;
        
        System.out.println("Please enter the amount of number you want to find average");
        int TheN = MySC.nextInt();
        int Count = TheN;
        for (; Count != 0; Count--) {
            System.out.print("Please enter your number: \n (Press enter to confirm each number) \n ");
            int input = MySC.nextInt();
            sum += input;
        }
        System.out.println(" Your average is: " + (double)sum / TheN);
    }
}
