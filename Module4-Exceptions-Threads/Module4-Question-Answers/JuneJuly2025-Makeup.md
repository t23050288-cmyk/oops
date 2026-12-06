# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(a) Define package, access protection, import packages, exception and exception types in Java.

*June/July 2025 Makeup, Q.7(a), 5 marks.*

### Definition
An exception is a sudden error while the program runs.
Every exception type belongs to one of three baskets.
Like three hospital wards: general, serious and emergency.

Package and access protection belong to the packages set.

### Remember
**C-U-E** = Checked, Unchecked, Error.

### Points
1. **Checked** = the compiler checks it at compile time.
2. **Duty** = we must catch it or declare it with `throws`.
3. **Checked set** = `IOException`, `SQLException`, `InterruptedException`.
4. **Unchecked** = children of `RuntimeException`.
5. **No force** = the compiler does not make us handle them.
6. **Unchecked set** = `ArithmeticException`, `NullPointerException`.
7. **Error** = a JVM (Java machine) level problem.
8. **Error rule** = our code does not handle these.
9. **Error set** = `OutOfMemoryError`, `StackOverflowError`.

### Syntax
```java
try { risky(); } catch (ExceptionType e) { handle(e); }
```

### Example
```java
try {
    int x = 5 / 0;
} catch (RuntimeException e) {          // unchecked
    System.out.println("Caught " + e);
}
```

### Exam tip
Draw the three baskets first, then one line for each. 5 minutes.

---

---

## Q.8(b) Explain the general form of an exception handling block and throws clause in Java exception handling.

*June/July 2025 Makeup, Q.8(b), 5 marks.*

### Definition
The general form is a fixed recipe for handling errors.
It is one try, then catch blocks, then finally.
Like a recipe card: same steps every time you cook.

### Remember
**T-C-F-TH** = Try, Catch, Finally, Throws.

### Points
1. **Order** = try, then one or more catch, then finally.
2. **Optional** = finally may be left out.
3. **throws place** = after the parameter list, before the body.
4. **Many types** = list exceptions with commas between them.
5. **No raise** = `throws` only warns the caller.
6. **Checked rule** = the clause is compulsory for checked exceptions.
7. **Caller duty** = the caller catches it or declares it again.

### Syntax
```java
try { risky(); } catch (IOException e) { handle(e); } finally { cleanup(); }   // header: void read() throws IOException { }
```

### Example
```java
static void read() throws IOException {          // warns the caller
    throw new IOException("no file");
}
try { read(); } catch (IOException e) { System.out.println(e); }
```

### Exam tip
Write the block order first, then the throws line. 5 minutes.

---

# Part B: Nested try, throw and throws, finally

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
what may come.

---

# Part B: Nested try, throw and throws, finally

---

## Q.8(c) Develop a Java program to raise a custom exception for division by zero using try, catch, throw and finally.

*Dec2024/Jan2025, Q.7(c), 8 marks. Also June/July 2025 Makeup, Q.8(c), 10 marks.*

### Definition
This program checks the divisor before it divides.
It raises its own error instead of waiting for the JVM.
Like a careful cashier who checks the amount before pressing the button.

### Remember
**C-T-D-C-F** = Check, Throw, Declare, Catch, Finally.

### Points
1. **Class** = `DivideByZeroException extends Exception`, so it is checked.
2. **Check** = `divide()` tests `b == 0` before dividing.
3. **Throw** = it uses `throw` to raise the custom object.
4. **Declare** = the header writes `throws DivideByZeroException`.
5. **Try** = `main` wraps the call in a try block.
6. **Catch** = a catch block handles the error.
7. **Finally** = it prints a line for every attempt.
8. **Full flow** = check, throw, declare, catch, clean up.
9. **Reuse** = the same pattern fits any business rule.

### Syntax
```java
int divide(int a, int b) throws DivideByZeroException { if (b == 0) throw new DivideByZeroException("zero"); return a / b; }
```

### Example
```java
try {
    System.out.println(divide(10, 0));
} catch (DivideByZeroException e) {
    System.out.println("caught: " + e.getMessage());
} finally { System.out.println("attempt done"); }
```

### Exam tip
Write the five step flow first, then the try-catch-finally. 8 minutes.

---

# Part E: Chained Exceptions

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
try, catch, throw, throws and finally all sit in one small program. The finally
line runs on both paths.

---

# Part E: Chained Exceptions

---

## Q.9(b) Explain the different methods of creating threads in Java.

*June/July 2025 Makeup, Q.9(b), 5 marks.*

