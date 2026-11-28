class A {
    A() { System.out.println("A() constructor"); }
    A(String msg) { System.out.println("A(String) constructor: " + msg); }
}

class B extends A {
    B() {
        super("called from B");
        System.out.println("B() constructor");
    }
}

class C extends B {
    C() {
        super();
        System.out.println("C() constructor");
    }
}

public class ConstructorOrder {
    public static void main(String[] args) {
        System.out.println("Creating object of C");
        C obj = new C();
        System.out.println("Object of C ready");
    }
}
