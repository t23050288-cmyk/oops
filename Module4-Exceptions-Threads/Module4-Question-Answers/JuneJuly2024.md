# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2024

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(b) Give the general form of an exception handling block and write a Java program to illustrate multiple catch classes.

*June/July 2024, Q.7(b), 7 marks.*

### Definition
A **multiple catch** block is a single try followed by two or more catch
clauses, where each clause handles a different exception type.

### Points
1. One try can have any number of catch blocks.
2. When an exception is thrown, Java checks the catch clauses **top to bottom**
   and runs the first one whose type matches.
3. Only one catch block runs. The remaining catches are skipped.
4. Order matters. A specific exception must come before its superclass.
   Writing `catch (Exception e)` first makes the later blocks unreachable and
   the compiler reports an error.
5. A final `catch (Exception e)` acts as a safety net for anything not listed.
6. If the exception type does not match any catch, it propagates to the caller.

### Syntax
```java
try {
    // code
} catch (ExceptionType1 e1) {
    // handler 1
} catch (ExceptionType2 e2) {
    // handler 2
} catch (Exception e) {
    // last resort
}
```

### Program (`programs/Q06/MultipleCatchDemo.java`)
```java
public class MultipleCatchDemo {
    static void test(int a, int b, int index) {
        int[] arr = {10, 20, 30};
        try {
            int q = a / b;
            System.out.println("quotient = " + q);
            System.out.println("element = " + arr[index]);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: divide by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: bad index " + index);
        } catch (Exception e) {
            System.out.println("Some other exception");
        }
        System.out.println("--- end of test ---");
    }
    public static void main(String[] args) {
        test(20, 4, 1);
        test(20, 0, 1);
        test(20, 4, 5);
    }
}
```

**Output:**
```
quotient = 5
element = 20
--- end of test ---
ArithmeticException: divide by zero
--- end of test ---
quotient = 5
ArrayIndexOutOfBoundsException: bad index 5
--- end of test ---
```

### Conclusion
Multiple catch blocks let one try handle several different failures, each with
its own message, and only the first matching block runs.

---

---

## Q.7(c) Write a custom exception in Java called "less marks" and raise this exception when marks entered by valuator in the range

*June/July 2024, Q.7(c), 7 marks.*

### Definition
`LessMarksException` is a user defined checked exception. It is raised when the
valuator enters marks between 30 and 34, because that range needs revaluation.

### Points
1. The class extends `Exception`, so it is checked.
2. The constructor takes the message and passes it to `super`.
3. The condition uses `marks >= 30 && marks <= 34`, which is the closed range
   [30-34].
4. Marks below 30 are a plain fail, marks above 34 are a plain pass, so the
   exception is only for the borderline band.
5. The method declares `throws LessMarksException`.
6. The caller catches it and prints the reason.
7. Using a loop lets us test several values in one run.

### Syntax
```java
class LessMarksException extends Exception {
    LessMarksException(String msg) { super(msg); }
}
if (marks >= 30 && marks <= 34) throw new LessMarksException("...");
```

### Program (`programs/Q19/LessMarksDemo.java`)
```java
class LessMarksException extends Exception {
    LessMarksException(String msg) {
        super(msg);
    }
}
public class LessMarksDemo {
    static void evaluate(int marks) throws LessMarksException {
        if (marks >= 30 && marks <= 34)
            throw new LessMarksException("Marks " + marks + " are in the 30-34 range, needs revaluation");
        if (marks < 30)
            System.out.println("Marks " + marks + ": fail");
        else
            System.out.println("Marks " + marks + ": pass");
    }
    public static void main(String[] args) {
        int[] marks = {72, 32, 25};
        for (int m : marks) {
            try {
                evaluate(m);
            } catch (LessMarksException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }
}
```

**Output:**
```
Marks 72: pass
Exception: Marks 32 are in the 30-34 range, needs revaluation
Marks 25: fail
```

### Conclusion
The exception fires only for the 30 to 34 band and the other values take their
normal path.

---

---

## Q.8(b) Explain Null Pointer Exception and Arithmetic Exception with an example.

*June/July 2024, Q.8(b), 7 marks.*

The printed line in the paper is damaged in the scan and reads "is Null Pointer
Exception and its cause Arithmetic Exception". The topic is clearly these two
built in exceptions.

### Definition
- **NullPointerException**: thrown when you try to use an object reference that
  holds `null`.
- **ArithmeticException**: thrown when an illegal arithmetic operation is done,
  such as integer division by zero.

