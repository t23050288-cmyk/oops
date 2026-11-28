class Circle {
    static final double PI = 3.14159;      // final + static constant
    final double radius;                   // final variable set once
    static int objects = 0;                // static counter

    Circle(double radius) {
        this.radius = radius;              // this -> current object
        objects++;
    }

    double area() {
        return PI * this.radius * this.radius;
    }

    static void showObjects() {
        System.out.println("Objects created = " + objects);
    }
}

public class StaticFinalThisDemo {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(7);
        System.out.println("Area 1 = " + c1.area());
        System.out.println("Area 2 = " + c2.area());
        System.out.println("PI = " + Circle.PI);
        Circle.showObjects();
    }
}
