public class TypeWrapperAndBoxing {
    public static void main(String[] args) {
        // (i) a type wrapper
        Integer iOb = Integer.valueOf(75);
        System.out.println("(i) wrapper object : " + iOb);
        System.out.println("    class name     : " + iOb.getClass().getName());
        System.out.println("    intValue()     : " + iOb.intValue());

        // (ii) autoboxing and unboxing
        Integer auto = 75;
        int plain = auto;
        System.out.println("(ii) autoboxed     : " + auto);
        System.out.println("     auto-unboxed  : " + plain);
        System.out.println("     auto + 25     : " + (auto + 25));
    }
}
