enum Color { RED, GREEN, BLUE }

public class Module5TermsDemo {
    public static void main(String[] args) {
        Color c = Color.GREEN;
        Integer iOb = Integer.valueOf(25);
        Integer auto = 99;
        int plain = auto;

        System.out.println("enum constant      : " + c + " at position " + c.ordinal());
        System.out.println("type wrapper       : " + iOb + " of class " + iOb.getClass().getSimpleName());
        System.out.println("auto-boxed value   : " + auto);
        System.out.println("auto-unboxed value : " + plain);
    }
}
