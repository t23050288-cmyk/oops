class SHAPE {
    void DRAW()   { System.out.println("SHAPE   : DRAW"); }
    void ERASE()  { System.out.println("SHAPE   : ERASE"); }
    double AREA() { return 0; }
}

class CIRCLE extends SHAPE {
    double r;
    CIRCLE(double r) { this.r = r; }
    @Override void DRAW()   { System.out.println("CIRCLE  : DRAW, radius " + r); }
    @Override void ERASE()  { System.out.println("CIRCLE  : ERASE, radius " + r); }
    @Override double AREA() { return 3.14 * r * r; }
}

class TRIANGLE extends SHAPE {
    double base, height;
    TRIANGLE(double base, double height) { this.base = base; this.height = height; }
    @Override void DRAW()   { System.out.println("TRIANGLE: DRAW, base " + base + " height " + height); }
    @Override void ERASE()  { System.out.println("TRIANGLE: ERASE, base " + base + " height " + height); }
    @Override double AREA() { return 0.5 * base * height; }
}

class SQUARE extends SHAPE {
    double side;
    SQUARE(double side) { this.side = side; }
    @Override void DRAW()   { System.out.println("SQUARE  : DRAW, side " + side); }
    @Override void ERASE()  { System.out.println("SQUARE  : ERASE, side " + side); }
    @Override double AREA() { return side * side; }
}

public class ShapePolymorphism {
    public static void main(String[] args) {
        SHAPE[] shapes = { new CIRCLE(7), new TRIANGLE(4, 6), new SQUARE(5) };
        for (SHAPE s : shapes) {
            s.DRAW();
            s.ERASE();
            System.out.println("AREA    = " + s.AREA());
            System.out.println();
        }
    }
}
