public class AutoboxExpressions {
    public static void main(String[] args) {
        Integer iOb = 100;
        System.out.println("start         : " + iOb);

        ++iOb;
        System.out.println("after ++iOb   : " + iOb);

        Integer iOb2 = iOb + (iOb / 3);
        System.out.println("iOb + iOb/3   : " + iOb2);

        iOb *= 2;
        System.out.println("after iOb *= 2: " + iOb);

        int i = iOb + 5;
        System.out.println("mixed with int: " + i);

        if (iOb > 150) {
            System.out.println("iOb is greater than 150");
        }
    }
}
