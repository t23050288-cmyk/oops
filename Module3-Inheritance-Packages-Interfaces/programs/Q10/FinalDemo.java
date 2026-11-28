class Bank {
    final double RATE = 6.5;                       // final variable
    final void rules() { System.out.println("Follow the bank rules"); }   // final method
    void showRate() { System.out.println("Rate = " + RATE + " %"); }
}

class MyBank extends Bank {
    // void rules() { }        // ERROR: overridden method is final
    // RATE = 7.0;             // ERROR: cannot assign a value to final variable
}

final class Locked {                               // final class
    void show() { System.out.println("Object of a final class"); }
}

// class Copy extends Locked { }   // ERROR: cannot inherit from final Locked

public class FinalDemo {
    public static void main(String[] args) {
        MyBank b = new MyBank();
        b.showRate();
        b.rules();
        Locked l = new Locked();
        l.show();
    }
}
