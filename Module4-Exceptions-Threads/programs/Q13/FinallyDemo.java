public class FinallyDemo {
    static int divide(int x) {
        try {
            int r = 10 / x;
            return r;
        } catch (ArithmeticException e) {
            System.out.println("catch: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("finally runs for x = " + x);
        }
    }
    public static void main(String[] args) {
        System.out.println("returned " + divide(2));
        System.out.println("returned " + divide(0));
        System.out.println("main ends");
    }
}
