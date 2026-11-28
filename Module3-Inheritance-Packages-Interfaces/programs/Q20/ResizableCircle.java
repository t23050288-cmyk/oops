interface Resizable {
    void resize(int radius);
}

class Circle implements Resizable {
    private int radius;

    Circle(int radius) { this.radius = radius; }

    public void resize(int radius) {
        System.out.println("Old radius = " + this.radius);
        this.radius = radius;
        System.out.println("New radius = " + this.radius);
    }

    double area() { return 3.14 * radius * radius; }
}

public class ResizableCircle {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        System.out.println("Area before resize = " + c.area());

        Resizable r = c;
        r.resize(8);

        System.out.println("Area after resize  = " + c.area());
    }
}
