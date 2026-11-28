interface Printable {
    int COPIES = 2;                     // variable in interface: public static final
    void print();
}

interface Showable { void show(); }

interface Both extends Printable, Showable { }      // interface inheritance

class Demo implements Both {
    public void print() { System.out.println("print() called, copies = " + COPIES); }
    public void show()  { System.out.println("show() called"); }

    interface Inner { void innerShow(); }            // nested interface
}

class InnerImpl implements Demo.Inner {
    public void innerShow() { System.out.println("innerShow() of nested interface"); }
}

public class InterfaceTerms {
    public static void main(String[] args) {
        Printable p = new Demo();        // interface reference
        p.print();

        Both b = new Demo();             // multiple inheritance of interfaces
        b.print();
        b.show();

        Demo.Inner i = new InnerImpl();  // nested interface reference
        i.innerShow();

        System.out.println("COPIES = " + Printable.COPIES);
    }
}
