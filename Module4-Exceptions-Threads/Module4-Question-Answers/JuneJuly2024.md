# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2024

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(b) Give the general form of an exception handling block and write a Java program to illustrate multiple catch classes.

*June/July 2024, Q.7(b), 7 marks.*

### Definition
Think of many catch blocks as counters in a bank. You walk to the first counter that fits your case.
In Java the first matching `catch` runs and the rest are skipped.

### Points
1. One try block can have any number of catch blocks.
2. Java checks the catch clauses from top to bottom.
3. The first matching clause runs and the rest are skipped.
4. Only one catch block runs for one error.
5. A specific exception must come before its parent class.
6. If `catch (Exception e)` comes first, the code will not compile.
7. A final `catch (Exception e)` works as a safety net.
8. If nothing matches, the error goes to the caller.

```java
try {
    int a = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("math error");
} catch (Exception e) {
    System.out.println("other error");
}
```

### Syntax
```java
try { statements; } catch (Type1 e) { handler1; } catch (Type2 e) { handler2; }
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
Many catch blocks let one try handle several failures. Only the first match runs.

---

---

## Q.7(c) Write a custom exception in Java called "less marks" and raise this exception when marks entered by valuator in the range

*June/July 2024, Q.7(c), 7 marks.*

### Definition
Think of a teacher who sends papers in a certain band for a second look. Marks from 30 to 34 get that second look.
In Java we raise a custom exception for that band.

### Points
1. The class extends `Exception`, so it is checked.
2. The constructor takes the message and calls `super`.
3. The condition is `marks >= 30 && marks <= 34`.
4. That condition is the closed range [30-34].
5. Marks below 30 are a plain fail.
6. Marks above 34 are a plain pass.
7. The method declares `throws LessMarksException` in its header.
8. The caller catches it and prints the reason.
9. A loop lets us test several values in one run.

```java
class LessMarksException extends Exception {
    LessMarksException(String msg) { super(msg); }
}
if (marks >= 30 && marks <= 34) throw new LessMarksException("needs revaluation");
```

### Syntax
```java
void check(int marks) throws LessMarksException { if (marks >= 30 && marks <= 34) throw new LessMarksException("msg"); }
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
The exception fires only for the 30 to 34 band. Other values take their normal
path.

---

---

## Q.8(b) Explain Null Pointer Exception and Arithmetic Exception with an example.

*June/July 2024, Q.8(b), 7 marks.*

### Definition
Think of a `NullPointerException` as calling a seat that is empty. Think of an `ArithmeticException` as sharing sweets among zero friends.
Both are unchecked (not forced by the compiler).

### Points
1. `NullPointerException` is unchecked, a child of `RuntimeException`.
2. It happens when a method is called on `null`.
3. It also happens when a field is read from `null`.
4. Fix: check for null before use, or set a value.
5. `ArithmeticException` is also unchecked.
6. Whole number division by zero causes it, as in `10 / 0`.
7. Decimal division by zero gives `Infinity`, not an error.
8. The `%` operator with zero also throws it.
9. Fix: check the divisor before dividing.

```java
String s = null;
try { System.out.println(s.length()); } catch (NullPointerException e) { System.out.println("null object"); }
try { System.out.println(10 / 0); } catch (ArithmeticException e) { System.out.println("divide by zero"); }
```

### Syntax
```java
try { object.methodName(); } catch (NullPointerException e) { handler; }
try { int result = number / divisor; } catch (ArithmeticException e) { handler; }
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
NullPointerException means we used nothing as an object. ArithmeticException means
we divided a whole number by zero. Both are unchecked and easy to catch.

---

---

## Q.8(c) Develop a Java program to create custom exception for Negative odd numbers.

*June/July 2024, Q.8(c), 7 marks.*

### Definition
Think of a gate guard with one odd rule. He stops only visitors who are both negative and odd.
In Java the check is `n < 0 && n % 2 != 0`. The guard raises a custom exception.

### Points
1. The condition is `n < 0 && n % 2 != 0`.
2. In Java, `-3 % 2` gives `-1`, which is not zero.
3. So the same test works for negative values.
4. `NegativeOddException` extends `Exception`, so it is checked.
5. The message is built inside the constructor from the number.
6. Negative even numbers like -8 are accepted.
7. Positive numbers are also accepted.
8. Each value has its own try-catch, so the loop continues.

```java
class NegativeOddException extends Exception {
    NegativeOddException(int n) { super(n + " is negative odd"); }
}
if (n < 0 && n % 2 != 0) throw new NegativeOddException(n);
```

### Syntax
```java
class NegativeOddException extends Exception { NegativeOddException(int n) { super("message"); } }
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
The custom exception separates a bad value from a good one. The loop keeps running
after each rejection.

---

---

