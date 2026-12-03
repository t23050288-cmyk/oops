# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2025

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(b) Define an exception, with syntax explain all five keywords used in exception handling.

*Dec2025/Jan2026, Q.7(c), 6 marks. Also June/July 2025, Q.7(b), 10 marks.*

### Definition
Think of an exception as a flat tyre on a trip. The trip stops suddenly, and someone
has to fix it. In Java that "someone" is the catch block. The fix lets the program carry on.

### Points
1. `try`: the risky part. We put the code that may fail inside it.
2. A `try` must have a `catch` or a `finally`, else Java will not compile.
3. `catch`: the repair shop. It receives the error object and fixes the problem.
4. The type written in `catch` decides which errors it can take.
5. `throw`: we push an error out ourselves, on purpose.
6. It takes one object: `throw new Type("message");`
7. `throws`: a warning line in the method header.
8. It tells the caller "this method may fail, be ready".
9. `finally`: the last stop. It runs whether the code worked or failed.
10. `finally` runs even if the method returns early.

```java
try {
    int n = Integer.parseInt("12a");   // fails here
} catch (NumberFormatException e) {
    System.out.println("Not a number"); // repaired here
}
```

### Syntax
```java
try { risky(); } catch (Exception e) { fix(); } finally { cleanup(); }
```

### Program (`programs/Q03/FiveKeywordsDemo.java`)
```java
class AgeCheck {
    static void check(int age) throws IllegalArgumentException {   // throws
        if (age < 18)
            throw new IllegalArgumentException("Age " + age + " is below 18");  // throw
        System.out.println("Allowed, age " + age);
    }
}
public class FiveKeywordsDemo {
    public static void main(String[] args) {
        int[] ages = {20, 15};
        for (int age : ages) {
            try {                              // try
                AgeCheck.check(age);
            } catch (IllegalArgumentException e) {   // catch
                System.out.println("Caught: " + e.getMessage());
            } finally {                        // finally
                System.out.println("checked age " + age);
            }
        }
    }
}
```

**Output:**
```
Allowed, age 20
checked age 20
Caught: Age 15 is below 18
checked age 15
```


### Conclusion
Five keywords have five jobs. try guards, catch handles, throw raises, throws
warns and finally cleans up.

---

---

## Q.8(b) Explain the following terms with respect to packages (i) Built-in Exceptions (ii) Access protection for packages

*June/July 2025, Q.8(b), 10 marks.*

### Definition
Think of built in exceptions as books already on the library shelf. They sit in packages (folders that group classes), mostly `java.lang`.
We only take them down and use them.

Part (i) is answered here. Part (ii), access protection, belongs to the packages
set.

