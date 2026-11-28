abstract class Animal {                        // abstract class
    String name;
    Animal(String name) { this.name = name; }
    abstract void sound();                     // abstract method
    void show() { System.out.println("Name: " + name); }
}

class Dog extends Animal {
    Dog(String name) { super(name); }          // super with constructor
    @Override void sound() { System.out.println(name + " barks"); }
}

class Cat extends Animal {
    Cat(String name) { super(name); }
    @Override void sound() { System.out.println(name + " meows"); }
}

public class DefineTerms {
    public static void main(String[] args) {
        Animal ref = new Dog("Tommy");         // dynamic method dispatch
        ref.show();
        ref.sound();
        ref = new Cat("Kitty");
        ref.show();
        ref.sound();
    }
}
