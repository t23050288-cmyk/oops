public class RecursionFactorial {
    static long fact(int n) {
        if (n == 0 || n == 1)          // base case
            return 1;
        return n * fact(n - 1);        // recursive call
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 6; i++) {
            System.out.println("Factorial of " + i + " = " + fact(i));
        }
    }
}
