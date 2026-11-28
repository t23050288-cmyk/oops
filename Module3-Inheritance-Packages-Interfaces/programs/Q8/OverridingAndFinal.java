class Parent {
    final void show() { System.out.println("final show() of Parent"); }
    void display() { System.out.println("display() of Parent"); }
}

class Child extends Parent {
    // void show() { }   // COMPILE ERROR: show() in Child cannot override show()
    //                   // in Parent; overridden method is final

    @Override
    void display() { System.out.println("display() of Child, overridden"); }
}

public class OverridingAndFinal {
    public static void main(String[] args) {
        Parent p = new Child();
        p.display();          // Child version
        p.show();             // final method of Parent, inherited as it is
    }
}
