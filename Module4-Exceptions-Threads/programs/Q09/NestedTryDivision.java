public class NestedTryDivision {
    static void divide(String s1, String s2) {
        try {
            int a = Integer.parseInt(s1);
            int b = Integer.parseInt(s2);
            try {
                System.out.println(a + " / " + b + " = " + (a / b));
            } catch (ArithmeticException e) {
                System.out.println("divide by zero");
            }
        } catch (NumberFormatException e) {
            System.out.println("Incorrect argument type");
        }
    }
    public static void main(String[] args) {
        divide("10", "4");
        divide("10", "0");
        divide("10", "aa");
    }
}
