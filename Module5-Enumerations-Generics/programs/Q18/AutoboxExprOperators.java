public class AutoboxExprOperators {
    public static void main(String[] args) {
        Integer iOb = 10;

        iOb++;
        System.out.println("after iOb++  : " + iOb);

        iOb += 5;
        System.out.println("after iOb += 5: " + iOb);

        Integer res = iOb * 2;
        System.out.println("iOb * 2      : " + res);

        boolean bigger = res > 25;
        System.out.println("res > 25     : " + bigger);

        Integer small = (res > 25) ? res : 0;
        System.out.println("ternary      : " + small);

        iOb--;
        System.out.println("after iOb--  : " + iOb);
    }
}
