public class TypeWrapperUseDemo {
    public static void main(String[] args) {
        int n = Integer.parseInt("123");
        double d = Double.parseDouble("4.75");

        System.out.println("parseInt      : " + n);
        System.out.println("parseDouble   : " + d);
        System.out.println("10 in binary  : " + Integer.toBinaryString(10));
        System.out.println("255 in hex    : " + Integer.toHexString(255));

        Character c = Character.valueOf('a');
        System.out.println("isDigit('7')  : " + Character.isDigit('7'));
        System.out.println("isLetter('a') : " + Character.isLetter(c));
        System.out.println("toUpperCase   : " + Character.toUpperCase(c));

        System.out.println("parseBoolean  : " + Boolean.parseBoolean("true"));
        System.out.println("Integer MAX   : " + Integer.MAX_VALUE);
    }
}
