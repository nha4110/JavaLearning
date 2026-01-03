package Tutorial;

import java.util.Scanner;

public class SwitchTest {
    public static void main(String[] args) {
        Scanner MySC = new Scanner(System.in);
        System.out.println(" Chose the project: \n 1. project a \n 2. project b ");
        int Thechoice = MySC.nextInt();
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
        // Input number 1–7 Output day name
        System.out.println("Enter a number from 1-7: ");
        int CalNum = MySC.nextInt();
        switch (CalNum) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Please retry and enter 1 letter from 1-7");
        }

    }
    public static void projectB(Scanner MySC) {
        System.out.println("Enter 2 number: \n Press enter to confirm each number");
        int FirstNum = MySC.nextInt();
        int SecondNum = MySC.nextInt();
        System.out.println("Please Chose 1 out of 4 option below to calculate your number \n 1.Add \n 2.Subtract \n 3.Multiply \n 4.Divide");
        int UserChoice = MySC.nextInt();
        switch (UserChoice) {
            case 1:
                System.out.println(FirstNum + SecondNum);
                break;
            case 2:
                System.out.println(FirstNum - SecondNum);
                break;
            case 3:
                System.out.println(FirstNum * SecondNum);
                break;
            case 4:
                if (SecondNum != 0) {
                       System.out.println(FirstNum / SecondNum);    
                } else {
                    System.out.println("Error 0 can't be Divide");
                }
                break;
            default:
                System.out.println("Please retry later. Make sure to chose 1 - 4");
            break;
        }
    }
}
