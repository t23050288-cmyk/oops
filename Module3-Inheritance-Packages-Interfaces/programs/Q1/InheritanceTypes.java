class Animal {
    void eat() { System.out.println("Animal eats food"); }
}

class Dog extends Animal {                      // single level
    void bark() { System.out.println("Dog barks"); }
}

class Puppy extends Dog {                       // multilevel
    void weep() { System.out.println("Puppy weeps"); }
}

class Cat extends Animal {                      // hierarchical
    void meow() { System.out.println("Cat meows"); }
}

interface Swimmer { void swim(); }
interface Flyer   { void fly(); }

class Duck implements Swimmer, Flyer {          // multiple through interfaces
    public void swim() { System.out.println("Duck swims"); }
    public void fly()  { System.out.println("Duck flies"); }
}

public class InheritanceTypes {
    public static void main(String[] args) {
        Dog d = new Dog();
        System.out.println("-- single level --");
        d.eat(); d.bark();

        Puppy p = new Puppy();
        System.out.println("-- multilevel --");
        p.eat(); p.bark(); p.weep();

        Cat c = new Cat();
        System.out.println("-- hierarchical --");
        c.eat(); c.meow();

        Duck duck = new Duck();
        System.out.println("-- hybrid (classes + interfaces) --");
        duck.swim(); duck.fly();
    }
}
