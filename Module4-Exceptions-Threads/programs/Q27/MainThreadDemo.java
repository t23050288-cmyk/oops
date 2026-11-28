public class MainThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t = Thread.currentThread();
        System.out.println("Current thread : " + t);
        System.out.println("Name           : " + t.getName());
        System.out.println("Priority       : " + t.getPriority());
        System.out.println("State          : " + t.getState());
        t.setName("MyThread");
        System.out.println("After rename   : " + t);

        Thread child = new Thread(() -> {
            try { Thread.sleep(200); } catch (InterruptedException e) { }
        }, "Child");
        System.out.println("Child before start : " + child.getState());
        child.start();
        System.out.println("Child after start  : " + child.getState());
        child.join();
        System.out.println("Child after join   : " + child.getState());
    }
}
