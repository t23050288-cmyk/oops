# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2025

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(b) Define an exception, with syntax explain all five keywords used in exception handling.

*Dec2025/Jan2026, Q.7(c), 6 marks. Also June/July 2025, Q.7(b), 10 marks ("What is an exception? Explain the followings: (i) try (ii) catch (iii) throw (iv) throws (v) finally").*

### Definition
An exception is an abnormal event that occurs during program execution and
disturbs the normal flow. It is represented as an object of a class derived from
`Throwable`.

### Points
1. `try` holds the code that may fail. It must be followed by catch or finally.
2. `catch` receives the exception object and handles it. The parameter type
   decides which exception it can catch.
3. `throw` is used by the programmer to raise an exception on purpose. It takes
   one object: `throw new ExceptionType("message");`
4. `throws` is written in a method signature. It informs the caller that this
   method may pass some exception upward.
5. `finally` is the cleanup block. It runs in every case: normal exit, caught
   exception, uncaught exception, even a `return`.
6. `try` and `catch` go together in the method body. `throws` goes in the
   declaration. `throw` goes inside a statement.

### Syntax
```java
returnType methodName(params) throws ExceptionType {   // throws
    try {                                              // try
        if (bad) throw new ExceptionType("msg");        // throw
    } catch (ExceptionType e) {                         // catch
        // handle
    } finally {                                         // finally
        // cleanup
    }
}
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
Five keywords, five jobs: try guards, catch handles, throw raises, throws
warns, finally cleans up.

---

---

## Q.8(b) Explain the following terms with respect to packages (i) Built-in Exceptions (ii) Access protection for packages

*June/July 2025, Q.8(b), 10 marks.*

Part (i) is answered here. Part (ii), access protection, belongs to the
packages set.

### Definition
Built in exceptions are the ready made exception classes supplied by the Java
class library. They are grouped inside `java.lang` and the other standard
packages.

### Points
1. `java.lang` is imported automatically into every program, so its exception
   classes need no import.
2. The most general class is `Throwable`. Under it are `Exception` and `Error`.
3. Most built in exceptions used in daily code are children of
   `RuntimeException`, which is under `Exception`.
4. **Unchecked (RuntimeException) list**: `ArithmeticException`,
   `ArrayIndexOutOfBoundsException`, `ArrayStoreException`,
   `ClassCastException`, `IllegalArgumentException`,
   `IllegalMonitorStateException`, `NegativeArraySizeException`,
   `NullPointerException`, `NumberFormatException`, `SecurityException`,
   `StringIndexOutOfBoundsException`, `UnsupportedOperationException`.
5. **Checked list in java.lang**: `ClassNotFoundException`,
   `CloneNotSupportedException`, `IllegalAccessException`,
   `InstantiationException`, `InterruptedException`, `NoSuchFieldException`,
   `NoSuchMethodException`.
6. Other packages add their own, for example `java.io.IOException` and
   `java.io.FileNotFoundException`, `java.sql.SQLException`.
7. Built in exceptions carry a message. Printing the object prints the class
   name and the message.

### Syntax
```java
try { ... } catch (ArithmeticException e) { ... }   // no import needed
import java.io.IOException;                         // other packages need import
```

### Conclusion
Knowing the built in exception list saves work, because most common failures
already have a standard class to catch.

---

# Part D: Creating Your Own Exception Subclasses

---

## Q.8(a) How do you create your own exception class? Explain with a program.

*June/July 2025, Q.8(a), 10 marks. Also Dec2025/Jan2026, Q.8(b), 7 marks, and Model Set 1, Q.8(b), 7 marks.*

### Definition
A user defined exception, also called a custom exception, is a class written by
the programmer that extends `Exception` or `RuntimeException`. It is used when
the built in exceptions cannot describe the error of the application.

### Points (steps)
1. **Choose the parent.** Extend `Exception` to make a checked exception.
   Extend `RuntimeException` to make an unchecked one.
2. **Declare the class.** `class MyException extends Exception { }`
3. **Add a no argument constructor** if the exception may be thrown without a
   message.
4. **Add a constructor that takes a string** and calls `super(msg)`, so
   `getMessage()` works.
5. **Add extra fields** if the handler needs more details, for example the wrong
   value or an error code.
6. **Override `toString()`** if you want a custom printed form.
7. **Throw it** with `throw new MyException(...)` where the rule is broken.
8. **Declare it** with `throws` in the method header if it is checked.
9. **Catch it** with a `catch (MyException e)` block at the caller.
10. Once thrown it behaves exactly like a built in exception, including
    propagation and stack trace.

### Syntax
```java
class MyException extends Exception {
    MyException() { super(); }
    MyException(String msg) { super(msg); }
}

