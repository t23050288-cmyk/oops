public class NullArithmeticDemo {
    static int lengthOf(String s) {
        return s.length();          // NullPointerException if s is null
    }
    public static void main(String[] args) {
        String name = null;
        try {
            System.out.println(lengthOf(name));
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
        int total = 100, count = 0;
        try {
            System.out.println(total / count);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
        System.out.println("program continues");
    }
}
