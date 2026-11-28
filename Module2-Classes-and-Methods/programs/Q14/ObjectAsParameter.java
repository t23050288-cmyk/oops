class Box {
    double width, height, depth;

    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    double volume() {
        return width * height * depth;
    }

    boolean isSame(Box other) {                 // object passed as parameter
        return this.volume() == other.volume();
    }

    Box bigger(Box other) {                     // object returned
        if (this.volume() >= other.volume())
            return this;
        else
            return other;
    }
}

public class ObjectAsParameter {
    public static void main(String[] args) {
        Box b1 = new Box(4, 5, 6);
        Box b2 = new Box(10, 2, 6);
        Box b3 = new Box(2, 2, 2);

        System.out.println("Volume of b1 = " + b1.volume());
        System.out.println("Volume of b2 = " + b2.volume());
        System.out.println("b1 and b2 have same volume: " + b1.isSame(b2));

        Box big = b1.bigger(b3);
        System.out.println("Bigger box volume = " + big.volume());
    }
}
