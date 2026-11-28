public class TypeWrappersAndAutobox {
    public static void main(String[] args) {
        // old style: boxing and unboxing done by hand
        Integer manual = Integer.valueOf(100);
        int x = manual.intValue();

        // new style: Java does it automatically
        Integer auto = 200;
        int y = auto;

        System.out.println("manually boxed value   : " + manual);
        System.out.println("manually unboxed value : " + x);
        System.out.println("auto boxed value       : " + auto);
        System.out.println("auto unboxed value     : " + y);
        System.out.println("used in expression     : " + (auto + 50));
    }
}
