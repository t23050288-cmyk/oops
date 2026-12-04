# Module 4 — Exception Handling and Multithreading
## Paper: ModelSet1

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(c) Define an exception. What are the key terms used in exception handling? Explain.

*Model Set 1, Q.7(c), 6 marks.*

### Definition
An exception is the error object Java makes at run time.
Its key terms are the tools that carry and handle it.
Like a first aid box: each item has one clear job.

### Remember
**E-T-C-T-F-P** = Exception, Throwable, Catch, Throw, Finally, Propagation.

### Points
1. **Exception** = the object that describes the error.
2. **Throwable** = the parent of everything we can throw.
3. **try** = the guarded block with the risky code.
4. **catch** = the handler block. It names the error type.
5. **throw** = the line that raises an error object.
6. **throws** = the header clause that lists possible errors.
7. **finally** = the block that always runs at the end.
8. **Checked** = the compiler forces us to handle it.
9. **Unchecked** = a `RuntimeException`, not forced by the compiler.
10. **Propagation** = passing an unhandled error up to the caller.

### Syntax
```java
try { riskyCode(); } catch (ExceptionType e) { handle(e); } finally { cleanup(); }
```

### Example
```java
try {
    int[] a = new int[3];
    System.out.println(a[5]);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Bad index");
}
```

### Exam tip
Write the ten terms as a list with one line each. 6 minutes.

---

---

## Q.7(b) Write a program that contains one method that will throw an IllegalAccessException and use proper exception handles so that the exception should be printed.

*Model Set 1, Q.7(b), 7 marks.*

### Definition
`IllegalAccessException` means the code touched something it may not touch.
It is checked, so the compiler watches it.
Like a locked room: the handle turns but the door stays shut.

### Remember
**C-D-C-P** = Checked, Declare, Catch, Print.

### Points
1. **Checked** = it is a checked exception.
2. **Declare** = the header must write `throws IllegalAccessException`.
3. **Caller** = the caller must use try-catch, or it will not compile.
4. **Print object** = `e` shows the class name and message.
5. **getMessage** = it shows only the message text.
6. **Duty** = the thrower must declare a checked exception.
7. **No silent fail** = the compiler stops a missing handler.

### Syntax
```java
void m() throws IllegalAccessException { throw new IllegalAccessException("msg"); }
```

### Example
```java
static void secret() throws IllegalAccessException {
    throw new IllegalAccessException("access denied");
}
try { secret(); } catch (IllegalAccessException e) { System.out.println(e); }
```

### Exam tip
Write the header with throws first, then the try-catch. 6 minutes.

---

---

## Q.8(c) Demonstrate the working of a nested try block with an example.

*Dec2025/Jan2026, Q.8(c), 6 marks. Also Model Set 1, Q.8(c), 6 marks.*

### Definition
A nested try is a try block inside another try.
The inner block tries first, the outer block is the safety net.
Like a small box inside a big box: the small one opens first.

### Remember
**I-O-C** = Inner first, Outer next, Caller last.

### Points
1. **Inner first** = the inner try handles its own errors.
2. **Outer next** = if the inner cannot, the outer catch tries.
3. **Caller last** = if both fail, the error goes to the caller.
4. **Use** = two levels of safety in one method.
5. **Independent** = each try block stands on its own.
6. **Skip** = an inner error skips the rest of the outer block.
7. **Placement** = specific handler inside, broad handler outside.

### Syntax
```java
try { try { innerCode(); } catch (Type e) { } } catch (Type e) { }
```

### Example
```java
try {
    try { int x = 10 / 0; } catch (NullPointerException e) { }
} catch (ArithmeticException e) {
    System.out.println("outer caught it");
}
```

### Exam tip
Draw two boxes first, then the five line example. 6 minutes.

---

---

## Q.9(a) Define a thread. Also discuss the different ways of creating a thread.

*Dec2023/Jan2024, Q.9(a), 6 marks. Also Model Set 1, Q.9(a), 7 marks.*

### Definition
A thread is one small worker inside a program.
Each thread runs one flow of control on its own.
Like one cook in a kitchen: two cooks share the same kitchen.

### Remember
**P-T-S-R** = Process, Thread, Stack, Runnable.

### Points
1. **Process** = a program in the running state.
2. **Thread** = a smaller unit inside a process.
3. **Main** = every Java program starts with one main thread.
4. **Heap** = threads of one program share the common memory.
5. **Stack** = each thread keeps its own small work area.
6. **Sharing** = shared memory makes talk cheap but needs care.
7. **Way 1** = extend `Thread` and override `run()`.
8. **Way 2** = implement `Runnable` (a task we hand to a thread).
9. **Work** = the code goes inside `run()`.
10. **Start** = `start()` makes a new stack and calls `run()`.

### Syntax
```java
class MyThread extends Thread { public void run() { task(); } }   new MyThread().start();
```

### Example
```java
class MyThread extends Thread {
    public void run() { System.out.println("child running"); }
}
new MyThread().start();
System.out.println("main running");
```

### Exam tip
Write the definition and the two ways first. 6 minutes.

---

---

## Q.10(a) Define Multithreading, write a program to create multiple threads in java.

*Dec2025/Jan2026, Q.10(a), 7 marks. Also Model Set 1, Q.10(a), 7 marks.*

### Definition
Multithreading means many threads run in one program at once.
Each thread starts with `start()` and runs its own `run()`.
Like three friends running errands at the same time.

### Remember
**M-S-S-J** = Main, Start, Sleep, Join.

### Points
1. **Start point** = every program begins with the `main` thread.
2. **Children** = `main` can create any number of child threads.
3. **Own run** = each child runs its `run()` in its own stack.
4. **Order** = the scheduler decides, so the output order changes.
5. **start()** = only `start()` gives real side by side running.
6. **run() direct** = calling `run()` just runs it inside `main`.
7. **sleep** = `sleep(ms)` pauses a thread and lets others run.
8. **join** = `join()` makes `main` wait for the children.

### Syntax
```java
for (int i = 0; i < 3; i++) new MyThread("T" + i).start();
```

### Example
```java
class MyThread extends Thread {
    MyThread(String n) { super(n); }
    public void run() { System.out.println(getName() + " running"); }
}
new MyThread("T1").start();
new MyThread("T2").start();
```

### Exam tip
Write the definition first, then the class and two start lines. 6 minutes.

---

---
