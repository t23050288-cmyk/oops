class Test {
    interface Yes {                       // nested inside a class
        void show();
    }
}

interface Outer {
    void outerShow();
    interface Inner {                     // nested inside an interface
        void innerShow();
    }
}

class Testing implements Test.Yes {
    public void show() { System.out.println("show() of Test.Yes"); }
}

class OuterImpl implements Outer, Outer.Inner {
    public void outerShow() { System.out.println("outerShow() of Outer"); }
    public void innerShow() { System.out.println("innerShow() of Outer.Inner"); }
}

public class NestedInterface {
    public static void main(String[] args) {
        Test.Yes obj = new Testing();
        obj.show();

        OuterImpl o = new OuterImpl();
        o.outerShow();
        Outer.Inner in = o;
        in.innerShow();
    }
}