### Points on NullPointerException
1. It is a `RuntimeException`, so it is unchecked.
2. It occurs when a method is called on null, a field is read from null, or an
   array of a null reference is used.
3. Common causes: a variable never assigned, a method that returned null, a
   wrong field name in a lookup.
4. Fix: check for null before use, or initialize the reference.

### Points on ArithmeticException
1. Also unchecked.
2. Integer division by zero causes it. `10 / 0` fails.
3. Floating point division by zero does **not** throw. It gives `Infinity` or
   `NaN`.
4. The modulus operator `%` with zero also throws it.
5. Fix: check the divisor before dividing.

### Syntax
```java
try { int q = a / b; } catch (ArithmeticException e) { }
try { s.length(); } catch (NullPointerException e) { }
```

### Program (`programs/Q15/NullArithmeticDemo.java`)
```java
public class NullArithmeticDemo {
    static int lengthOf(String s) {
        return s.length();          // NullPointerException if s is null
    }
    public static void main(String[] args) {
        String name = null;
        try {
            System.out.println(lengthOf(name));
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
        int total = 100, count = 0;
        try {
            System.out.println(total / count);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
        System.out.println("program continues");
    }
}
```

**Output:**
```
NullPointerException: Cannot invoke "String.length()" because "<parameter1>" is null
ArithmeticException: / by zero
program continues
```

### Conclusion
NullPointerException means "you used nothing as if it were an object" and
ArithmeticException means "you divided an integer by zero". Both are unchecked
and both are easy to catch.

---

---

## Q.8(c) Develop a Java program to create custom exception for Negative odd numbers.

*June/July 2024, Q.8(c), 7 marks.*

### Definition
A number is a negative odd number when it is less than zero and its remainder
on division by 2 is not zero, for example -3, -7, -11. The program rejects such
numbers with a custom exception.

### Points
1. Condition: `n < 0 && n % 2 != 0`.
2. In Java, `-3 % 2` gives `-1`, which is not zero, so the test works for
   negative values also.
3. The custom class `NegativeOddException` extends `Exception`.
4. The message is built inside the constructor from the number.
5. Negative even numbers such as -8 and positive numbers are accepted.
6. The loop tests several values and each one is guarded by its own try-catch,
   so one rejection does not stop the rest.

### Syntax
```java
class NegativeOddException extends Exception {
    NegativeOddException(int n) { super(n + " is a negative odd number"); }
}
if (n < 0 && n % 2 != 0) throw new NegativeOddException(n);
```

### Program (`programs/Q20/NegativeOddDemo.java`)
```java
class NegativeOddException extends Exception {
    NegativeOddException(int n) {
        super(n + " is a negative odd number");
    }
}
public class NegativeOddDemo {
    static void check(int n) throws NegativeOddException {
        if (n < 0 && n % 2 != 0)
            throw new NegativeOddException(n);
        System.out.println(n + " is accepted");
    }
    public static void main(String[] args) {
        int[] nums = {4, -3, -8, 7};
        for (int n : nums) {
            try {
                check(n);
            } catch (NegativeOddException e) {
                System.out.println("Caught: " + e.getMessage());
            }
        }
    }
}
```

**Output:**
```
4 is accepted
Caught: -3 is a negative odd number
-8 is accepted
7 is accepted
```

### Conclusion
The custom exception cleanly separates "value not allowed" from "value fine",
and the loop keeps running after the rejection.

---

---

## Q.9(b) Write a Java program to create 4 threads and each thread when run, will sleep for 500 milliseconds and print its name before "Before Quitting".

*June/July 2024, Q.9(b), 8 marks.*

### Definition
The program creates four thread objects. Each one sleeps for 500 ms and then
prints its own name followed by the words "Before Quitting".

### Points
1. The thread name is passed through `super(name)` in the constructor.
2. `Thread.sleep(500)` pauses the thread for 500 milliseconds, which is half a
   second.
3. `sleep()` throws `InterruptedException`, so it is kept inside try-catch.
4. All four threads start almost together, so all four wake up almost together
   and the print order is not fixed.
5. An array of threads keeps the code short and lets us join them in a loop.
6. `join()` makes main wait, so "All four threads have quit" is always the last
   line.

### Syntax
```java
Thread.sleep(500);                 // pause 500 ms
getName();                         // thread name
```

