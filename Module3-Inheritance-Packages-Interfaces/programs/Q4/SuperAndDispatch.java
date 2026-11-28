class Mobile {
    String display = "9 inch display";
    void show() { System.out.println("Mobile: " + display); }
}

class Samsung extends Mobile {
    String display = "7 inch display";

    Samsung() {
        super();                                   // parent constructor
        System.out.println("Samsung object created");
    }

    @Override
    void show() {
        super.show();                              // parent method
        System.out.println("Samsung: " + display);
        System.out.println("Parent field through super: " + super.display);
    }
}

class Apple extends Mobile {
    @Override
    void show() { System.out.println("Apple: 7.5 inch display"); }
}

public class SuperAndDispatch {
    public static void main(String[] args) {
        Mobile ref;                                // superclass reference
        ref = new Mobile();
        ref.show();
        ref = new Samsung();                       // which show() runs?
        ref.show();
        ref = new Apple();
        ref.show();
    }
}
