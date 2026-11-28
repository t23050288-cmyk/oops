enum Apple { A, B, C, D, E }

public class EnumDemo {
    public static void main(String[] args) {
        System.out.println("Here are all Apple constants:");
        for (Apple a : Apple.values()) {
            System.out.println(a + " has ordinal " + a.ordinal());
        }
        System.out.println("Total constants = " + Apple.values().length);

        Apple ap = Apple.valueOf("C");
        System.out.println("valueOf(\"C\") gives " + ap);

        try {
            ap = Apple.valueOf("Winesap");
            System.out.println(ap);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
