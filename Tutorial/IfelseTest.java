package Tutorial;
import java.util.Scanner;


public class IfelseTest {
    public static void main(String[] args) {
        Scanner myOTSC = new Scanner(System.in);
        System.out.println(" Chose the project: \n 1. project a \n 2. project b ");
        int Thechoice = myOTSC.nextInt();
        if (Thechoice != 1 && Thechoice != 2) {
            System.out.println(" Please try again with 1 or 2");
        }
        else if (Thechoice == 1 ) {
            projectA();
        }
        else if (Thechoice == 2) {
            projectB();
        }
        myOTSC.close();
    }
    public static void projectA(){
        // Input age Output child / teen / adult
        Scanner mySCA = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int Yourage = mySCA.nextInt();
        mySCA.close();
        if (Yourage <= 10) {
            System.out.println("You are a child");
        } else if (Yourage > 10 && Yourage <= 18) {
            System.out.println("You are a teenager");
        } else {
            System.out.println("You are an adult");
        }
    }
    public static void projectB(){
        // input grade output fall or not
        Scanner myGradeSC = new Scanner(System.in);
        System.out.println("Input grade: ");
        String TheGrade = myGradeSC.nextLine().toUpperCase();
        if (TheGrade.length() != 1)  {
            System.out.println("Input must be 1 Character");
        }
        else if (!(TheGrade.equals("A") || TheGrade.equals("B") || TheGrade.equals("C") || TheGrade.equals("D") || TheGrade.equals("F") )) {
            System.out.println(" Input must be A, B, C, D, F ");
        }
        // A, B, C, D, F
        else if (TheGrade.equals("A") || TheGrade.equals("B") || TheGrade.equals("C")) {
            System.out.println("Pass");
        } 
        else {
            System.out.println("Fail");
        }
        myGradeSC.close();
    }
}
