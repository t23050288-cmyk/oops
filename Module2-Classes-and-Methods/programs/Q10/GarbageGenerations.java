import java.util.ArrayList;

public class GarbageGenerations {
    static long used(Runtime rt) {
        return (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
    }

    public static void main(String[] args) {
        Runtime rt = Runtime.getRuntime();
        System.out.println("Used memory at start            = " + used(rt) + " MB");

        // 1. short lived objects: they die young, in the young generation
        for (int i = 0; i < 20000; i++) {
            Object temp = new Object();
        }
        System.out.println("After 20000 short lived objects = " + used(rt) + " MB");

        // 2. long lived objects: they survive collections and move to the old generation
        ArrayList<Object> alive = new ArrayList<>();
        for (int i = 0; i < 20000; i++) {
            alive.add(new int[100]);
        }
        System.out.println("After 20000 long lived objects  = " + used(rt) + " MB");

        // 3. drop the references and request garbage collection
        alive.clear();
        System.gc();
        System.out.println("After System.gc()               = " + used(rt) + " MB");
    }
}
