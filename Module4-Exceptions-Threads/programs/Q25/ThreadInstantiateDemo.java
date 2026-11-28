class MyThread extends Thread {
    MyThread(String name) { super(name); }
    public void run() {
        System.out.println(getName() + " is running");
    }
}
class MyRunnable implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is running");
    }
}
public class ThreadInstantiateDemo {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread("Child-Thread");   // first way
        Thread t2 = new Thread(new MyRunnable(), "Runnable-Thread");  // second way
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("main thread ends");
    }
}
