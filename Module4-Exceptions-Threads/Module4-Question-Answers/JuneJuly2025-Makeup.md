# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(a) Define package, access protection, import packages, exception and exception types in Java.

*June/July 2025 Makeup, Q.7(a), 5 marks.*

Only the last two terms belong to this module. The package terms are answered
in the packages set.

### Definition
- **Exception**: an abnormal run time event, represented by an object of a
  class derived from `Throwable`, which interrupts the normal flow.
- **Exception types**: the categories into which all exceptions are divided.

### Points on exception types
1. **Checked exceptions**: the compiler checks them. The method must catch them
   or declare them with `throws`. Example: `IOException`, `SQLException`,
   `ClassNotFoundException`, `InterruptedException`.
2. **Unchecked exceptions**: subclasses of `RuntimeException`. The compiler
   does not force handling. Example: `ArithmeticException`,
   `NullPointerException`, `ArrayIndexOutOfBoundsException`.
3. **Errors**: problems from the JVM itself, not meant to be handled. Example:
   `OutOfMemoryError`, `StackOverflowError`.
4. Checked exceptions usually mean an outside resource failed. Unchecked ones
   usually mean a bug in the logic, like a wrong index or a null reference.

### Syntax
```java
class MyException extends Exception { }          // checked custom exception
class MyRuntimeException extends RuntimeException { }   // unchecked
```

### Conclusion
Exception types decide one thing: whether the compiler forces you to handle
the exception or not.

---

---

## Q.8(b) Explain the general form of an exception handling block and throws clause in Java exception handling.

*June/July 2025 Makeup, Q.8(b), 5 marks.*

### Definition
The general form is the standard layout of try, catch and finally. The **throws
clause** is the part of a method declaration that lists the exceptions the
method may send back to its caller.

### Points
1. The block is `try` followed by one or more `catch`, and an optional
   `finally`.
2. `throws` is written after the parameter list and before the body.
3. A method can list more than one exception, separated by commas.
4. `throws` does not throw anything by itself. It is only a warning to the
   caller.
5. For **checked** exceptions the throws clause is compulsory if the method does
   not handle them. For unchecked exceptions it is optional.
6. The caller must either catch the declared exception or declare it further
   up.

### Syntax
```java
try {
    // code
} catch (Type e) {
    // handler
} finally {
    // cleanup
}

returnType methodName(params) throws Type1, Type2 {
    // body
}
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
The block handles the error where it happens, and the throws clause tells the
caller what to be ready for.

---

# Part B: Nested try, throw and throws, finally

---

## Q.8(c) Develop a Java program to raise a custom exception for division by zero using try, catch, throw and finally.

*Dec2024/Jan2025, Q.7(c), 8 marks. Also June/July 2025 Makeup, Q.8(c), 10 marks.*

### Definition
Here the programmer does not depend on the JVM's `ArithmeticException`.
Instead the code checks the divisor itself and throws a custom
`DivideByZeroException`. All four keywords are used in one program.

### Points
1. `DivideByZeroException` extends `Exception`, so it is checked.
2. `divide()` checks `b == 0` before dividing and uses `throw` to raise the
   custom object.
3. The header declares `throws DivideByZeroException`, so the caller is warned.
4. `main` wraps the call in `try` and handles it in `catch`.
5. `finally` prints a line for every attempt, successful or not.
6. This shows the full flow: check, throw, declare, catch, clean up.
7. The same logic works for any business rule, not only division.

### Syntax
```java
static int divide(int a, int b) throws DivideByZeroException {
    if (b == 0) throw new DivideByZeroException("...");
    return a / b;
}
try { divide(a, b); } catch (DivideByZeroException e) { } finally { }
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
try, catch, throw, throws and finally all appear in one small program, and the
finally line proves the cleanup runs on both paths.

---

# Part E: Chained Exceptions

---

## Q.9(b) Explain the different methods of creating threads in Java.

*June/July 2025 Makeup, Q.9(b), 5 marks.*

### Definition
Java offers two standard ways to create a thread, and a third short form using
an anonymous class or a lambda expression.

### Points
1. **By extending `Thread`**: override `run()`, create the object, call
   `start()`. Simple but blocks inheritance.
2. **By implementing `Runnable`**: write `run()` in a class, pass the object to
   `new Thread(obj)`, call `start()`. Preferred in practice.
