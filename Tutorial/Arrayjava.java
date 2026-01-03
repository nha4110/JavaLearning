package Tutorial;

import java.util.Scanner;

public class Arrayjava {
    public static void main(String[] args) {
        Scanner MySC = new Scanner(System.in);
        System.out.print(" Chose the project: \n 1. project a \n 2. project b \n");
        while (true) {
            System.out.print("=> ");
            String Thechoice = MySC.nextLine();
            boolean thevaidchoice = Thechoice.matches("1|2");
            if (!thevaidchoice) {
                System.out.println("please enter ether 1 or 2. ");
                continue;
            }  
            else if (Thechoice.equals("1")) {
                projectA(MySC);
            }
            else {
                projectB(MySC);
            } break;
            } MySC.close();
    }

    public static void projectA(Scanner MySC) {
        // store and print 5 array
        int[] storeinputint = {10, 20, 30, 69, 67};
        for (int i = 0; i < storeinputint.length; i++ ) {
            System.out.println(storeinputint[i]);
        }
    }
    public static void projectB(Scanner MySC) {
        // get the number of score and get the enter score and find the highest and lowest score and the avage
        // store
        int N = -1;
        int count = -1;
        int arrayC = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int average = 0;
        // number of score
        while (true) {
            System.out.print("Please enter the number of grade: ");
            String NGrade = MySC.nextLine();
            boolean Nvaild = NGrade.matches("\\d+");
            if (!Nvaild) {
                System.out.println("Wrong please enter a number.");
                continue;
            }
            else if (NGrade.equals("0")) {
                System.err.println("Please enter a number that is other than 0.");
                continue;
            }
            else {
                N = Integer.parseInt(NGrade);
                count = N;
                break;
            }
        }
        int[] StudentScore = new int[N];
        // entering each score
        while (count > 0) {
            System.out.println("Enter your grade: ");
            String userinputgrade = MySC.nextLine();
            boolean Gradevaild = userinputgrade.matches("\\d+") ;
            if (!Gradevaild) {
                System.out.println("Please enter a number as a grade.");
                continue;
            }
            else {
                int ScoreInput = Integer.parseInt(userinputgrade);
                StudentScore[arrayC] = ScoreInput;
                arrayC++;
                count--;
            }
        }
        // finding the highest grade
        for (int i = 0;i < StudentScore.length; i++) {
            if (highest < StudentScore[i]) {
                highest = StudentScore[i]; 
            }
        }
        // finding the lowest grade
        for (int i = 0; i < StudentScore.length; i++) {
            if (lowest > StudentScore[i]) {
                lowest = StudentScore[i];
            }
        }
        // The avage score
        for (int i = 0; i < StudentScore.length; i++) {
            average += StudentScore[i];
        } 

        System.out.println("The highest grade: " + highest);
        System.out.println("The lowest grade: " + lowest);
        System.out.println("The average score: " + (double)average/StudentScore.length );
    }    
}
