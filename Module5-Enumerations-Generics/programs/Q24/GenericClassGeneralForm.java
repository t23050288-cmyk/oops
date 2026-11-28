class Stats<T extends Number> {
    T[] nums;

    Stats(T[] o) {
        nums = o;
    }

    double average() {
        double sum = 0.0;
        for (T n : nums) {
            sum += n.doubleValue();
        }
        return sum / nums.length;
    }
}

public class GenericClassGeneralForm {
    public static void main(String[] args) {
        Integer[] ints = {1, 2, 3, 4, 5};
        Stats<Integer> s1 = new Stats<>(ints);
        System.out.println("Integer average = " + s1.average());

        Double[] dbls = {1.5, 2.5, 3.5};
        Stats<Double> s2 = new Stats<>(dbls);
        System.out.println("Double average  = " + s2.average());
    }
}
