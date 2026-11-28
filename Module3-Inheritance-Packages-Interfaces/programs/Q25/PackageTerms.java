import java.util.Scanner;      // importing a class from a built in package

class Demo {
    private int a = 1;         // visible in this class only
    int b = 2;                 // visible in this package (default)
    protected int c = 3;       // visible in package and subclasses
    public int d = 4;          // visible everywhere

    void show() {
        System.out.println("inside Demo: " + a + " " + b + " " + c + " " + d);
    }
}

public class PackageTerms {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.show();
        // System.out.println(obj.a);   // ERROR: a has private access in Demo
        System.out.println("same package: b = " + obj.b);
        System.out.println("same package: c = " + obj.c);
        System.out.println("same package: d = " + obj.d);

        Scanner sc = new Scanner("10 20");
        System.out.println("Scanner sum = " + (sc.nextInt() + sc.nextInt()));
    }
}
