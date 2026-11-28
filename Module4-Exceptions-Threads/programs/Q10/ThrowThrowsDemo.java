public class ThrowThrowsDemo {
    // throws: this method warns the caller
    static void withdraw(int balance, int amount) throws Exception {
        if (amount > balance)
            throw new Exception("not enough balance");   // throw: actual object
        System.out.println("withdrawn " + amount + ", left " + (balance - amount));
    }
    public static void main(String[] args) {
        try {
            withdraw(5000, 2000);
            withdraw(5000, 9000);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println("main ends");
    }
}