### Program (`programs/Q33/FourThreadsSleep.java`)
```java
class Sleeper extends Thread {
    Sleeper(String name) { super(name); }
    public void run() {
        try {
            Thread.sleep(500);              // suspend for 500 ms
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrupted");
        }
        System.out.println(getName() + " Before Quitting");
    }
}
public class FourThreadsSleep {
    public static void main(String[] args) throws InterruptedException {
        Sleeper[] t = new Sleeper[4];
        for (int i = 0; i < 4; i++) {
            t[i] = new Sleeper("Thread-" + (i + 1));
            t[i].start();
        }
        for (Sleeper s : t) s.join();
        System.out.println("All four threads have quit");
    }
}
```

**Output:**
```
Thread-4 Before Quitting
Thread-2 Before Quitting
Thread-3 Before Quitting
Thread-1 Before Quitting
All four threads have quit
```

The order of the four lines is different in each run, because all four threads
sleep for the same time and wake up together.

### Conclusion
Four threads, 500 ms of sleep each, and each one prints its name just before it
quits.

---

---

## Q.9(a) Explain various methods of thread class in Java.

*June/July 2024, Q.9(a), 6 marks.*

### Definition
The `Thread` class in `java.lang` provides methods to create, control and
inspect a thread. Most of them are called on a `Thread` object, and a few are
static and act on the currently running thread.

### Points
| Method | What it does |
|---|---|
| `start()` | Starts the thread, JVM calls `run()` in a new stack |
| `run()` | Holds the work of the thread, must be overridden |
| `sleep(long ms)` | Pauses the current thread for the given time (static) |
| `join()` | Waits for the thread to die |
| `join(long ms)` | Waits at most the given time |
| `isAlive()` | Returns true if the thread has started and not yet finished |
| `getName()` / `setName()` | Read or change the thread name |
| `getPriority()` / `setPriority(int)` | Read or change priority, 1 to 10 |
| `currentThread()` | Static, returns the running thread object |
| `getId()` | Returns the unique id of the thread |
| `getState()` | Returns the state, for example NEW, RUNNABLE, TERMINATED |
| `yield()` | Hints the scheduler to give the CPU to another thread |
| `interrupt()` | Interrupts a sleeping or waiting thread |
| `isDaemon()` / `setDaemon()` | Read or set the daemon flag |
| `isInterrupted()` | Tests the interrupt flag |
| `setDaemon`, `suspend`, `resume`, `stop` | Older methods, `suspend`, `resume` and `stop` are deprecated |

### Syntax
```java
Thread t = new Thread(task, "Worker");
t.start();  t.join();  t.isAlive();  t.getState();
Thread.sleep(100);   Thread.currentThread().getName();
```

### Program (`programs/Q37/ThreadMethodsDemo.java`)
```java
class Demo extends Thread {
    Demo(String name) { super(name); }
    public void run() {
        System.out.println(getName() + " is running, alive = " + isAlive());
    }
}
public class ThreadMethodsDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread main = Thread.currentThread();
        System.out.println("currentThread() : " + main.getName());
        Demo t = new Demo("Worker");
        System.out.println("getName()       : " + t.getName());
        t.setName("Worker-1");
        System.out.println("setName()       : " + t.getName());
        System.out.println("getId()         : " + t.getId());
        System.out.println("getPriority()   : " + t.getPriority());
        t.setPriority(Thread.MAX_PRIORITY);
        System.out.println("setPriority(10) : " + t.getPriority());
        System.out.println("isAlive() before: " + t.isAlive());
        System.out.println("getState() new  : " + t.getState());
        t.start();
        System.out.println("getState() start: " + t.getState());
        t.join();
        System.out.println("getState() after: " + t.getState());
        System.out.println("isAlive() after : " + t.isAlive());
        System.out.println("isDaemon()      : " + t.isDaemon());
        Thread.sleep(100);
        System.out.println("sleep() done, main ends");
    }
}
```

**Output:**
```
currentThread() : main
getName()       : Worker
setName()       : Worker-1
getId()         : 13
getPriority()   : 5
setPriority(10) : 10
isAlive() before: false
getState() new  : NEW
getState() start: RUNNABLE
Worker-1 is running, alive = true
getState() after: TERMINATED
isAlive() after : false
isDaemon()      : false
sleep() done, main ends
```

The id 13 is the JVM's number for that thread and will differ on another run.

### Conclusion
The Thread class has a method for every need: start it, name it, pause it, check
it, wait for it and see its state.

---

---

## Q.10(b) Write a Java program to create 4 Thread and each Thread generates random number and prints it and sleeps for 800 msec and quits.

