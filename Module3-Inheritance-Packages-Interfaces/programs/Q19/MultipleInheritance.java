interface Father { void habits(); }
interface Mother { void cooking(); }

class Child implements Father, Mother {        // two parents, one class
    public void habits()  { System.out.println("Child follows father's habits"); }
    public void cooking() { System.out.println("Child learns mother's cooking"); }
}

interface A { void m1(); }
interface B extends A { void m2(); }           // interface inherits interface

class AB implements B {
    public void m1() { System.out.println("m1() implemented"); }
    public void m2() { System.out.println("m2() implemented"); }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Child c = new Child();
        c.habits();
        c.cooking();

        Father f = c;
        f.habits();

        B b = new AB();
        b.m1();
        b.m2();
    }
}
