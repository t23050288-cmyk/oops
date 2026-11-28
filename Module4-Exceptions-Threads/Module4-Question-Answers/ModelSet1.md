# Module 4 — Exception Handling and Multithreading
## Paper: ModelSet1

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(c) Define an exception. What are the key terms used in exception handling? Explain.

*Model Set 1, Q.7(c), 6 marks.*

### Definition
An exception is a run time error condition that creates an object and changes
the normal sequence of execution.

### Key terms
1. **Exception**: the object that describes the error, for example
   `new ArithmeticException("/ by zero")`.
2. **Throwable**: the superclass of everything that can be thrown. It has two
   children, `Exception` and `Error`.
3. **try**: the guarded block. Code that may fail is written here.
4. **catch**: the handler block. It names the exception type it can handle.
5. **throw**: the statement that raises an exception object manually.
6. **throws**: the clause in a method header that lists exceptions the method
   may pass to its caller.
7. **finally**: the block that always executes, used to release resources.
8. **Checked exception**: must be handled or declared, else compile error.
9. **Unchecked exception**: a `RuntimeException`, not forced by the compiler.
10. **Stack trace**: the list of method calls printed by the default handler
    when an exception is not caught.
11. **Propagation**: passing an unhandled exception up to the calling method.
12. **Chained exception**: an exception that records another exception as its
    cause.

### Syntax
```java
try { ... } catch (Type e) { ... } finally { ... }   // the block
throw new Type("message");                           // raise
void m() throws Type { ... }                         // declare
```

### Conclusion
These terms are the vocabulary of the whole chapter, so a short definition of
each one is enough for 6 marks.

---

---

## Q.7(b) Write a program that contains one method that will throw an IllegalAccessException and use proper exception handles so that the exception should be printed.

*Model Set 1, Q.7(b), 7 marks.*

### Definition
`IllegalAccessException` is a **checked** exception from `java.lang`. It means
a program tried to use a class or member that it is not allowed to access. The
compiler forces the method to declare it.

### Points
1. It belongs to the checked family, so `throws` is compulsory.
2. The method that raises it must write
   `throws IllegalAccessException` in its header.
3. The caller must wrap the call in try-catch, or the code will not compile.
4. Printing `e` directly prints the class name and the message.
5. `getMessage()` prints only the message text.

### Syntax
```java
static void m() throws IllegalAccessException {
    throw new IllegalAccessException("message");
}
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
A checked exception must be declared by the thrower and caught by the caller,
and then it prints cleanly instead of killing the program.

---

---

## Q.8(c) Demonstrate the working of a nested try block with an example.

*Dec2025/Jan2026, Q.8(c), 6 marks. Also Model Set 1, Q.8(c), 6 marks.*

### Definition
A **nested try** is a try block written inside another try block. It is used
when one piece of risky code has a smaller risky part inside it, and each level
needs its own handler.

### Points
1. The inner try handles its own exceptions first with its own catch.
2. If the inner catch cannot handle the exception, it is passed to the **outer**
   try's catch blocks.
3. If the outer block also fails to handle it, the exception goes to the caller.
4. If the inner try has no catch for a type, the outer catch catches it. This is
   the main use of nesting.
5. Each try is independent. A failure in the inner block does not skip the code
   before it in the outer block, but it does skip the rest of the outer try when
   it escapes.
6. Nesting is also used to keep a broad handler outside and a specific handler
   inside.

### Syntax
```java
try {
    // outer statements
    try {
        // inner statements
    } catch (InnerType e) {
        // inner handler
    }
    // more outer statements
} catch (OuterType e) {
    // outer handler
}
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

Look at the output carefully. The first inner try handles its own divide by
zero. The second inner try throws an array index error, its catch expects
arithmetic so it cannot handle it, and the outer catch takes it. That also
skips the line "outer try ends".

### Conclusion
Nested try gives two levels of protection, the inner one for local errors and
the outer one as a safety net.

---

---

## Q.8(b) How do you create your own exception class? Explain with a program.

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

## Q.9(a) Define a thread. Also discuss the different ways of creating a thread.

*Dec2023/Jan2024, Q.9(a), 6 marks. Also Model Set 1, Q.9(a), 7 marks ("What do you mean by a thread? Explain the different ways of creating threads").*

### Definition
A **thread** is a single flow of control inside a program. It is a light weight
process. Several threads can run in parallel inside one program and they share
the same memory.

### Points
1. A program in execution is a **process**. A process can be split into smaller
   independent units called threads.
2. Every Java program has at least one thread, the **main thread**, created by
   the JVM.
3. Threads of one program share the heap and the class variables, but each
   thread has its own stack and its own program counter.
4. Because they share memory, threads communicate cheaply. Context switching
   between threads is also cheaper than between processes.
5. A thread dies when `run()` returns, or when `stop()` is called (deprecated),
   or when it is interrupted and exits.
6. There are **two ways** to create a thread in Java.
7. **Way 1:** extend the `Thread` class and override `run()`.
8. **Way 2:** implement the `Runnable` interface and pass the object to a
   `Thread` constructor.
9. In both ways the actual work is written in `run()`, and the thread is started
   with `start()`, never by calling `run()` directly.
10. `start()` creates a new call stack and the JVM calls `run()` in that new
    stack. Calling `run()` directly just runs it like a normal method in the
    current thread.

### Syntax
```java
class MyThread extends Thread {                 // way 1
    public void run() { }
}
new MyThread().start();

class MyTask implements Runnable {              // way 2
    public void run() { }
}
new Thread(new MyTask()).start();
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

The two sets of lines are mixed, which shows the threads are running
concurrently. The exact order changes from run to run.

### Conclusion
A thread is one flow of control, and Java gives two ways to make one: extend
Thread or implement Runnable.

---

---

## Q.10(a) Define Multithreading, write a program to create multiple threads in java.

*Dec2025/Jan2026, Q.10(a), 7 marks. Also Model Set 1, Q.10(a), 7 marks.*

### Definition
Multithreading is the technique of running two or more threads at the same time
inside one program, where all threads share the same memory.

### Points
1. Every program starts with one thread, `main`.
2. `main` can create any number of child threads with `new Thread(...)`.
3. Each child runs its own copy of `run()` in its own stack.
4. The order of execution is decided by the scheduler, so output order changes.
5. `start()` must be used. Calling `run()` directly would run the code in the
   main thread and there would be no concurrency.
6. `sleep(ms)` makes a thread pause, which lets other threads run and makes the
   interleaving visible.
7. `join()` in main makes main wait for the children, so the program does not
   end early.

### Syntax
```java
Thread t1 = new Thread(new Task());
t1.start();
t1.join();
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

The three threads take turns. If you run it again the lines will be in a
different order, and that is normal for threads.

### Conclusion
Three Thread objects, three `start()` calls and three `join()` calls, and the
program has three children running along with main.

---

---
