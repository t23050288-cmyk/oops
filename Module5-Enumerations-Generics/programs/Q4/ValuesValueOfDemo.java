enum Apple { A, B, C, D, E }

public class ValuesValueOfDemo {
    public static void main(String[] args) {
        Apple[] all = Apple.values();
        for (int i = 0; i < all.length; i++) {
            System.out.println(i + " -> " + all[i]);
        }

        Apple ap = Apple.valueOf("D");
        System.out.println("valueOf(\"D\") = " + ap);
        System.out.println("same object as Apple.D ? " + (ap == Apple.D));
    }
}
