class Calculator {                                 // overloading: same class
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
    int add(int a, int b, int c) { return a + b + c; }
}

class Shape {                                      // overriding: parent child
    double area() { return 0; }
}

class Circle extends Shape {
    double r = 2;
    @Override double area() { return 3.14 * r * r; }
}

class Square extends Shape {
    double side = 3;
    @Override double area() { return side * side; }
}

public class OverloadOverride {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("add(2,3)       = " + c.add(2, 3));
        System.out.println("add(2.5,3.5)   = " + c.add(2.5, 3.5));
        System.out.println("add(1,2,3)     = " + c.add(1, 2, 3));

        Shape s = new Circle();
        System.out.println("Circle area    = " + s.area());
        s = new Square();
        System.out.println("Square area    = " + s.area());
    }
}
