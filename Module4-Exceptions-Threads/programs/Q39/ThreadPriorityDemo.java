class PThread extends Thread {
    PThread(String name) { super(name); }
    public void run() {
        System.out.println(getName() + " running with priority " + getPriority());
    }
}
public class ThreadPriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("MIN = " + Thread.MIN_PRIORITY
                + ", NORM = " + Thread.NORM_PRIORITY
                + ", MAX = " + Thread.MAX_PRIORITY);
        PThread t1 = new PThread("Low");
        PThread t2 = new PThread("Normal");
        PThread t3 = new PThread("High");
        t1.setPriority(Thread.MIN_PRIORITY);      // 1
        t2.setPriority(Thread.NORM_PRIORITY);     // 5
        t3.setPriority(Thread.MAX_PRIORITY);      // 10
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("main priority " + Thread.currentThread().getPriority());
    }
}
