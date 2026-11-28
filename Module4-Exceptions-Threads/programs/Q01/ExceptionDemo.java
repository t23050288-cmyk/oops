public class ExceptionDemo {
    public static void main(String[] args) {
        int a = 10, b = 0;
        try {
            int r = a / b;                        // risky line
            System.out.println("Result " + r);    // never reached
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e);
        }
        int[] marks = {40, 55, 60};
        try {
            System.out.println(marks[5]);         // only 3 elements
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e);
        }
        System.out.println("Program continues normally");
    }
}
