class Animal {
    void sound() { System.out.println("Animal makes a sound"); }
}

class Dog extends Animal {
    @Override
    void sound() {
        super.sound();                        // parent version first
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() { System.out.println("Cat meows"); }
}

public class OverridingDemo {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
        a = new Cat();
        a.sound();
        Animal plain = new Animal();
        plain.sound();
    }
}
