class Shape {
    void draw() { System.out.println("Drawing a general shape"); }
}

class Circle extends Shape {
    @Override void draw() { System.out.println("Drawing a circle"); }
}

class Rectangle extends Shape {
    @Override void draw() { System.out.println("Drawing a rectangle"); }
}

class Triangle extends Shape {
    @Override void draw() { System.out.println("Drawing a triangle"); }
}

public class DynamicDispatch {
    public static void main(String[] args) {
        Shape[] shapes = { new Shape(), new Circle(), new Rectangle(), new Triangle() };
        for (Shape s : shapes) {
            s.draw();                 // decided at run time
        }
    }
}
