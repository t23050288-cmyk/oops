public class AutoboxInsideExpressions {
    public static void main(String[] args) {
        Integer a = 10, b = 3;

        Integer sum = a + b;
        Integer diff = a - b;
        Integer prod = a * b;

        System.out.println("sum  = " + sum);
        System.out.println("diff = " + diff);
        System.out.println("prod = " + prod);

        Boolean big = (a > b);
        System.out.println("a > b is " + big);

        Character ch = 'A';
        char next = (char) (ch + 1);
        System.out.println("ch = " + ch + ", next = " + next);

        int total = sum + prod + diff;
        System.out.println("total = " + total);
    }
}
