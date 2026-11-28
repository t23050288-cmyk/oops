# Module 4. Exception Handling and Multithreading

Covers: exception basics, exception types, uncaught exceptions, try and catch, multiple
catch, nested try, throw, throws, finally, built in exceptions, user defined exceptions,
chained exceptions, the thread model, the main thread, creating threads, multiple
threads, isAlive() and join(), priorities, thread state.

---

## 1. Exception Handling Fundamentals

**In plain words:** An exception is an abnormal event that happens while a program is
running. It breaks the normal flow of instructions. Java lets your code catch that event
and continue instead of crashing.

**Points:**
1. Errors come in two groups. Compile time errors are syntax mistakes, found by `javac`.
2. Run time errors happen while the program runs. An exception is a run time error.
3. Example causes: divide by zero, opening a file that does not exist, bad array index.
4. When a run time error happens, Java creates an exception object and throws it.
5. That object can be handled by your code or by the default run time system.
6. Five keywords do all the work: `try`, `catch`, `throw`, `throws`, `finally`.
7. Handling keeps the program alive and prints a clear message instead of a crash.
8. An exception object carries a type, a message, and a stack trace.

**Syntax:**
```java
try { risky(); } catch (ExceptionType e) { handle(); } finally { cleanup(); }
```

**Tiny example:**
```java
class Demo {
    public static void main(String[] a) {
        int x = 10 / 0;   // ArithmeticException thrown here
    }
}
```

---

## 2. Exception Types: Checked and Unchecked

**In plain words:** All throwable things in Java come from one parent class called
`Throwable`. Under it sit `Error` and `Exception`. Exceptions are further split into
checked and unchecked, based on whether the compiler forces you to handle them.

**Points:**
1. `Throwable` is the root. It has two children: `Error` and `Exception`.
2. `Error` means a serious JVM level problem, like `OutOfMemoryError`. Do not catch it.
3. `Exception` covers normal problems your program can recover from.
4. **Checked exceptions** are checked by the compiler. You must catch them or declare
   `throws`. Example: `IOException`, `FileNotFoundException`.
5. **Unchecked exceptions** are children of `RuntimeException`. The compiler does not
   force you to handle them. Example: `ArithmeticException`, `NullPointerException`.
6. Rule to remember: checked means must handle, unchecked means your choice.
7. Unchecked ones usually point to a bug in your logic, so fix the code, not the catch.
8. `Error` and `RuntimeException` and their subclasses are the only ones exempt from
   the `throws` rule.

**Syntax:**
```java
class MyException extends Exception { }        // checked
class MyRunException extends RuntimeException { }   // unchecked
```

**Tiny example:**
```java
void read() throws java.io.IOException { }   // compiler forces this declaration
```

---

## 3. Uncaught Exceptions

**In plain words:** If no catch block matches a thrown exception, the JVM's default
handler takes over. It prints the exception details and stops the program.

**Points:**
1. The default handler prints the exception type, the message, and a stack trace.
2. Then the program terminates at once. Lines after the error do not run.
3. The stack trace lists the method calls in order. The top line is where it happened.
4. An uncaught exception in `main` ends the whole program.
5. An uncaught exception in a child thread kills only that thread, not the others.
6. Reading the stack trace top down tells you the exact line to fix.
7. This is what students see as the red error output in the console.

