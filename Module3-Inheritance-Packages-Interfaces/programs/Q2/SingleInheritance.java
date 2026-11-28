class Vehicle {
    int speed = 60;
    void showSpeed() { System.out.println("Vehicle speed = " + speed + " km/h"); }
}

class Car extends Vehicle {
    String brand = "Toyota";
    void showCar() {
        System.out.println("Brand = " + brand);
        System.out.println("Inherited speed = " + speed);
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Car c = new Car();
        c.showSpeed();                    // inherited method
        c.showCar();                      // own method
        System.out.println("Car IS-A Vehicle = " + (c instanceof Vehicle));
    }
}
