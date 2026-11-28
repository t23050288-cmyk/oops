abstract class Shape {
    abstract double area();                       // abstract method, no body
    void describe() {                             // concrete method
        System.out.printf("Area = %.2f%n", area());
    }
}

class Circle extends Shape {
    double r;
    Circle(double r) { this.r = r; }
    double area() { return 3.14159 * r * r; }
}

class Rectangle extends Shape {
    double l, b;
    Rectangle(double l, double b) { this.l = l; this.b = b; }
    double area() { return l * b; }
}

public class AbstractDemo {
    public static void main(String[] args) {
        Shape s = new Circle(3);
        s.describe();
        s = new Rectangle(4, 5);
        s.describe();
        // Shape x = new Shape();   // ERROR: Shape is abstract, cannot be instantiated
    }
}
