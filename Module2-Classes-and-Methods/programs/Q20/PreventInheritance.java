final class FinalClass {                       // cannot be extended
    void message() {
        System.out.println("Object of final class is created");
    }
}

// class TryExtend extends FinalClass { }      // ERROR: cannot inherit from final class

class Base {
    final void rule() {                        // cannot be overridden
        System.out.println("final method of Base is called");
    }
}

class Derived extends Base {
    // void rule() { }                         // ERROR: rule() in Derived cannot override rule() in Base
}

public class PreventInheritance {
    public static void main(String[] args) {
        FinalClass f = new FinalClass();
        f.message();

        Derived d = new Derived();
        d.rule();                              // inherited final method works
    }
}
