public class TypeWrappersSummary {
    public static void main(String[] args) {
        Byte b = Byte.valueOf((byte) 12);
        Short s = Short.valueOf((short) 32000);
        Integer i = Integer.valueOf(2000000);
        Long l = Long.valueOf(9000000000L);
        Float f = Float.valueOf(3.25f);
        Double d = Double.valueOf(99.99);
        Character c = Character.valueOf('J');
        Boolean bool = Boolean.valueOf(true);

        System.out.println("Byte      : " + b);
        System.out.println("Short     : " + s);
        System.out.println("Integer   : " + i);
        System.out.println("Long      : " + l);
        System.out.println("Float     : " + f);
        System.out.println("Double    : " + d);
        System.out.println("Character : " + c);
        System.out.println("Boolean   : " + bool);
        System.out.println("int range : " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("char range: " + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE);
    }
}
