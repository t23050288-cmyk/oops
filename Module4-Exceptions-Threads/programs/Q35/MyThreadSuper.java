class myThread extends Thread {
    myThread(String name) {
        super(name);                    // call base class constructor
        System.out.println("child constructor finished, starting " + getName());
        start();                        // start the thread from constructor
    }
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " : " + i);
            try { Thread.sleep(300); } catch (InterruptedException e) { }
        }
        System.out.println(getName() + " finished");
    }
}
public class MyThreadSuper {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("main thread starts");
        myThread t = new myThread("Child-1");
        for (int i = 1; i <= 3; i++) {
            System.out.println("main : " + i);
            Thread.sleep(300);
        }
        t.join();
        System.out.println("main thread ends");
    }
}