*June/July 2024, Q.10(b), 8 marks.*

### Definition
Four threads are created. Each thread generates a random number, prints it,
sleeps for 800 milliseconds and then ends.

### Points
1. `java.util.Random` is used to generate the number.
2. `nextInt(100) + 1` gives a number from 1 to 100.
3. Every thread creates its own `Random` object, so the numbers differ.
4. `sleep(800)` pauses the thread after printing, then the thread quits
   naturally when `run()` returns.
5. A quitting line is printed after the sleep, so the delay is visible in the
   output.
6. The random values and the order of the lines change on every run.

### Syntax
```java
Random r = new Random();
int n = r.nextInt(100) + 1;
Thread.sleep(800);
```

### Program (`programs/Q34/FourThreadsRandom.java`)
```java
import java.util.Random;

class RandomThread extends Thread {
    RandomThread(String name) { super(name); }
    public void run() {
        Random r = new Random();
        int n = r.nextInt(100) + 1;         // 1 to 100
        System.out.println(getName() + " generated " + n);
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrupted");
        }
        System.out.println(getName() + " quitting");
    }
}
public class FourThreadsRandom {
    public static void main(String[] args) throws InterruptedException {
        RandomThread[] t = new RandomThread[4];
        for (int i = 0; i < 4; i++) {
            t[i] = new RandomThread("T" + (i + 1));
            t[i].start();
        }
        for (RandomThread x : t) x.join();
        System.out.println("main ends");
    }
}
```

**Output:**
```
T1 generated 41
T3 generated 13
T2 generated 25
T4 generated 24
T1 quitting
T2 quitting
T4 quitting
T3 quitting
main ends
```

The generated numbers will be different when you run it, since they are random.

### Conclusion
Each thread prints one random number, waits 800 ms and quits, and the four
numbers appear together before any quitting line.

---

---

## Q.10(a) Explain isAlive() and join() methods of Thread with example code snippet.

*June/July 2024, Q.10(a), 6 marks. Also BCS306A set 11, Q.9(b), 6 marks ("With syntax, explain the use of isAlive() and join() methods").*

### Definition
- `isAlive()` tells whether a thread has started and is still running.
- `join()` makes the calling thread wait until the other thread finishes.

### Points
1. `final boolean isAlive()` returns `true` if the thread has been started and
   has not yet terminated. Before `start()` it returns `false`.
2. It is useful to check whether a child thread is still working.
3. `final void join() throws InterruptedException` waits until that thread dies.
4. `join(long ms)` waits at most the given number of milliseconds.
5. `join()` is the standard way to stop main from finishing before its children.
   If main ends early, the child may be cut off.
6. `join()` throws `InterruptedException`, so it needs try-catch or a `throws`
   clause.
7. The name comes from the idea that the calling thread waits until the other
   thread "joins" it.
8. Typical use: start all threads, call `join()` on each, then print the final
   summary.

### Syntax
```java
final boolean isAlive();
final void join() throws InterruptedException;
final void join(long milliseconds) throws InterruptedException;
```

### Program (`programs/Q38/IsAliveJoinDemo.java`)
```java
class Child extends Thread {
    Child(String name) { super(name); }
    public void run() {
        for (int i = 3; i >= 1; i--) {
            System.out.println(getName() + " : " + i);
            try { Thread.sleep(200); } catch (InterruptedException e) { }
        }
        System.out.println(getName() + " exiting");
    }
}
public class IsAliveJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Child c1 = new Child("One");
        Child c2 = new Child("Two");
        c1.start();
        c2.start();
        System.out.println("One alive? " + c1.isAlive());
        System.out.println("Two alive? " + c2.isAlive());
        System.out.println("Waiting for threads to finish");
        c1.join();
        c2.join();
        System.out.println("One alive? " + c1.isAlive());
        System.out.println("Two alive? " + c2.isAlive());
        System.out.println("main thread exiting");
    }
}
```

**Output:**
```
One alive? true
Two alive? true
Waiting for threads to finish
Two : 3
One : 3
One : 2
Two : 2
Two : 1
One : 1
Two exiting
One exiting
One alive? false
Two alive? false
main thread exiting
```

`isAlive()` is `true` right after `start()`. After the two `join()` calls it is
`false`, because both threads have finished. The countdown order may differ
between runs.

### Conclusion
`isAlive()` answers "is it still running" and `join()` answers "wait until it is
done", and together they keep main in step with its children.

---

---
