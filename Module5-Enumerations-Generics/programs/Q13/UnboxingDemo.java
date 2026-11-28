public class UnboxingDemo {
    public static void main(String[] args) {
        Integer iOb = Integer.valueOf(500);
        Double dOb = Double.valueOf(9.75);
        Character cOb = Character.valueOf('K');
        Boolean bOb = Boolean.valueOf(true);

        int i = iOb;
        double d = dOb;
        char c = cOb;
        boolean b = bOb;

        System.out.println("Integer   " + iOb + " -> int     " + i);
        System.out.println("Double    " + dOb + " -> double  " + d);
        System.out.println("Character " + cOb + " -> char    " + c);
        System.out.println("Boolean   " + bOb + " -> boolean " + b);

        int old = iOb.intValue();
        System.out.println("intValue() gives " + old);

        int sum = iOb + 20;
        System.out.println("after adding 20  " + sum);
    }
}
