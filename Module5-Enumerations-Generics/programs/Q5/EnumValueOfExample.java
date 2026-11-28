enum Season {
    SUMMER(45), RAINY(28), WINTER(18);

    private int temp;

    Season(int t) {
        temp = t;
    }

    int getTemp() {
        return temp;
    }
}

public class EnumValueOfExample {
    public static void main(String[] args) {
        for (Season s : Season.values()) {
            System.out.println(s + " average temperature " + s.getTemp());
        }

        Season s = Season.valueOf("RAINY");
        System.out.println("valueOf(\"RAINY\") temperature = " + s.getTemp());
        System.out.println("name of s = " + s.name() + ", ordinal = " + s.ordinal());
    }
}