**Syntax:**
```java
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

**Tiny example:**
```java
class Demo {
    public static void main(String[] a) {
        System.out.println(5 / 0);        // no try, so JVM prints the trace
        System.out.println("not printed");
    }
}
```

---

## 4. The try and catch Blocks

**In plain words:** Put the risky code inside `try`. Put the repair code inside `catch`.
If the risky code fails, Java jumps straight to the matching catch block.

**Points:**
1. `try` holds the code that may throw an exception.
2. `catch` holds the code that handles that exception.
3. `try` cannot stand alone. It needs `catch`, `finally`, or both.
4. When an exception is thrown, the rest of the try block is skipped.
5. Control moves to the first catch whose type matches, or is a parent of, the thrown type.
6. If nothing is thrown, the catch block is skipped and execution goes on normally.
7. After the catch finishes, execution continues with the next statement after it.
8. The catch parameter gives you the exception object, so you can print `e` or `e.getMessage()`.

**Syntax:**
```java
try { riskyCode(); } catch (ExceptionType e) { System.out.println(e); }
```

**Tiny example:**
```java
class Demo {
    public static void main(String[] a) {
        int[] arr = new int[2];
        try {
            System.out.println(arr[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Bad index: " + e);
        }
        System.out.println("Out of the block");
    }
}
```

---

## 5. Multiple catch Blocks

**In plain words:** One `try` can have several catch blocks, one for each kind of error.
Java checks them from top to bottom and runs only the first one that matches.

**Points:**
1. Write the catch blocks one after another under a single `try`.
2. Only one catch block runs for one exception. The rest are skipped.
3. Order matters. Put the most specific type first, the general type last.
4. If a parent type like `Exception` comes first, the child catches below become
   unreachable and the compiler reports an error.
5. This is useful when one block of code can fail in different ways.
6. You can have as many catch blocks as you need.
7. A common last catch is `catch (Exception e)` as a safety net.

**Syntax:**
```java
try { } catch (ArithmeticException e) { } catch (ArrayIndexOutOfBoundsException e) { }
```

**Tiny example:**
```java
class MultiCatch {
    public static void main(String[] args) {
        try {
            int a = args.length;             // 0 if no arguments
            System.out.println(50 / a);
            int[] c = {1};
            System.out.println(c[5]);
        } catch (ArithmeticException e) {
            System.out.println("Division by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bound");
        }
    }
}
```

---

## 6. Nested try Statements

**In plain words:** A try block can sit inside another try block. The inner try handles
small local problems, and anything it cannot handle moves up to the outer try.

**Points:**
1. Nesting means one try catch block is written inside another try block.
2. The inner try catches errors from its own few lines only.
3. If the inner catch does not match, the outer catch gets a chance to handle it.
4. If the inner catch itself throws, the outer catch handles that new exception.
5. This gives fine control: handle local errors locally, pass the rest upward.
6. Inner blocks are searched first, then the outer ones.
7. Do not nest too deep. Two levels are usually enough and more is hard to read.

**Syntax:**
```java
try { try { } catch (A e) { } } catch (B e) { }
```

**Tiny example:**
```java
class NestedTry {
    public static void main(String args[]) {
        try {
            int a = Integer.parseInt(args[0]);   // outer try: bad number format
            int b = Integer.parseInt(args[1]);
            try {
                System.out.println(a / b);       // inner try: divide by zero
            } catch (ArithmeticException e) {
                System.out.println("Divide by zero");
            }
        } catch (NumberFormatException e) {
            System.out.println("Incorrect argument type");
        }
    }
}
```

---

## 7. The throw Statement

**In plain words:** `throw` lets you raise an exception yourself, on purpose. You create
the exception object and hand it over to Java, which then looks for a matching catch.

**Points:**
1. `throw` is used to throw an exception explicitly from your code.
2. You can throw only an object of `Throwable` or one of its subclasses.
3. Program execution stops at the `throw` line.
4. Java then searches for the closest catch block that matches the type.
5. You can get a throwable object in two ways: from a catch parameter, or with `new`.
6. `new NullPointerException("test")` creates one with the message "test".
7. It is often used to validate input and stop bad data early.
8. A method that throws a checked exception must also declare it with `throws`.

**Syntax:**
```java
throw new ArithmeticException("bad value");
```

**Tiny example:**
```java
class Test {
    static void check(int age) {
        if (age < 18)
            throw new ArithmeticException("Not allowed");
        System.out.println("Allowed");
    }
    public static void main(String[] a) {
        try { check(15); }
        catch (ArithmeticException e) { System.out.println("Caught " + e.getMessage()); }
    }
}
```

---

## 8. The throws Clause

**In plain words:** `throws` is written in a method's signature. It tells the caller
which exceptions this method may produce, so the caller can be ready to handle them.

**Points:**
1. `throws` declares the exceptions a method may throw. It does not throw anything itself.
2. It is only a warning to the caller. The real throwing is done by `throw`.
3. The caller must either catch the exception or declare `throws` as well.
4. It is required for checked exceptions.
5. It is optional for `Error`, `RuntimeException`, and their subclasses.
6. You can list several exception types, separated by commas.
7. Remember the difference: `throw` raises one object now, `throws` announces types.
8. Declaring a checked exception you never throw is allowed but pointless.

**Syntax:**
```java
void readFile() throws IOException, SQLException { }
```

**Tiny example:**
```java
class Test {
    static void check() throws ArithmeticException {
        throw new ArithmeticException("demo");
    }
    public static void main(String args[]) {
        try { check(); }
        catch (ArithmeticException e) { System.out.println("caught " + e); }
    }
}
```

---

## 9. The finally Block

**In plain words:** `finally` holds code that must run no matter what. It runs whether
the try succeeded, whether a catch ran, or even whether the method is returning.

**Points:**
1. `finally` is guaranteed to execute after the try and any catch block.
2. It runs when try succeeds, when catch runs, and when try has a `return`.
3. It is used for cleanup: closing files, closing connections, releasing locks.
4. Only `System.exit()` or a JVM crash can skip it.
5. `finally` can be used with `try` alone, without any catch block.
6. If both try and finally return a value, the finally value wins. Avoid that.
7. Keep `finally` short. Do not put risky code inside it.

**Syntax:**
```java
try { } catch (Exception e) { } finally { System.out.println("cleanup"); }
```

**Tiny example:**
```java
class FinallyDemo {
    static void division() {
        try {
            int num = 34, den = 0;
            System.out.println(num / den);
        } catch (ArithmeticException e) {
            System.out.println("Divide by zero");
        } finally {
            System.out.println("In the finally block");
        }
    }
    public static void main(String args[]) { division(); }
}
```

Output: `Divide by zero` then `In the finally block`.

---

## 10. Java's Built in Exceptions

**In plain words:** Java already defines many exception classes in `java.lang`. Since
`java.lang` is imported automatically, most of them are ready to use without any import.

**Points:**
1. Most common built in exceptions are subclasses of `RuntimeException`, so they are
   unchecked and available everywhere.
2. They are thrown automatically by the JVM when the matching error happens.
3. You only need to catch them. You rarely throw them yourself.
4. Other libraries define their own exceptions, like `IOException` in `java.io`.
5. Checked ones from `java.lang` include `InterruptedException` and
   `ClassNotFoundException`.
6. `StringIndexOutOfBoundsException` is for a bad index in a string.
7. `IllegalArgumentException` means a method was given a wrong argument.

**Common unchecked exceptions:**

| Exception | Meaning |
|---|---|
| `ArithmeticException` | Arithmetic error, such as divide by zero |
| `ArrayIndexOutOfBoundsException` | Array index is outside the array |
| `ArrayStoreException` | Wrong type stored into an array |
| `ClassCastException` | Invalid cast between types |
| `IllegalArgumentException` | Illegal argument passed to a method |
| `NegativeArraySizeException` | Array created with a negative size |
| `NullPointerException` | Using a null reference |
| `NumberFormatException` | Bad string to number conversion |
| `StringIndexOutOfBoundsException` | Index outside the string |
| `UnsupportedOperationException` | Operation not supported |

**Syntax:**
```java
catch (NumberFormatException e) { System.out.println("Not a number"); }
```

**Tiny example:**
```java
class Demo {
    public static void main(String[] a) {
        try {
            int n = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Bad number: " + e.getMessage());
        }
    }
}
```

---

## 11. Creating Your Own Exception Subclasses

**In plain words:** You can define your own exception class by extending `Exception`.
It then behaves like any other exception. You throw it yourself when your own rule is
broken.

**Points:**
1. Extend `Exception` for a checked exception, or `RuntimeException` for an unchecked one.
2. Choose the parent carefully. Most custom exceptions are checked.
3. Provide a no argument constructor and a constructor that takes a message.
4. Call `super(msg)` in the constructor so `getMessage()` works.
5. Override `toString()` if you want a custom printed message.
6. Throw it with `throw` and catch it like any normal exception.
7. Name it with the `Exception` suffix, for example `InvalidAgeException`.
8. A checked custom exception must be declared with `throws` or caught.

**Syntax:**
```java
class MyException extends Exception { MyException(String m) { super(m); } }
```

**Tiny example:**
```java
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) { super(msg); }
}
class Test {
    public static void main(String[] a) {
        int age = 15;
        try {
            if (age < 18) throw new InvalidAgeException("You are too young");
        } catch (InvalidAgeException e) {
            System.out.println("Result: " + e.getMessage());
        }
    }
}
```

---

## 12. Chained Exceptions

**In plain words:** Chaining means one exception is caused by another. The new exception
keeps a link to the old one, so you can see the full story when you print it.

**Points:**
1. A chained exception is one that happens because of an earlier exception.
2. The second exception stores the first as its **cause**.
3. This is used when you convert a low level error into a clear application error.
4. `Throwable` has constructors that accept a cause: `Throwable(Throwable)` and
   `Throwable(String, Throwable)`.
5. `initCause(Throwable)` sets the cause later. `getCause()` reads it back.
6. Printing the stack trace shows "Caused by:" and then the original error.
7. This helps debugging because the real root cause is never lost.

**Syntax:**
```java
throw new MyException("read failed", ioe);
```

**Tiny example:**
```java
class Wrap {
    static void load() {
        try {
            int n = Integer.parseInt("x");
        } catch (NumberFormatException e) {
            throw new RuntimeException("Load failed", e);   // e is the cause
        }
    }
    public static void main(String[] a) {
        try { load(); }
        catch (RuntimeException e) {
            System.out.println(e.getMessage() + " caused by " + e.getCause());
        }
    }
}
```

---

## 13. The Java Thread Model

**In plain words:** A running program is a process. Inside it, a thread is one flow of
control. Java lets a single program run many threads at the same time, and calls this
multithreading.

**Points:**
1. A process is a program in execution. A thread is a single path of execution inside it.
2. Multitasking is either process based or thread based.
3. Thread based multitasking runs many threads of the same program concurrently.
4. Threads share one memory space, so they are called lightweight processes.
5. A process is a heavyweight task. Context switching between processes costs more.
6. Context switching between threads is cheap because they share the same address space.
7. Java controls thread scheduling itself, unlike process multitasking.
8. The aim is to use idle CPU time and keep the program responsive.

**Syntax:**
```java
Thread t = new Thread();
```

**Tiny example:**
```java
class Model {
    public static void main(String[] a) {
        System.out.println("Main thread: " + Thread.currentThread().getName());
    }
}
```

---

## 14. The Main Thread

**In plain words:** Every Java program starts with one thread already running. It is
called the main thread, and the JVM creates it before calling `main()`.

**Points:**
1. When a program starts, the JVM creates the main thread and calls `main()` inside it.
2. It matters for two reasons: all child threads are created from it.
3. It is usually the last thread to finish, because it does shutdown work.
4. You can get a reference to it with `Thread.currentThread()`.
5. `setName()` changes its name, `getName()` reads it.
6. The JVM also runs housekeeping threads, like the garbage collector, beside it.
7. A thread dies naturally when `run()` ends, or can be interrupted.

**Syntax:**
```java
Thread t = Thread.currentThread();
```

**Tiny example:**
```java
class MainThreadDemo {
    public static void main(String args[]) {
        Thread t = Thread.currentThread();
        System.out.println("Current thread: " + t);
        t.setName("My Thread");
        System.out.println("After name change: " + t);
    }
}
```

---

## 15. Creating a Thread

**In plain words:** There are two ways to make a thread. Extend the `Thread` class and
override `run()`, or implement `Runnable` and hand it to a `Thread` object.

**Points:**
1. `run()` holds the code the thread will execute. It is the heart of the thread.
2. Way one: `class A extends Thread` and override `public void run()`.
3. Way two: `class A implements Runnable` and override `public void run()`.
4. Create the object, then call `start()`. Never call `run()` directly.
5. `start()` creates a new call stack and then calls `run()` in the new thread.
6. Calling `run()` directly just runs it like a normal method in the current thread.
7. Extending `Thread` uses up your one superclass slot. `Runnable` leaves it free.
8. `Runnable` is preferred when your class must extend some other class.

**Syntax:**
```java
class A extends Thread { public void run() { } }   new A().start();
```

**Tiny example:**
```java
class A extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++)
            System.out.println("From A: " + i);
    }
    public static void main(String[] a) { new A().start(); }
}
```

---

## 16. Creating Multiple Threads

**In plain words:** A program can start as many threads as it needs. Each one runs its
own copy of `run()`, and the scheduler decides who runs when.

**Points:**
1. Start each thread with its own object. Do not call `start()` twice on one object.
2. A common pattern: the constructor saves the name, builds the `Thread`, and calls `start()`.
3. Give each thread a name so the output can be told apart.
4. `Thread.sleep(ms)` pauses a thread and may throw `InterruptedException`.
5. Output order is not fixed. The scheduler decides the order.
6. Let `main` sleep or `join()` so it does not exit before the children finish.
7. If `main` ends early, child threads may be cut off.
8. This is where you see real interleaving of output lines.

**Syntax:**
```java
for (int i = 0; i < 3; i++) new Worker("T" + i).start();
```

**Tiny example:**
```java
class Worker implements Runnable {
    String name;
    Worker(String n) { name = n; new Thread(this, n).start(); }
    public void run() {
        try {
            for (int i = 3; i > 0; i--) {
                System.out.println(name + ": " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) { System.out.println(name + " interrupted"); }
        System.out.println(name + " exiting.");
    }
    public static void main(String[] a) throws InterruptedException {
        new Worker("One"); new Worker("Two"); new Worker("Three");
        Thread.sleep(2500);
        System.out.println("Main exiting.");
    }
}
```

---

## 17. isAlive() and join()

**In plain words:** `isAlive()` tells you if a thread is still running. `join()` makes
the calling thread wait until another thread finishes.

**Points:**
1. `isAlive()` returns `true` if the thread has started and not yet ended.
2. It returns `false` before `start()` and after `run()` finishes.
3. `join()` waits until the thread it is called on terminates.
4. `join(long ms)` waits at most that many milliseconds.
5. `join()` throws `InterruptedException`, so catch it or declare it.
6. These methods stop `main` from ending before its child threads finish.
7. `isAlive()` is only a check. `join()` actually waits.
8. Call `join()` on the `Thread` object, not on your `Runnable` object.

**Syntax:**
```java
if (t.isAlive()) t.join();
```

**Tiny example:**
```java
class Demo {
    public static void main(String[] a) throws InterruptedException {
        Thread t = new Thread(() -> System.out.println("working"));
        t.start();
        System.out.println("Alive before join: " + t.isAlive());
        t.join();
        System.out.println("Alive after join: " + t.isAlive());
    }
}
```

---

## 18. Thread Priorities

**In plain words:** Every thread has a priority number from 1 to 10. It is a hint to the
scheduler about which thread should get the CPU first.

**Points:**
1. Priority tells the scheduler how important a thread is.
2. Range is 1 to 10. `MIN_PRIORITY` is 1, `NORM_PRIORITY` is 5, `MAX_PRIORITY` is 10.
3. These are static final constants in the `Thread` class.
4. `setPriority(int)` changes the priority. `getPriority()` reads it.
5. A new thread inherits the priority of the thread that created it.
6. In theory a higher priority thread gets more CPU time. In practice it depends on the OS.
7. A higher priority thread may preempt a lower priority one that is running.
8. Never rely on priority for correctness. Use synchronization for that.

**Syntax:**
```java
t.setPriority(Thread.MAX_PRIORITY);   // same as 10
```

**Tiny example:**
```java
class P extends Thread {
    public void run() { System.out.println(getName() + " priority " + getPriority()); }
    public static void main(String[] a) {
        P p1 = new P(), p2 = new P(), p3 = new P();
        p1.setPriority(1);
        p2.setPriority(9);
        p3.setPriority(6);
        p1.start(); p2.start(); p3.start();
        System.out.println("p1 priority is " + p1.getPriority());
    }
}
```

---

## 19. Obtaining a Thread's State

**In plain words:** `getState()` tells you exactly where a thread is in its life cycle.
It returns one value from the `Thread.State` enum.

**Points:**
1. `getState()` returns a `Thread.State` value for that thread.
2. `NEW`: the thread object is created but `start()` is not called yet.
3. `RUNNABLE`: started and either running or waiting for the CPU.
4. `BLOCKED`: waiting to enter a `synchronized` block held by another thread.
5. `WAITING`: waiting indefinitely, for example inside `join()` or `wait()`.
6. `TIMED_WAITING`: waiting with a time limit, for example `sleep(1000)`.
7. `TERMINATED`: `run()` has finished and the thread is dead.
8. Checking states helps you debug hangs and missed wake ups.

**Syntax:**
```java
Thread.State s = t.getState();
```

**Tiny example:**
```java
class StateDemo {
    public static void main(String[] a) throws InterruptedException {
        Thread t = new Thread(() -> {
            try { Thread.sleep(300); } catch (InterruptedException e) { }
        });
        System.out.println(t.getState());   // NEW
        t.start();
        System.out.println(t.getState());   // RUNNABLE
        Thread.sleep(100);
        System.out.println(t.getState());   // TIMED_WAITING
        t.join();
        System.out.println(t.getState());   // TERMINATED
    }
}
```
