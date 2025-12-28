package Tutorial;
public class castring {
    public static void main(String[] args) {
        projectA();
        projectB();
        projectC();
    }
    public static void projectA() {
    int a = 10;
    double b=a;
        System.out.println("Integer to Double Casting:" + b);
        System.out.println("Integer value: " + a);
    }
    public static void projectB() {
    double MyD = 9.99;
    int MyI = (int) MyD;
        System.out.println("Double to Integer Casting:" + MyI);
        System.out.println("Double value: " + MyD);
    }
    public static void projectC() {
    /*Tasks:

    Item price (double)

    Quantity (int)

    Total cost (cast where needed)

    Show final bill */
    // item price
    String banana = " banana ";
    String apple = " apple ";
    String meat = " meat ";
    String water  = " water ";
    String priceat = "each price at: ";
    double bananaPrice = 1.25;
    double applePrice = 0.75;
    double meatPrice = 5.50;
    double waterPrice = 0.99;
    // quantity
    int bananaQty = 4;
    int appleQty = 6;
    int meatQty = 2;
    int waterQty = 3;
    // total cost
    double TotalCost = (bananaPrice * bananaQty) + (applePrice * appleQty) + (meatPrice * meatQty) + (waterPrice * waterQty);
    //  bill
    System.out.println("Shop at Store A Item inclube:");
    System.out.println( bananaQty + banana + priceat + bananaPrice);
    System.out.println( appleQty + apple + priceat + applePrice);
    System.out.println( meatQty + meat + priceat + meatPrice);
    System.out.println( waterQty + water + priceat + waterPrice);
    System.out.println("Total bill: " + TotalCost);
    }
}

