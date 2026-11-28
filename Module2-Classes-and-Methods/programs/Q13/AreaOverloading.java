class Area {
    double area(double r) {                       // circle
        return 3.14159 * r * r;
    }

    double area(double length, double breadth) {  // rectangle
        return length * breadth;
    }

    double area(double a, double b, double c) {   // triangle, Heron's formula
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}

public class AreaOverloading {
    public static void main(String[] args) {
        Area ar = new Area();
        System.out.println("Area of circle    = " + ar.area(5));
        System.out.println("Area of rectangle = " + ar.area(8, 6));
        System.out.println("Area of triangle  = " + ar.area(3, 4, 5));
    }
}
