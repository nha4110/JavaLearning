package Tutorial;
public class operator {
    public static void main(String[] args) {
        projectA();
        projectB();
    }
    public static void projectA() {
        int X = 5;
        int Y = 6;
        // Add, subtract, multiply, divide
        // compare 2 number
        System.out.println((X > Y) + "" + (X == Y) + "" + (X < Y));
        // Add
        System.out.println(X + Y);
        // subtract
        System.out.println(X - Y);
        // multi
        System.out.println(X * Y);
        // divide
        System.out.println(X / Y);
    }
    public static void projectB() {
        // Salary Calculator
        int basicsalary = 6000000;
        // Salary bonus
        int PercentageBonus = 25;
        int HardBonus = 300000;
        // Tax
        int Tax = 10;
        // calculate persent
        int FinalBonus = HardBonus + (basicsalary * PercentageBonus / 100);
        int TaxSalary = (basicsalary + FinalBonus) * Tax / 100;
        int Netsalary = basicsalary + FinalBonus - TaxSalary;
        System.out.println(String.format("%,d", Netsalary ) + " Dong"); // String.format"%,d", is use to made the output #,###,###
    }
}
