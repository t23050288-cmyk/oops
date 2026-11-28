class Vehicle {
    int maxSpeed = 200;

    Vehicle() { System.out.println("Vehicle constructor runs"); }

    void start() { System.out.println("Vehicle starts with a key"); }
}

class Car extends Vehicle {
    int maxSpeed = 150;

    Car() {
        super();                                   // use 1: parent constructor
        System.out.println("Car constructor runs");
    }

    void showSpeed() {
        System.out.println("Car maxSpeed    = " + maxSpeed);
        System.out.println("Vehicle maxSpeed = " + super.maxSpeed);   // use 2: parent field
    }

    @Override
    void start() {
        super.start();                             // use 3: parent method
        System.out.println("Car starts with a button");
    }
}

public class SuperDemo {
    public static void main(String[] args) {
        Car c = new Car();
        c.showSpeed();
        c.start();
    }
}
