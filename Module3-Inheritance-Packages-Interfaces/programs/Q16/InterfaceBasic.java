interface Vehicle {
    int WHEELS = 4;              // public static final
    void start();                // public abstract
    void stop();
}

class Car implements Vehicle {
    public void start() { System.out.println("Car starts"); }
    public void stop()  { System.out.println("Car stops"); }
}

class Bike implements Vehicle {
    public void start() { System.out.println("Bike starts with kick"); }
    public void stop()  { System.out.println("Bike stops"); }
}

public class InterfaceBasic {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
        v.stop();
        v = new Bike();
        v.start();
        v.stop();
        System.out.println("WHEELS = " + Vehicle.WHEELS);
    }
}
