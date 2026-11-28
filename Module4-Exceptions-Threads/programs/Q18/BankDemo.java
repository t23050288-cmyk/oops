class MinimumBalanceException extends Exception {
    MinimumBalanceException(String msg) {
        super(msg);
    }
}
class Account {
    private int balance;
    private final int MIN = 1000;
    Account(int balance) { this.balance = balance; }
    void withdraw(int amount) throws MinimumBalanceException {
        if (balance - amount < MIN)
            throw new MinimumBalanceException(
                "Cannot withdraw " + amount + ". Balance " + balance + " would fall below minimum " + MIN);
        balance = balance - amount;
        System.out.println("Withdrawn " + amount + ", balance " + balance);
    }
}
public class BankDemo {
    public static void main(String[] args) {
        Account acc = new Account(5000);
        try {
            acc.withdraw(2000);
            acc.withdraw(4000);          // would leave 1000-1000 = below min
        } catch (MinimumBalanceException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
        System.out.println("Thank you for banking with us");
    }
}
