class DivideByZeroException extends Exception {
    DivideByZeroException(String msg) {
        super(msg);
    }
}
public class DivisionCustomDemo {
    static int divide(int a, int b) throws DivideByZeroException {
        if (b == 0)
            throw new DivideByZeroException("Cannot divide " + a + " by zero");
        return a / b;
    }
    public static void main(String[] args) {
        int[][] pairs = {{20, 4}, {20, 0}};
        for (int[] p : pairs) {
            try {
                System.out.println("answer = " + divide(p[0], p[1]));
            } catch (DivideByZeroException e) {
                System.out.println("Caught: " + e.getMessage());
            } finally {
                System.out.println("finally: attempt finished");
            }
        }
    }
}
