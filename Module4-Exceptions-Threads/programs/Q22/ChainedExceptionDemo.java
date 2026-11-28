public class ChainedExceptionDemo {
    static void lowLevel() {
        int[] a = new int[2];
        System.out.println(a[5]);            // causes ArrayIndexOutOfBounds
    }
    static void highLevel() {
        try {
            lowLevel();
        } catch (ArrayIndexOutOfBoundsException e) {
            // wrap the real cause inside a new exception
            throw new RuntimeException("Failed while reading record", e);
        }
    }
    public static void main(String[] args) {
        try {
            highLevel();
        } catch (RuntimeException e) {
            System.out.println("Outer: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