void check() throws MyException {
    if (bad) throw new MyException("message");
}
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
Write the class, extend Exception, pass the message to super, throw it where
the rule breaks, catch it at the caller. That is the whole recipe.

---

---

## Q.9(a) What is multithreading? List and explain the methods to implement multithreading.

*June/July 2025, Q.9(a), 10 marks.*

### Definition
**Multithreading** is the ability of a program to run two or more threads at
the same time. Each thread does a separate job, and all of them share the same
memory of the program.

### Points
1. It is a form of multitasking. Process based multitasking runs several
   programs, thread based multitasking runs several threads of one program.
2. Threads are light weight. Context switching between them is cheap because
   they share one address space.
3. On a single CPU the threads share time, which looks like parallel work. On a
   multi core CPU they really run in parallel.
4. The main uses are: keeping the UI responsive, doing background work, servers
   handling many clients, and games with animation.
5. Java supports multithreading in the language itself, through
   `java.lang.Thread` and `java.lang.Runnable`.

### Methods to implement multithreading
1. **Extending the Thread class**
   - Write `class MyThread extends Thread`.
   - Override `public void run()`.
   - Create the object and call `start()`.
   - Advantage: short and direct. Disadvantage: no other class can be extended.
2. **Implementing the Runnable interface**
   - Write `class MyTask implements Runnable` with `run()`.
   - Create `Thread t = new Thread(new MyTask())`.
   - Call `t.start()`.
   - Advantage: the class can still extend another class, and task is separate
     from thread. This is the recommended way.
3. **Using an anonymous class or lambda** (short form of Runnable)
   - `new Thread(() -> work()).start();`
4. **Using `ExecutorService`** (thread pool)
   - `ExecutorService pool = Executors.newFixedThreadPool(3);`
   - `pool.submit(task);` reuses threads instead of creating new ones.

### Syntax
```java
class MyThread extends Thread { public void run() { } }
new MyThread().start();

class MyTask implements Runnable { public void run() { } }
new Thread(new MyTask()).start();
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

The two lines may swap places on another run, since the two threads are
independent.

### Conclusion
Multithreading means many flows of control in one program, and Java implements
it through Thread, Runnable, lambdas and thread pools.

---

---

## Q.10(a) List and explain benefits of multi-threading.

*June/July 2025, Q.10(a), 10 marks.*

### Definition
Multithreading lets one program do several jobs at the same time by running
several threads inside it.

### Points (benefits)
1. **Better CPU use**: when one thread waits for I/O, the CPU runs another
   thread. Idle time is reduced.
2. **Responsiveness**: in a GUI, a long job runs in a background thread and the
   window still reacts to clicks.
3. **Parallel work on multicore**: threads are distributed across cores, so the
   total work finishes faster.
4. **Cheap context switch**: threads share one address space, so switching is
   much cheaper than switching processes.
5. **Easy sharing of data**: threads share the heap, so no special IPC
   mechanism is needed to pass data.
6. **Lower memory cost**: a thread needs only a stack, not a whole new process
   image. Thousands of threads are possible.
7. **Better structure**: a program can be split into independent tasks, each
   with its own thread, which is easier to design than one big loop.
8. **Server handling**: a server can give each client its own thread, so many
   clients are served at once.
9. **Faster startup than processes**: creating a thread is quicker than creating
   a process.
10. **Natural fit for Java**: the language and library support it directly, with
    `Thread`, `Runnable`, executors and concurrent collections.

### Syntax
```java
Thread t = new Thread(() -> doBackgroundWork());
t.start();        // UI thread stays free
```

### Conclusion
The benefits come down to three things: better CPU use, faster response, and
cheaper sharing of data.

---

---
