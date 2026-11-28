public class NumericWrapperMethods {
    public static void main(String[] args) {
        Integer iOb = Integer.valueOf(100);

        System.out.println("intValue()    : " + iOb.intValue());
        System.out.println("doubleValue() : " + iOb.doubleValue());
        System.out.println("byteValue()   : " + iOb.byteValue());
        System.out.println("toString()    : " + iOb.toString());
        System.out.println("MAX_VALUE     : " + Integer.MAX_VALUE);
        System.out.println("MIN_VALUE     : " + Integer.MIN_VALUE);
        System.out.println("parseInt()    : " + Integer.parseInt("250"));
        System.out.println("compare(10,20): " + Integer.compare(10, 20));
        System.out.println("equals()      : " + Integer.valueOf(5).equals(Integer.valueOf(5)));

        Double dOb = Double.valueOf(45.67);
        System.out.println("doubleValue() : " + dOb.doubleValue());
        System.out.println("intValue()    : " + dOb.intValue());

        Long lOb = Long.valueOf(7000L);
        System.out.println("longValue()   : " + lOb.longValue());
        System.out.println("floatValue()  : " + lOb.floatValue());
    }
}
