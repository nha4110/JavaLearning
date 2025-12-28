package Tutorial;
public class VariablesDeclare {
    public static void main(String[] args) {
        first(args);
        second(args);
    }
    public static void first(String[] args) {
        System.out.println("Variable Declaration and Initialization:");
        int firstInt = 25;
        double firstDouble = 12.99;
        char firstChar = 'H';
        boolean firstBoolean = false;
        String firstString = "Hello, Java!";
        System.out.println(firstInt + "\n" + firstDouble + "\n" + firstChar + "\n" + firstBoolean + "\n" + firstString);
    /* Tasks 1:

        Create variables: int, double, char, boolean, String
        Print each value
    */
    }
    public static void second(String[] args) {
        System.out.println("Profile Information:");
        String name = "Nha4110";
        int age = 20;
        double height = 5.8;
        String Status = "College Student";
        System.out.println("*****************************************");
        System.out.println("* Name: " + name + "                         *");
        System.out.println("* Age: " + age + "                               *");
        System.out.println("* Height: " + height + "                           *");
        System.out.println("* Status: " + Status + "               *");
        System.out.println("*****************************************");
    /* Task 2:
        Store name, age, height, student status
        Print a formatted “profile” */
    }
}
