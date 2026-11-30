# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(a) Define package, access protection, import packages, exception and exception types in Java.

*June/July 2025 Makeup, Q.7(a), 5 marks.*

### Definition
An **exception** is an unusual run time event. It is an object of a class under
`Throwable`. **Exception types** are the groups into which all exceptions are
divided.

Package and access protection belong to the packages set. Only the last two terms
are answered here.

### Points
1. **Checked exceptions**: the compiler checks them at compile time.
2. We must catch them or declare them with `throws`.
3. Examples are `IOException`, `SQLException` and `InterruptedException`.
4. **Unchecked exceptions** are children of `RuntimeException`.
5. The compiler does not force handling for these.
6. Examples are `ArithmeticException`, `NullPointerException` and `ArrayIndexOutOfBoundsException`.
7. **Errors** come from the JVM itself and are not handled.
8. Examples are `OutOfMemoryError` and `StackOverflowError`.

```java
try {
    int x = 5 / 0;
} catch (RuntimeException e) {          // unchecked
    System.out.println("Caught " + e);
}
```

### Syntax
```java
catch (ExceptionType e) { handle(e); }   // checked types also need try-catch or throws
```

### Conclusion
Exception types decide one thing. They decide whether the compiler forces us to
handle the error.

---

---

## Q.8(b) Explain the general form of an exception handling block and throws clause in Java exception handling.

*June/July 2025 Makeup, Q.8(b), 5 marks.*

### Definition
The general form is the standard layout of try, catch and finally. The **throws
clause** is part of a method header. It lists the exceptions that the method may
send back.

### Points
1. The block is `try`, then one or more `catch`, then `finally`.
2. `finally` is optional in the block.
3. `throws` comes after the parameter list and before the body.
4. A method can list many exceptions, separated by commas.
5. `throws` does not raise anything. It only warns the caller.
6. For checked exceptions the clause is compulsory.
7. The caller must catch the exception or declare it again.

```java
static void read() throws IOException {          // warns the caller
    throw new IOException("no file");
}
try { read(); } catch (IOException e) { System.out.println(e); }
```

### Syntax
```java
try { statements; } catch (ExceptionType e) { handler; } finally { cleanup; }
returnType methodName(parameters) throws ExceptionType1, ExceptionType2 { }
```

### Program (`programs/Q07/ThrowsClauseDemo.java`)
```java
public class ThrowsClauseDemo {
    static int divide(int a, int b) throws ArithmeticException {
        if (b == 0)
            throw new ArithmeticException("denominator is zero");
        return a / b;
    }
    public static void main(String[] args) {
        try {
            System.out.println("10 / 2 = " + divide(10, 2));
            System.out.println("10 / 0 = " + divide(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Caught in main: " + e.getMessage());
        }
        System.out.println("main ends");
    }
}
```

**Output:**
```
10 / 2 = 5
Caught in main: denominator is zero
main ends
```

### Conclusion
The block handles the error where it happens. The throws clause tells the caller
what to expect.

---

# Part B: Nested try, throw and throws, finally

---

## Q.8(c) Develop a Java program to raise a custom exception for division by zero using try, catch, throw and finally.

*Dec2024/Jan2025, Q.7(c), 8 marks. Also June/July 2025 Makeup, Q.8(c), 10 marks.*

### Definition
Here the programmer does not wait for the JVM error. The code checks the divisor
itself and throws a custom exception. All five keywords appear in one program.

### Points
1. `DivideByZeroException` extends `Exception`, so it is checked.
2. `divide()` checks `b == 0` before dividing.
3. It uses `throw` to raise the custom object.
4. The header declares `throws DivideByZeroException`.
5. `main` wraps the call in a `try` block.
6. A `catch` block handles the exception.
7. `finally` prints a line for every attempt.
8. This shows the full flow: check, throw, declare, catch, clean up.
9. The same pattern works for any business rule.

```java
class DivideByZeroException extends Exception {
    DivideByZeroException(String msg) { super(msg); }
}
static int divide(int a, int b) throws DivideByZeroException { if (b == 0) throw new DivideByZeroException("zero"); return a / b; }
```

### Syntax
```java
int divide(int a, int b) throws DivideByZeroException { if (b == 0) throw new DivideByZeroException("msg"); return a / b; }
try { divide(a, b); } catch (DivideByZeroException e) { handler; } finally { cleanup; }
```

### Program (`programs/Q21/DivisionCustomDemo.java`)
```java
class DivideByZeroException extends Exception {
    DivideByZeroException(String msg) {
        super(msg);
    }
}
public class DivisionCustomDemo {
    static int divide(int a, int b) throws DivideByZeroException {
        if (b == 0)
            throw new DivideByZeroException("Cannot divide " + a + " by zero");
        return a / b;
    }
    public static void main(String[] args) {
        int[][] pairs = {{20, 4}, {20, 0}};
        for (int[] p : pairs) {
            try {
                System.out.println("answer = " + divide(p[0], p[1]));
            } catch (DivideByZeroException e) {
                System.out.println("Caught: " + e.getMessage());
            } finally {
                System.out.println("finally: attempt finished");
            }
        }
    }
}
```

