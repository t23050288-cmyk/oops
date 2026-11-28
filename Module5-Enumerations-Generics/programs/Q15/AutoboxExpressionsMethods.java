public class AutoboxExpressionsMethods {
    static int square(Integer v) {
        return v * v;
    }

    static Integer makeBox(int v) {
        return v;
    }

    public static void main(String[] args) {
        Integer iOb = 7;

        System.out.println("square(7)   : " + square(iOb));
        Integer boxed = makeBox(25);
        System.out.println("makeBox(25) : " + boxed);

        int plain = boxed + 5;
        System.out.println("boxed + 5   : " + plain);

        Double dOb = 2.5;
        System.out.println("dOb * 4     : " + (dOb * 4));
    }
}
