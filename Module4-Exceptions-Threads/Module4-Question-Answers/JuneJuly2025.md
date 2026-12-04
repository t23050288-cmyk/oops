# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2025

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(b) Define an exception, with syntax explain all five keywords used in exception handling.

*Dec2025/Jan2026, Q.7(c), 6 marks. Also June/July 2025, Q.7(b), 10 marks.*

### Definition
An exception is a sudden error during the run.
It stops the normal flow of the program.
Like a power cut at home: the backup generator takes over.

### Remember
**T-C-TH-TS-F** = Try, Catch, Throw, Throws, Finally.

### Points
1. **try** = the risky part. Keep doubtful lines inside.
2. **Rule** = a try needs a catch or a finally.
3. **catch** = the repair shop. It receives the error object.
4. **Type** = the catch type decides which errors it takes.
5. **throw** = we push an error out on purpose.
6. **throw form** = `throw new Type("message");` sends one object.
7. **throws** = a warning line in the method header.
8. **throws job** = it tells the caller "this method may fail".
9. **finally** = the last stop. It always runs.
10. **finally and return** = it runs even after an early return.

### Syntax
```java
try { risky(); } catch (Exception e) { fix(); } finally { cleanup(); }
```

### Example
```java
try {
    int n = Integer.parseInt("12a");    // fails here
} catch (NumberFormatException e) {
    System.out.println("Not a number"); // repaired here
}
```

### Exam tip
Write the five keywords in order first, then one line each. 8 minutes.

---

---

## Q.8(b) Explain the following terms with respect to packages (i) Built-in Exceptions (ii) Access protection for packages

*June/July 2025, Q.8(b), 10 marks.*

### Definition
Built in exceptions sit in packages (folders that group classes).
Most of them live in `java.lang`.
Like books already on the library shelf, sorted by subject.

Part (i) is answered here, part (ii) belongs to the packages set.

### Remember
**L-T-R-C-O** = lang, Throwable, RuntimeException, Checked, Other packages.

### Points
1. **java.lang** = auto imported, so no import line is needed.
2. **Root** = the most general class is `Throwable`.
3. **Children** = `Exception` and `Error` sit under `Throwable`.
4. **Daily errors** = most are children of `RuntimeException`.
5. **Unchecked set** = `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `NullPointerException`.
6. **More unchecked** = `NumberFormatException`, `ClassCastException`, `IllegalArgumentException`.
7. **Checked set** = `ClassNotFoundException`, `IllegalAccessException`, `InterruptedException`.
8. **Other packages** = `IOException`, `SQLException` come from other packages.
9. **Carry** = each built in exception has a message and a class name.

### Syntax
```java
try { risky(); } catch (RuntimeException e) { handle(e); } catch (Exception e) { handle(e); }
```

### Example
```java
try {
    Object o = "text";
    Integer i = (Integer) o;
} catch (ClassCastException e) {
    System.out.println("wrong cast");
}
```

### Exam tip
Draw the Throwable tree first, then the three lists. 8 minutes.

---

# Part D: Creating Your Own Exception Subclasses

---

## Q.8(a) How do you create your own exception class? Explain with a program.

*June/July 2025, Q.8(a), 10 marks. Also Dec2025/Jan2026, Q.8(b), 7 marks.*

### Definition
A custom exception is our own error class, made to fit our rule.
We write a new class that extends `Exception`.
Like a shirt made to your size, when the shop has none.

### Remember
**P-D-C-T-C** = Parent, Declare, Constructor, Throw, Catch.

### Points
1. **Parent** = `Exception` for checked, `RuntimeException` for unchecked.
2. **Declare** = `class MyException extends Exception { }`.
3. **No arg** = add a constructor with no arguments.
4. **Message** = add one that takes a string and calls `super(msg)`.
5. **Extra fields** = add them when the handler needs more detail.
6. **toString** = override it for a custom printed form.
7. **Throw** = `throw new MyException(...)` where the rule breaks.
8. **Declare it** = write `throws MyException` in the method header.
9. **Catch** = the caller uses `catch (MyException e)`.
10. **Same behaviour** = after that it acts like a built in exception.

### Syntax
```java
class MyException extends Exception { MyException(String msg) { super(msg); } }
```

### Example
```java
class LowMarks extends Exception {
    LowMarks(String m) { super(m); }
}
try { throw new LowMarks("marks too low"); }
catch (LowMarks e) { System.out.println(e.getMessage()); }
```

### Exam tip
Write the extends line first, then the constructor. 8 minutes.

---

---

## Q.9(a) What is multithreading? List and explain the methods to implement multithreading.

*June/July 2025, Q.9(a), 10 marks.*

### Definition
Multithreading runs many threads inside one program at once.
Each thread does its own job and they share the program memory.
Like one shop with many counters open together.

### Remember
**P-T-L-E** = Process based, Thread based, Light, Extend.

### Points
1. **Form** = multitasking (many jobs at once) inside one program.
2. **Process based** = several programs run at once.
3. **Thread based** = several threads of one program run.
4. **Light** = threads are light, so switching is cheap.
5. **One CPU** = threads share time and look parallel.
6. **Many cores** = threads really run side by side.
7. **Uses** = smooth screens, servers, games, background work.
8. **Support** = Java gives `java.lang.Thread` and `Runnable`.
9. **Extend** = write `run()`, then call `start()`.
10. **Runnable** = pass the task to `new Thread(task)`.

### Syntax
```java
class T extends Thread { public void run() { } }   // or: new Thread(task).start();
```

### Example
```java
Thread a = new Thread(() -> System.out.println("A"));
Thread b = new Thread(() -> System.out.println("B"));
a.start();
b.start();
```

### Exam tip
Write the definition and two ways first, then the benefits. 8 minutes.

---

---

## Q.10(a) List and explain benefits of multi-threading.

*June/July 2025, Q.10(a), 10 marks.*

### Definition
Multithreading gives a program many hands at once.
The work finishes sooner and the program stays active.
Like extra hands in the same shop.

### Remember
**C-R-P-S-M** = CPU, Responsive, Parallel, Share, Memory.

### Points
1. **CPU use** = the CPU works while one thread waits.
2. **Responsive** = a background thread keeps the window active.
3. **Parallel** = on many cores (separate processors) the job ends sooner.
4. **Cheap switch** = threads share one memory space.
5. **Easy sharing** = threads share the heap, so data passing is simple.
6. **Low memory** = a thread needs only a stack.
7. **Design** = the program splits into independent tasks.
8. **Servers** = each client gets its own thread.
9. **Fast start** = a thread starts faster than a full process.
10. **Built in** = `Thread`, `Runnable` and executors come with Java.

### Syntax
```java
for (int i = 0; i < n; i++) new Thread(task).start();
```

### Example
```java
Thread t1 = new Thread(() -> System.out.println("download"));
Thread t2 = new Thread(() -> System.out.println("draw screen"));
t1.start();
t2.start();
```

### Exam tip
Write the word and its meaning first, then the benefits. 8 minutes.

---

---