## Q.9(b) Write a Java program to create 4 threads and each thread when run, will sleep for 500 milliseconds and print its name before "Before Quitting".

*June/July 2024, Q.9(b), 8 marks.*

### Definition
Think of four people who set the same alarm. They all wake at about the same time, so the order is a surprise.
In Java `sleep(500)` (a short pause) does the same.

### Points
1. The thread name is passed through `super(name)`.
2. `Thread.sleep(500)` pauses the thread for half a second.
3. `sleep()` throws `InterruptedException`, so it sits in try-catch.
4. All four threads start almost together.
5. So all four wake almost together and the order varies.
6. An array of threads keeps the code short.
7. `join()` in a loop makes `main` wait for all four.

```java
class T extends Thread {
    public void run() { try { Thread.sleep(500); } catch (InterruptedException e) { }
        System.out.println(getName() + " Before Quitting"); }
}
new T().start();
```

### Syntax
```java
try { Thread.sleep(500); } catch (InterruptedException e) { }
threadObject.start();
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


### Conclusion
Four threads sleep for 500 ms each. Each one prints its name just before it quits.

---

---

## Q.9(a) Explain various methods of thread class in Java.

*June/July 2024, Q.9(a), 6 marks.*

### Definition
Think of the `Thread` class as a remote control. Each button does one small job on the thread.
`start()`, `sleep()` and `join()` are three of those buttons.

### Points
1. `start()` starts the thread and the JVM calls `run()`.
2. `run()` holds the work of the thread.
3. `sleep(long ms)` pauses the current thread for that time.
4. `join()` waits until the thread dies.
5. `isAlive()` is true while the thread runs.
6. `getName()` and `setName()` read or change the name.
7. `getPriority()` and `setPriority(int)` handle priority, 1 to 10.
8. `currentThread()` returns the running thread object.
9. `getState()` returns NEW, RUNNABLE, TERMINATED and so on.
10. `yield()` gives the CPU away, `interrupt()` wakes a sleeping thread.

```java
Thread t = new Thread(() -> System.out.println("work"));
t.start();
System.out.println(t.getName() + " " + t.isAlive());
t.join();
System.out.println(t.isAlive());
```

### Syntax
```java
threadObject.start(); threadObject.join();
boolean alive = threadObject.isAlive();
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


### Conclusion
The Thread class has a button for every need. Start it, name it, pause it, check
it, wait for it and read its state.

---

---

## Q.10(b) Write a Java program to create 4 Thread and each Thread generates random number and prints it and sleeps for 800 msec and quits.

*June/July 2024, Q.10(b), 8 marks.*

### Definition
Think of four people each rolling a dice. Each roll is different, so the numbers change every round.
In Java `Random` (a number maker) gives each thread its own value.

### Points
1. `java.util.Random` is used to make the number.
2. `nextInt(100) + 1` gives a value from 1 to 100.
3. Each thread makes its own `Random` object, so values differ.
4. `sleep(800)` pauses the thread after printing.
5. The thread quits by itself when `run()` returns.
6. A quitting line after the sleep shows the delay.
7. The numbers and the order change on every run.

```java
Random r = new Random();
int n = r.nextInt(100) + 1;        // 1 to 100
System.out.println("number " + n);
Thread.sleep(800);                 // pause 800 ms
```

### Syntax
```java
int n = new Random().nextInt(100) + 1;
try { Thread.sleep(800); } catch (InterruptedException e) { }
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


### Conclusion
Each thread prints one random number, waits 800 ms and quits. The four numbers
appear before any quitting line.

---

---

## Q.10(a) Explain isAlive() and join() methods of Thread with example code snippet.

*June/July 2024, Q.10(a), 6 marks. Also BCS306A set 11, Q.9(b), 6 marks.*

### Definition
Think of `isAlive()` as asking "is he still inside the office?". Think of `join()` as waiting at the gate until he comes out.
One checks, the other waits.

### Points
1. `isAlive()` returns `true` after `start()` and before the end.
2. Before `start()` it returns `false`.
3. It is useful to check whether a child is still working.
4. `join()` waits until that thread dies.
5. `join(long ms)` waits at most the given time.
6. `join()` stops `main` from finishing before its children.
7. `join()` throws `InterruptedException`, so it needs try-catch.
8. Typical use: start all threads, then join each one.
9. After the joins, print the final summary.

```java
Thread t = new Thread(() -> System.out.println("child"));
t.start();
System.out.println(t.isAlive());     // true
t.join();
System.out.println(t.isAlive());     // false
```

### Syntax
```java
boolean alive = threadObject.isAlive();
threadObject.join();   // waits until it finishes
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


### Conclusion
`isAlive()` answers "is it still running". `join()` answers "wait until it is
done". Together they keep main in step.

---

---