### Definition
There are several doors to start a thread.
Each door ends with `start()` and the work stays in `run()`.
Like several doors that open into the same room.

### Remember
**E-R-A-L-X** = Extend, Runnable, Anonymous, Lambda, eXecutor.

### Points
1. **Extend** = override `run()`, create the object, call `start()`.
2. **Runnable** = write `run()`, wrap it in `new Thread(obj)`.
3. **Anonymous** = a class with no name, written inside `new Thread()`.
4. **Anonymous form** = `new Thread() { public void run() { } }.start();`
5. **Lambda** = `new Thread(() -> work()).start();`
6. **Executor** = `Executors.newFixedThreadPool(3)` then `submit(task)`.
7. **Reuse** = an executor (a pool manager) reuses threads.
8. **Same core** = `run()` holds the code, `start()` launches it.

### Syntax
```java
new Thread(() -> task()).start();   // or: Executors.newFixedThreadPool(3).submit(task);
```

### Example
```java
Runnable r = () -> System.out.println("running");
new Thread(r).start();
new Thread(() -> System.out.println("lambda thread")).start();
```

### Exam tip
Write the five doors as a list first, then one line each. 5 minutes.

---

---

## Q.9(a) Define multi-threaded programming, thread priorities, synchronization, messaging and the main thread in Java.

*June/July 2025 Makeup, Q.9(a), 5 marks.*

### Definition
Multithreaded programming runs many threads in one program.
Priority, synchronization and messaging control how they share work.
Like a ticket counter with a VIP line and a turn system.

### Remember
**M-P-S-M-T** = Multithreading, Priority, Synchronization, Messaging, main Thread.

### Points
1. **Multithreading** = many threads run inside one program.
2. **Priority** = a number from 1 to 10 that hints at importance.
3. **Constants** = `MIN_PRIORITY` 1, `NORM_PRIORITY` 5, `MAX_PRIORITY` 10.
4. **Inherit** = a new thread takes the priority of its creator.
5. **Methods** = `setPriority(int)` sets it, `getPriority()` reads it.
6. **Hint only** = a higher priority is picked first, but not promised.
7. **Range** = a value outside 1 to 10 throws `IllegalArgumentException`.
8. **Synchronization** = threads take turns on shared code.
9. **Messaging** = threads talk through shared objects or `wait()`, `notify()`.
10. **Main thread** = the JVM creates it and calls `main()` inside it.

### Syntax
```java
Thread.currentThread().setPriority(Thread.MAX_PRIORITY);
```

### Example
```java
Thread t = Thread.currentThread();
System.out.println(t.getName() + " " + t.getPriority());   // main 5
t.setPriority(Thread.MAX_PRIORITY);
System.out.println(t.getPriority());                        // 10
```

### Exam tip
Write the five words with one line each first. 5 minutes.

---

# Part G: Creating Many Threads

---

## Q.10(c) Develop a Java program to illustrate creation of threads using runnable interface (start method start each of the newly created thread. Inside the run method there is sleep() method for suspending the thread for 500 milliseconds).

*June/July 2025 Makeup, Q.10(c), 10 marks.*

### Definition
This program makes threads from a `Runnable` task.
Each task sleeps 500 ms between its steps.
Like one task sheet given to two workers.

### Remember
**R-W-S-J** = Runnable, Wrap, Sleep, Join.

### Points
1. **Task** = `Task implements Runnable` and defines `run()`.
2. **Wrap** = `new Thread(new Task("Task-1"))` puts it in a thread.
3. **Start** = `start()` makes a new stack and calls `run()`.
4. **Sleep** = `Thread.sleep(500)` pauses the running thread.
5. **Catch** = `sleep()` needs try-catch, because `run()` cannot throw.
6. **Turns** = the sleep makes the two tasks take turns.
7. **Together** = both print step 1 before either prints step 2.
8. **Join** = `join()` makes `main` wait for both threads.
9. **Better** = `Task` can still extend another class.

### Syntax
```java
new Thread(new Task("Task-1")).start();
```

### Example
```java
class Task implements Runnable {
    public void run() {
        System.out.println("step 1");
        try { Thread.sleep(500); } catch (InterruptedException e) { }
        System.out.println("step 2"); }
}
```

### Exam tip
Write the Runnable class first, then the Thread wrap. 8 minutes.

---

# Part H: Thread Methods, isAlive(), join() and Priorities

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
pause and resume on their own.

---

# Part H: Thread Methods, isAlive(), join() and Priorities

---
