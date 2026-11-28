class OverloadDemo {
    void test() {
        System.out.println("No parameters");
    }

    void test(int a) {
        System.out.println("One int parameter: a = " + a);
    }

    void test(int a, int b) {
        System.out.println("Two int parameters: a = " + a + ", b = " + b);
    }

    double test(double a) {
        System.out.println("One double parameter: a = " + a);
        return a * a;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        OverloadDemo ob = new OverloadDemo();
        ob.test();
        ob.test(10);
        ob.test(10, 20);
        System.out.println("Result = " + ob.test(123.25));
    }
}
