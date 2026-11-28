class ByThread extends Thread {
    public void run() {
        System.out.println(getName() + " from Thread class");
    }
}
class ByRunnable implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " from Runnable interface");
    }
}
public class MultithreadMethodsDemo {
    public static void main(String[] args) throws InterruptedException {
        ByThread t1 = new ByThread();            // method 1
        Thread t2 = new Thread(new ByRunnable(), "R1");  // method 2
        t1.setName("T1");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("main ends");
    }
}
