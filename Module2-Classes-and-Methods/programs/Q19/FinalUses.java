class Parent {
    final void show() {                 // final method
        System.out.println("final method called, cannot be overridden");
    }
}

class Child extends Parent {            // inherits show(), but cannot override it
}

final class Locked {                    // final class
    void message() {
        System.out.println("final class used, cannot be extended");
    }
}

public class FinalUses {
    static final double PI = 3.14159;   // final static constant

    static void display(final int x) {  // final parameter
        // x = x + 1;                   // ERROR: cannot assign to final parameter
        System.out.println("final parameter value = " + x);
    }

    public static void main(String[] args) {
        final int MAX = 100;            // final local variable
        // MAX = 200;                   // ERROR: cannot assign a value to final variable

        System.out.println("final variable MAX = " + MAX);
        System.out.println("static final PI = " + PI);

        Child c = new Child();
        c.show();

        Locked l = new Locked();
        l.message();

        display(50);
    }
}
