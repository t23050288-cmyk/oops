class Box {
    double width;                 // instance variable
    double height;
    double depth;

    Box(double w, double h, double d) {    // constructor
        width = w;
        height = h;
        depth = d;
    }

    double volume() {             // method
        return width * height * depth;
    }
}

public class GeneralFormOfClass {
    public static void main(String[] args) {
        Box b1 = new Box(10, 20, 15);   // declaring an object
        Box b2 = b1;                    // assigning reference variable
        System.out.println("Volume of b1 = " + b1.volume());
        System.out.println("Volume of b2 = " + b2.volume());
        System.out.println("b1 and b2 point to the same object: " + (b1 == b2));
    }
}
