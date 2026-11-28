enum Apple { A, B, C, D, E }
enum Fruit { APPLE, MANGO }

public class EnumCompareToEquals {
    public static void main(String[] args) {
        Apple a1 = Apple.B, a2 = Apple.D;

        System.out.println("B.compareTo(D) = " + a1.compareTo(a2));
        System.out.println("D.compareTo(B) = " + a2.compareTo(a1));
        System.out.println("B.compareTo(B) = " + a1.compareTo(a1));

        System.out.println("B.equals(B)     = " + a1.equals(Apple.B));
        System.out.println("B.equals(D)     = " + a1.equals(a2));
        System.out.println("B.equals(MANGO) = " + a1.equals(Fruit.MANGO));

        int before = 0, after = 0;
        for (Apple a : Apple.values()) {
            if (a.compareTo(Apple.C) < 0) before++;
            if (a.compareTo(Apple.C) > 0) after++;
        }
        System.out.println("constants before C = " + before + ", constants after C = " + after);
    }
}
