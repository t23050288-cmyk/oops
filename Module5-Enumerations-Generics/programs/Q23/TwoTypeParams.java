class TwoGen<T, V> {
    T ob1;
    V ob2;

    TwoGen(T o1, V o2) {
        ob1 = o1;
        ob2 = o2;
    }

    void showTypes() {
        System.out.println("Type of T is " + ob1.getClass().getName());
        System.out.println("Type of V is " + ob2.getClass().getName());
    }

    T getOb1() {
        return ob1;
    }

    V getOb2() {
        return ob2;
    }
}

public class TwoTypeParams {
    public static void main(String[] args) {
        TwoGen<Integer, String> tg = new TwoGen<>(88, "Generics");
        tg.showTypes();
        System.out.println("value of T : " + tg.getOb1());
        System.out.println("value of V : " + tg.getOb2());

        TwoGen<String, Double> tg2 = new TwoGen<>("Price", 45.5);
        tg2.showTypes();
        System.out.println("value of T : " + tg2.getOb1());
        System.out.println("value of V : " + tg2.getOb2());
    }
}
