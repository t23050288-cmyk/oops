class Gen<T> {
    T ob;

    Gen(T o) {
        ob = o;
    }

    T getOb() {
        return ob;
    }

    void showType() {
        System.out.println("Type of T is " + ob.getClass().getName());
    }
}

public class SimpleGenericsDemo {
    public static void main(String[] args) {
        Gen<Integer> iOb = new Gen<>(88);
        iOb.showType();
        int v = iOb.getOb();
        System.out.println("value : " + v);

        Gen<String> strOb = new Gen<>("Generics Test");
        strOb.showType();
        String s = strOb.getOb();
        System.out.println("value : " + s);
    }
}