3. **By anonymous class**: `new Thread() { public void run() { ... } }.start();`
   No separate class file is needed.
4. **By lambda**: `new Thread(() -> System.out.println("hi")).start();` This
   works because `Runnable` has a single abstract method.
5. **By `ExecutorService`**: `Executors.newFixedThreadPool(3)` and `submit()`
   for real applications, where threads are reused instead of created fresh.
6. In every case `run()` holds the code and `start()` launches the thread.

### Syntax
```java
new Thread(new MyTask()).start();
new Thread(() -> { /* work */ }).start();
```

### Code snippets (all four styles)
```java
// 1. extends Thread
class A extends Thread { public void run() { System.out.println("A"); } }
new A().start();

// 2. implements Runnable
class B implements Runnable { public void run() { System.out.println("B"); } }
new Thread(new B()).start();

// 3. anonymous class
new Thread() { public void run() { System.out.println("C"); } }.start();

// 4. lambda, Runnable has only one method
new Thread(() -> System.out.println("D")).start();
```
The two standard ways are shown running together in the program for
question 25 and question 28.

### Conclusion
The two textbook methods are Thread and Runnable. The lambda and executor forms
are shortcuts built on the same Runnable idea.

---

---

## Q.9(a) Define multi-threaded programming, thread priorities, synchronization, messaging and the main thread in Java.

*June/July 2025 Makeup, Q.9(a), 5 marks.*

The first, second and fifth terms belong to this module and are answered
below. Synchronization and messaging are covered in the synchronization
section of the syllabus.

### Definition
- **Multi-threaded programming**: writing a program as several threads that run
  concurrently and share the same memory, so that work happens in parallel.
- **Thread priority**: a number from 1 to 10 that hints the scheduler about how
  important a thread is.
- **Main thread**: the first thread of every Java program, created by the JVM,
  which executes `main()` and from which all other threads are created.

### Points
1. Priorities are constants in `Thread`: `MIN_PRIORITY` is 1, `NORM_PRIORITY` is
   5, `MAX_PRIORITY` is 10.
2. A new thread inherits the priority of the thread that created it.
3. `setPriority(int)` sets it, `getPriority()` reads it.
4. A higher priority thread is preferred by the scheduler and can preempt a
   lower priority one. Priority is a hint, not a guarantee.
5. Setting a value outside 1 to 10 throws `IllegalArgumentException`.
6. The main thread is important because it creates the child threads, and it is
   usually the last to finish because it does the shutdown work.
7. `Thread.currentThread()` gives a reference to the main thread, and then its
   name, priority and state can be changed like any other thread.

### Syntax
```java
Thread t = Thread.currentThread();     // main thread
t.setPriority(Thread.MAX_PRIORITY);
t.setName("MainThread");
```

### Conclusion
These definitions are short: many threads in one program, a 1 to 10 priority
hint, and a main thread that starts everything.

---

# Part G: Creating Multiple Threads

---

## Q.10(c) Develop a Java program to illustrate creation of threads using runnable interface (start method start each of the newly created thread. Inside the run method there is sleep() method for suspending the thread for 500 milliseconds).

*June/July 2025 Makeup, Q.10(c), 10 marks.*

### Definition
Here the task is written in a class that implements `Runnable`. Two `Thread`
objects are created around that task, and `start()` is called on each. Inside
`run()`, `sleep(500)` suspends the thread.

### Points
1. `Task implements Runnable` and defines `run()`.
2. `new Thread(new Task("Task-1"))` wraps the task in a thread.
3. `start()` creates the new stack and calls `run()` there.
4. `Thread.sleep(500)` pauses the running thread for 500 ms.
5. `sleep()` must be in try-catch because `run()` cannot declare `throws`.
6. The sleep makes the two tasks interleave, so both print step 1 before either
   prints step 2.
7. `join()` makes main wait for both threads.
8. This design is preferred over extending Thread because `Task` can still
   extend another class.

### Syntax
```java
class Task implements Runnable {
    public void run() {
        try { Thread.sleep(500); } catch (InterruptedException e) { }
    }
}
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

Both tasks print step 1 first, then both wake up after 500 ms and print step 2.
That is the effect of the sleep call.

### Conclusion
Runnable plus `new Thread(task)` plus `start()` plus `sleep(500)` gives two
threads that suspend and resume independently.

---

# Part H: Thread Methods, isAlive(), join() and Priorities

---
