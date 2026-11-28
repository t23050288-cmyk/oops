class Worker extends Thread {
    Worker(String name) { super(name); }
    public void run() {
        for (int i = 1; i <= 2; i++) {
            System.out.println(getName() + " prints " + i);
            try { Thread.sleep(150); } catch (InterruptedException e) { }
        }
        System.out.println(getName() + " done");
    }
}
public class MultipleThreadsNamed {
    public static void main(String[] args) throws InterruptedException {
        Worker w1 = new Worker("One");
        Worker w2 = new Worker("Two");
        Worker w3 = new Worker("Three");
        w1.start();
        w2.start();
        w3.start();
        w1.join();
        w2.join();
        w3.join();
        System.out.println("All child threads finished");
    }
}
