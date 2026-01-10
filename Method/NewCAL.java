package Method;

public class NewCAL {
    // add int int and dou dou
    // Area of square, Area of rectangle, Area of circle
    public static void main(String[] args) {
        System.out.println(MyMethod1(8, 8));
        System.out.println(Mysquare(9));
        System.out.println(MyRECTANGLE(5, 10));
        System.out.println(MyCircle(9));
    }
    static int MyMethod1(int x, int y) {
        return x + y;
    }
    static double Mysquare(double z) {
        return Math.pow(z, 2);
    }
    static int MyRECTANGLE (int l, int w) {
        return l * w;
    }
    static double MyCircle (double r) {
        return Math.PI*Math.pow(r, 2);
    }
}
