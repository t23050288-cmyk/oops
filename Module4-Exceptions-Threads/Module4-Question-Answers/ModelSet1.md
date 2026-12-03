# Module 4 — Exception Handling and Multithreading
## Paper: ModelSet1

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(c) Define an exception. What are the key terms used in exception handling? Explain.

*Model Set 1, Q.7(c), 6 marks.*

### Definition
Think of these terms as the parts of a first aid box. Each part has one clear job.
In Java the same is true for the words we use to handle errors.

### Key terms
1. **Exception**: the object that describes the error.
2. **Throwable**: the parent of everything we can throw.
3. **try**: the guarded block where risky code sits.
4. **catch**: the handler block. It names the error type.
5. **throw**: the line that raises an error object.
6. **throws**: the header clause that lists possible errors.
7. **finally**: the block that always runs at the end.
8. **Checked exception**: the compiler makes us handle it.
9. **Unchecked exception**: a `RuntimeException`, not forced by the compiler.
10. **Propagation**: passing an unhandled error up to the caller.

```java
try {
    int[] a = new int[3];
    System.out.println(a[5]);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Bad index");
}
```

### Syntax
```java
try { riskyCode(); } catch (ExceptionType e) { handle(e); } finally { cleanup(); }
```

### Conclusion
These words are the alphabet of the chapter. One short line for each is enough
for 6 marks.

---

---

## Q.7(b) Write a program that contains one method that will throw an IllegalAccessException and use proper exception handles so that the exception should be printed.

*Model Set 1, Q.7(b), 7 marks.*

### Definition
Think of this error as a locked room. You reach for the handle and the door will not open.
`IllegalAccessException` (an error for touching something we may not touch) is checked by the compiler.

### Points
1. It is a checked exception, so `throws` is compulsory.
2. The method header must write `throws IllegalAccessException`.
3. The caller must use try-catch, or the code will not compile.
4. Printing `e` shows the class name and the message.
5. `getMessage()` shows only the message text.
6. A checked exception must be declared by the thrower.

```java
static void open() throws IllegalAccessException {
    throw new IllegalAccessException("access denied");
}
try { open(); } catch (IllegalAccessException e) { System.out.println(e); }
```

### Syntax
```java
returnType methodName(parameters) throws IllegalAccessException { throw new IllegalAccessException("msg"); }
```

### Program (`programs/Q12/IllegalAccessDemo.java`)
```java
public class IllegalAccessDemo {
    static void openVault(boolean isAdmin) throws IllegalAccessException {
        if (!isAdmin)
            throw new IllegalAccessException("You are not allowed to open the vault");
        System.out.println("Vault opened");
    }
    public static void main(String[] args) {
        try {
            openVault(false);
        } catch (IllegalAccessException e) {
            System.out.println("Caught: " + e);
        }
        try {
            openVault(true);
        } catch (IllegalAccessException e) {
            System.out.println("Caught: " + e);
        }
        System.out.println("main ends");
    }
}
```

**Output:**
```
Caught: java.lang.IllegalAccessException: You are not allowed to open the vault
Vault opened
main ends
```


### Conclusion
The thrower declares the error and the caller catches it. Then it prints cleanly
instead of killing the program.

---

---

## Q.8(c) Demonstrate the working of a nested try block with an example.

*Dec2025/Jan2026, Q.8(c), 6 marks. Also Model Set 1, Q.8(c), 6 marks.*

### Definition
Think of a nested try as a small box inside a big box. The small box keeps its own things first.
A nested try is a `try` block inside another `try`.

### Points
1. The inner try handles its own errors first.
2. If the inner catch cannot handle it, the outer catch tries.
3. If the outer catch also fails, the error goes to the caller.
4. This is the main use of nesting: two levels of safety.
5. Each try block is independent of the other.
6. An error in the inner block skips the rest of the outer block.
7. A broad handler stays outside and a specific handler stays inside.

```java
try {
    try { int x = 10 / 0; } catch (NullPointerException e) { }
} catch (ArithmeticException e) {
    System.out.println("outer caught it");
}
```

### Syntax
```java
try { statements; try { innerStatements; } catch (Type e) { } } catch (Type e) { }
```

