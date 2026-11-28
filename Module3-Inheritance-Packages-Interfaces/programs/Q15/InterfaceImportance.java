interface Shape {
    double PI = 3.14159;              // public static final by default
    double area();                    // public abstract by default
    double perimeter();
}

class Circle implements Shape {
    double r;
    Circle(double r) { this.r = r; }
    public double area() { return PI * r * r; }
    public double perimeter() { return 2 * PI * r; }
}

class Rectangle implements Shape {
    double l, b;
    Rectangle(double l, double b) { this.l = l; this.b = b; }
    public double area() { return l * b; }
    public double perimeter() { return 2 * (l + b); }
}

public class InterfaceImportance {
    static void report(Shape s) {         // works for every implementation
        System.out.printf("Area = %.2f, Perimeter = %.2f%n", s.area(), s.perimeter());
    }

    public static void main(String[] args) {
        report(new Circle(7));
        report(new Rectangle(4, 6));
        System.out.println("PI from interface = " + Shape.PI);
    }
}
