class ThreadOne extends Thread {              // way 1: extends Thread
    public void run() {
        for (int i = 1; i <= 3; i++)
            System.out.println("Thread class way : " + i);
    }
}
class RunnableOne implements Runnable {       // way 2: implements Runnable
    public void run() {
        for (int i = 1; i <= 3; i++)
            System.out.println("Runnable way     : " + i);
    }
}
public class TwoWaysDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new ThreadOne();
        Thread t2 = new Thread(new RunnableOne());
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("main ends");
    }
}