### Program (`programs/Q08/NestedTryDemo.java`)
```java
public class NestedTryDemo {
    public static void main(String[] args) {
        int[] arr = {10, 20, 0};
        try {
            System.out.println("outer try starts");
            try {
                int q = 100 / arr[2];               // inner try: divide by 0
                System.out.println("quotient = " + q);
            } catch (ArithmeticException e) {
                System.out.println("inner catch 1: " + e.getMessage());
            }
            try {
                System.out.println(arr[7]);         // inner try: bad index
            } catch (ArithmeticException e) {
                System.out.println("inner catch 2: arithmetic");
            }
            System.out.println("outer try ends");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("outer catch: " + e.getMessage());
        }
        System.out.println("after nested try");
    }
}
```

**Output:**
```
outer try starts
inner catch 1: / by zero
outer catch: Index 7 out of bounds for length 3
after nested try
```


### Conclusion
Nested try gives two levels of protection. The inner block handles local errors
and the outer block is the safety net.

---

---

## Q.9(a) Define a thread. Also discuss the different ways of creating a thread.

*Dec2023/Jan2024, Q.9(a), 6 marks. Also Model Set 1, Q.9(a), 7 marks.*

### Definition
Think of a thread as one cook in a kitchen. Two cooks can work at the same time and share the same kitchen.
A thread (one small worker inside the program) is one flow of control.

### Points
1. A program in running state is called a process (a full running program).
2. A process can be split into smaller units called threads.
3. Every Java program starts with one main thread.
4. Threads of one program share the heap (the common memory store).
5. Each thread has its own stack (its own small work area).
6. Shared memory makes talk between threads cheap, but needs care.
7. Way 1: extend the `Thread` class and override `run()`.
8. Way 2: implement `Runnable` and pass the object to `Thread`.
9. The work goes in `run()`, and `start()` begins the thread.
10. `start()` makes a new stack and calls `run()` there.

```java
class MyThread extends Thread {
    public void run() { System.out.println("child running"); }
}
new MyThread().start();       // start, never call run()
```

### Syntax
```java
class MyThread extends Thread { public void run() { work(); } }
new Thread(runnableObject).start();
```

### Program (`programs/Q24/TwoWaysDemo.java`)
```java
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
```

**Output:**
```
Runnable way     : 1
Thread class way : 1
Thread class way : 2
Thread class way : 3
Runnable way     : 2
Runnable way     : 3
main ends
```


### Conclusion
A thread is one flow of control. Java gives two ways to make one: extend Thread or
implement Runnable.

---

---

## Q.10(a) Define Multithreading, write a program to create multiple threads in java.

*Dec2025/Jan2026, Q.10(a), 7 marks. Also Model Set 1, Q.10(a), 7 marks.*

### Definition
Think of three friends running errands at the same time. Each one finishes on his own, and none waits for the other.
In Java each friend is a thread, started with `start()`.

### Points
1. Every program starts with one thread, `main`.
2. `main` can create any number of child threads.
3. Each child runs its own `run()` in its own stack.
4. The scheduler decides the order, so output order changes.
5. `start()` must be used to get real side by side running.
6. Calling `run()` directly just runs it in `main`.
7. `sleep(ms)` pauses a thread and lets others run.
8. `join()` makes `main` wait for the children.

```java
Thread t1 = new Thread(() -> System.out.println("one"));
Thread t2 = new Thread(() -> System.out.println("two"));
t1.start(); t2.start();
t1.join(); t2.join();
```

### Syntax
```java
Thread t = new Thread(task); t.start();
t.join();   // main waits
```

### Program (`programs/Q31/MultipleThreadsDemo.java`)
```java
class Counter implements Runnable {
    String name;
    Counter(String name) { this.name = name; }
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " -> " + i);
            try { Thread.sleep(200); } catch (InterruptedException e) { }
        }
        System.out.println(name + " finished");
    }
}
public class MultipleThreadsDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new Counter("Thread-A"));
        Thread t2 = new Thread(new Counter("Thread-B"));
        Thread t3 = new Thread(new Counter("Thread-C"));
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("main thread ends");
    }
}
```

**Output:**
```
Thread-B -> 1
Thread-A -> 1
Thread-C -> 1
Thread-B -> 2
Thread-C -> 2
Thread-A -> 2
Thread-C -> 3
Thread-B -> 3
Thread-A -> 3
Thread-C finished
Thread-B finished
Thread-A finished
main thread ends
```


### Conclusion
Three thread objects, three `start()` calls and three `join()` calls. The program
then has three children running with main.

---

---
