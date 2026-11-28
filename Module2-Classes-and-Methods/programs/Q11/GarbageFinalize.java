class Demo {
    String name;

    Demo(String name) {
        this.name = name;
        System.out.println("Object created: " + name);
    }

    protected void finalize() {              // called by JVM before object is removed
        System.out.println("finalize() called for " + name);
    }
}

public class GarbageFinalize {
    public static void main(String[] args) {
        Demo d1 = new Demo("A");
        Demo d2 = new Demo("B");

        d1 = null;               // object A is now eligible for garbage collection
        System.gc();             // request the JVM to collect garbage

        System.out.println("d2 is still in use: " + d2.name);
        d2 = null;
        System.gc();

        System.out.println("End of main method");
    }
}
