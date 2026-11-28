class Account {
    int accNo;
    String holder;
    double balance;

    Account() {                              // constructor 1
        this(0, "Unknown", 0.0);
        System.out.println("No-arg constructor finished");
    }

    Account(int accNo, String holder, double balance) {   // constructor 2
        this.accNo = accNo;
        this.holder = holder;
        this.balance = balance;
        System.out.println("Three-arg constructor for account " + accNo);
    }

    void show() {
        System.out.println(accNo + "  " + holder + "  " + balance);
    }
}

public class ConstructorProperties {
    public static void main(String[] args) {
        Account a1 = new Account();                       // constructor runs by itself
        Account a2 = new Account(101, "Ravi", 5000);
        a1.show();
        a2.show();
    }
}