### Points
1. `java.lang` is imported for us, so its classes need no import.
2. The most general class is `Throwable`.
3. Under `Throwable` are `Exception` and `Error`.
4. Most daily exceptions are children of `RuntimeException`.
5. Unchecked: `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `NullPointerException`.
6. More unchecked: `NumberFormatException`, `ClassCastException`, `IllegalArgumentException`.
7. Checked in java.lang: `ClassNotFoundException`, `IllegalAccessException`, `InterruptedException`.
8. Other packages add their own, like `IOException` and `SQLException`.
9. Built in exceptions carry a message and a class name.

```java
try {
    Object o = "text";
    Integer n = (Integer) o;
} catch (ClassCastException e) {
    System.out.println("wrong cast: " + e.getMessage());
}
```

### Syntax
```java
catch (ExceptionType e) { handler(e); }   // one class per clause
```

### Conclusion
Knowing the built in list saves work. Most common failures already have a class
to catch.

---

# Part D: Creating Your Own Exception Subclasses

---

## Q.8(a) How do you create your own exception class? Explain with a program.

*June/July 2025, Q.8(a), 10 marks. Also Dec2025/Jan2026, Q.8(b), 7 marks.*

### Definition
Think of a custom exception as a shirt made to your size. The shop has none that fits, so you order one.
In Java we write a new class that extends `Exception`.

### Points
1. Choose the parent: `Exception` for checked, `RuntimeException` for unchecked.
2. Declare the class: `class MyException extends Exception { }`.
3. Add a no argument constructor for errors without a message.
4. Add a constructor that takes a string and calls `super(msg)`.
5. Add extra fields if the handler needs more details.
6. Override `toString()` for a custom printed form.
7. Throw it with `throw new MyException(...)` where the rule breaks.
8. Declare it with `throws` in the method header.
9. Catch it with a `catch (MyException e)` block at the caller.
10. After that it behaves like any built in exception.

```java
class LowMarksException extends Exception {
    LowMarksException(String msg) { super(msg); }
}
throw new LowMarksException("marks below 35");
```

### Syntax
```java
class MyException extends Exception { MyException(String msg) { super(msg); } }
throw new MyException("message");
```

### Program (`programs/Q17/MyExceptionDemo.java`)
```java
class MyException extends Exception {
    private int marks;
    MyException(int marks) {
        super("Invalid marks: " + marks);
        this.marks = marks;
    }
    MyException(String msg) {
        super(msg);
    }
    int getMarks() { return marks; }
}
public class MyExceptionDemo {
    static void checkMarks(int marks) throws MyException {
        if (marks < 0 || marks > 100)
            throw new MyException(marks);
        System.out.println("valid marks " + marks);
    }
    public static void main(String[] args) {
        try {
            checkMarks(75);
            checkMarks(150);
        } catch (MyException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("bad value was " + e.getMarks());
        }
        System.out.println("main ends");
    }
}
```

**Output:**
```
valid marks 75
Caught: Invalid marks: 150
bad value was 150
main ends
```


### Conclusion
Write the class, extend `Exception`, pass the message to `super`. Then throw it
where the rule breaks and catch it at the caller.

---

---

## Q.9(a) What is multithreading? List and explain the methods to implement multithreading.

*June/July 2025, Q.9(a), 10 marks.*

### Definition
Think of multithreading as one shop with many counters open. Each counter serves a customer at the same time.
In Java each counter is a thread, and all of them share the shop.

### Points
1. It is a form of multitasking inside one program.
2. Process based multitasking runs several programs at once.
3. Thread based multitasking runs several threads of one program.
4. Threads are light, so switching between them is cheap.
5. On one CPU, threads share time and look parallel.
6. On many cores, threads really run side by side.
7. Common uses: smooth screens, servers, games and background work.
8. Java supports it with `java.lang.Thread` and `java.lang.Runnable`.
9. Extend `Thread`: write `run()`, then call `start()`.
10. Implement `Runnable`: pass the task to `new Thread(task)`.

```java
new Thread(() -> System.out.println("lambda task")).start();     // short form
ExecutorService pool = Executors.newFixedThreadPool(2);          // thread pool
pool.submit(() -> System.out.println("pool task"));
pool.shutdown();
```

### Syntax
```java
class MyThread extends Thread { public void run() { work(); } }   // method 1
new Thread(new MyTask()).start();                                 // method 2
```

### Program (`programs/Q28/MultithreadMethodsDemo.java`)
```java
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
```

**Output:**
```
T1 from Thread class
R1 from Runnable interface
main ends
```


### Conclusion
Multithreading means many flows of control in one program. Java gives Thread,
Runnable, lambdas and thread pools.

---

---

## Q.10(a) List and explain benefits of multi-threading.

*June/July 2025, Q.10(a), 10 marks.*

### Definition
Think of it as extra hands in the same shop. The work finishes sooner and the counter never looks closed.
In Java these extra hands are threads inside one program.

### Points
1. Better CPU use: the CPU works while another thread waits.
2. Responsiveness: a background thread keeps the window active.
3. Parallel work: on many cores the total job finishes faster.
4. Cheap switch: threads share one memory space.
5. Easy sharing: threads share the heap, so passing data is simple.
6. Low memory cost: a thread needs only a stack.
7. Better design: a program splits into independent tasks.
8. Servers: each client gets its own thread.
9. Fast start: a thread starts faster than a full process.
10. Java support: `Thread`, `Runnable` and executors are built in.

```java
new Thread(() -> downloadFile()).start();      // long job in background
System.out.println("window still responds");   // main thread stays free
```

### Syntax
```java
Thread worker = new Thread(() -> backgroundJob()); worker.start();
```

### Conclusion
The benefits come down to three things. Better CPU use, faster response and
cheaper data sharing.

---

---
