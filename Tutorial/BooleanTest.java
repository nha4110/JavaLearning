package Tutorial;
import java.util.Scanner;

public class BooleanTest {
    public static void main(String[] args) {
        ProjectA();
        ProjectB();
    }
    public static void ProjectA() {
        boolean H = true;
        int X = 2;
        int I = 12;
        System.out.println(H);
        System.out.println(X > I);
    }
    public static void ProjectB() {
        // user input
        Scanner ScOjc = new Scanner(System.in);
        System.out.println("Please enter your username: ");
        String Username = ScOjc.nextLine();
        System.out.println("Enter your password: ");
        String Password = ScOjc.nextLine();
        System.out.println("Please re-enter password: ");
        String RePassword = ScOjc.nextLine();
        ScOjc.close();
        // return
        System.out.println("Your username is: " + Username);
        System.out.println(Password.equals(RePassword) ? "You re-enter it correctly Pass" : "Your password re-enter didn't match Fail");
    }
}