**Output:**
```
answer = 5
finally: attempt finished
Caught: Cannot divide 20 by zero
finally: attempt finished
```

### Conclusion
try, catch, throw, throws and finally appear in one small program. The finally line
shows the cleanup runs on both paths.

---

# Part E: Chained Exceptions

---

## Q.9(b) Explain the different methods of creating threads in Java.

*June/July 2025 Makeup, Q.9(b), 5 marks.*

### Definition
Java has two standard ways to create a thread. Short forms using an anonymous
class or a lambda also exist.

### Points
1. **Extending `Thread`**: override `run()`, create the object, call `start()`.
2. **Implementing `Runnable`**: write `run()`, wrap it in `new Thread(obj)`.
3. **Anonymous class**: `new Thread() { public void run() { ... } }.start();`
4. **Lambda**: `new Thread(() -> work()).start();`
5. **Executor**: `Executors.newFixedThreadPool(3)` and `submit(task)`.
6. An executor reuses threads instead of creating new ones.
7. In every case `run()` holds the code and `start()` launches it.

```java
new Thread(() -> System.out.println("lambda thread")).start();
Runnable r = () -> System.out.println("runnable");
new Thread(r).start();
```

### Syntax
```java
new Thread(lambdaOrRunnable).start();
ExecutorService pool = Executors.newFixedThreadPool(3);
```

### Conclusion
The two textbook methods are Thread and Runnable. Lambda and executor forms are
shortcuts on the same Runnable idea.

---

---

## Q.9(a) Define multi-threaded programming, thread priorities, synchronization, messaging and the main thread in Java.

*June/July 2025 Makeup, Q.9(a), 5 marks.*

### Definition
**Multi-threaded programming** means writing a program as several threads that run
together. **Thread priority** is a number from 1 to 10 that hints importance. The
**main thread** is the first thread of every Java program.

Synchronization and messaging belong to the synchronization section, so they are
not answered here.

### Points
1. Priorities are constants: `MIN_PRIORITY` 1, `NORM_PRIORITY` 5, `MAX_PRIORITY` 10.
2. A new thread inherits the priority of its creator.
3. `setPriority(int)` sets it and `getPriority()` reads it.
4. A higher priority thread is preferred by the scheduler.
5. Priority is a hint, not a guarantee.
6. A value outside 1 to 10 throws `IllegalArgumentException`.
7. The JVM creates the main thread and calls `main()` inside it.
8. `Thread.currentThread()` returns a reference to the running thread.
9. Main is often the last thread to finish, because it starts others.

```java
Thread t = Thread.currentThread();          // main thread
System.out.println(t.getName());            // main
t.setPriority(Thread.MAX_PRIORITY);         // 10
```

### Syntax
```java
threadObject.setPriority(Thread.NORM_PRIORITY);
int p = threadObject.getPriority();
```

### Conclusion
The definitions are short. Many threads in one program, a 1 to 10 priority hint,
and a main thread that starts everything.

---

# Part G: Creating Multiple Threads

---

## Q.10(c) Develop a Java program to illustrate creation of threads using runnable interface (start method start each of the newly created thread. Inside the run method there is sleep() method for suspending the thread for 500 milliseconds).

*June/July 2025 Makeup, Q.10(c), 10 marks.*

### Definition
Here the task is written in a class that implements `Runnable`. Two `Thread`
objects are built around that task. Each one is started with `start()`.

### Points
1. `Task implements Runnable` and defines `run()`.
2. `new Thread(new Task("Task-1"))` wraps the task in a thread.
3. `start()` makes a new stack and calls `run()` there.
4. `Thread.sleep(500)` pauses the running thread for 500 ms.
5. `sleep()` must sit in try-catch, because `run()` cannot throw.
6. The sleep makes the two tasks interleave.
7. Both tasks print step 1 before either prints step 2.
8. `join()` makes `main` wait for both threads.
9. This design is better because `Task` can still extend a class.

```java
class Task implements Runnable {
    public void run() { System.out.println("step 1");
        try { Thread.sleep(500); } catch (InterruptedException e) { }
        System.out.println("step 2"); }
}
new Thread(new Task()).start();
```

### Syntax
```java
class Task implements Runnable { public void run() { work(); } }
new Thread(new Task()).start();
```

### Program (`programs/Q36/RunnableSleep.java`)
```java
class Task implements Runnable {
    String name;
    Task(String name) { this.name = name; }
    public void run() {
        for (int i = 1; i <= 2; i++) {
            System.out.println(name + " step " + i);
            try {
                Thread.sleep(500);          // suspend 500 ms
            } catch (InterruptedException e) {
                System.out.println(name + " interrupted");
            }
        }
        System.out.println(name + " completed");
    }
}
public class RunnableSleep {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new Task("Task-1"));
        Thread t2 = new Thread(new Task("Task-2"));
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
Task-2 step 1
Task-1 step 1
Task-2 step 2
Task-1 step 2
Task-1 completed
Task-2 completed
main ends
```

### Conclusion
Runnable, `new Thread(task)`, `start()` and `sleep(500)` give two threads. They
suspend and resume on their own.

---

# Part H: Thread Methods, isAlive(), join() and Priorities

---
