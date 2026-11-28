class Outer {
    private int x = 10;
    static int y = 20;

    static class StaticNested {                 // static nested class
        void show() {
            System.out.println("Static nested class, y = " + y);
        }
    }

    class Inner {                               // non-static inner class
        void show() {
            System.out.println("Inner class, private x = " + x);
        }
    }

    interface Greeting {                        // nested interface
        void greet();
    }
}

class GreetImpl implements Outer.Greeting {
    public void greet() {
        System.out.println("Nested interface implemented by another class");
    }
}

public class NestedInnerClasses {
    public static void main(String[] args) {
        Outer.StaticNested sn = new Outer.StaticNested();   // no outer object needed
        sn.show();

        Outer outer = new Outer();
        Outer.Inner in = outer.new Inner();                 // needs outer object
        in.show();

        Outer.Greeting g = new GreetImpl();
        g.greet();
    }
}
