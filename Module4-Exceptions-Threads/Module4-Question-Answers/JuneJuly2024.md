# Module 4 — Exception Handling and Multithreading
## Paper: JuneJuly2024

Questions from this paper that belong to Module 4, with full answers.

---

## Q.7(b) Give the general form of an exception handling block and write a Java program to illustrate multiple catch classes.

*June/July 2024, Q.7(b), 7 marks.*

### Definition
Many catch blocks give one try several repair options.
Java takes the first match and skips the rest.
Like bank counters: you walk to the first counter that serves your case.

### Remember
**M-T-F-S-P** = Many, Top, First, Skip, Parent last.

### Points
1. **Many** = one try can have any number of catch blocks.
2. **Top down** = Java checks the catch clauses in order.
3. **First match** = that clause runs and the rest are skipped.
4. **One only** = one error runs only one catch block.
5. **Specific first** = a child class must come before its parent.
6. **Compile error** = `catch (Exception e)` first will not compile.
7. **Safety net** = a last `catch (Exception e)` takes the rest.
8. **No match** = the error goes up to the caller.

### Syntax
```java
try { statements; } catch (Type1 e) { handler1; } catch (Type2 e) { handler2; }
```

### Example
```java
try {
    int a = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("math error");
} catch (Exception e) { System.out.println("other error"); }
```

### Exam tip
Write the general form first, then the order rule. 7 minutes.

---

---

## Q.7(c) Write a custom exception in Java called "less marks" and raise this exception when marks entered by valuator in the range

*June/July 2024, Q.7(c), 7 marks.*

### Definition
Marks from 30 to 34 get a second look.
The program raises an error inside that band, a closed range.
Like a teacher who sends one mark band for rechecking.

### Remember
**E-C-R-C** = Extend, Condition, Range, Catch.

### Points
1. **Class** = it extends `Exception`, so it is checked.
2. **Constructor** = it takes the message and calls `super`.
3. **Condition** = `marks >= 30 && marks <= 34`.
4. **Closed range** = both 30 and 34 are inside the band.
5. **Below** = marks under 30 are a plain fail.
6. **Above** = marks over 34 are a plain pass.
7. **Header** = the method declares `throws LessMarksException`.
8. **Caller** = the caller catches it and prints the reason.
9. **Loop** = a loop tests several values in one run.

### Syntax
```java
if (marks >= 30 && marks <= 34) throw new LessMarksException("less marks " + marks);
```

### Example
```java
void check(int marks) throws LessMarksException {
    if (marks >= 30 && marks <= 34)
        throw new LessMarksException("less marks: " + marks);
    System.out.println("accepted " + marks);
}
```

### Exam tip
Write the class and the condition first, then the loop. 7 minutes.

---

---

## Q.8(b) Explain Null Pointer Exception and Arithmetic Exception with an example.

*June/July 2024, Q.8(b), 7 marks.*

### Definition
`NullPointerException` comes from using an empty reference.
`ArithmeticException` comes from a bad sum, like dividing by zero.
Like calling an empty seat, or sharing sweets among zero friends.

### Remember
**N-A-U-F** = Null, Arithmetic, Unchecked, Fix.

### Points
1. **NullPointerException** = unchecked, a child of `RuntimeException`.
2. **Call on null** = a method called through `null` fails.
3. **Field on null** = reading a field through `null` fails.
4. **Null fix** = check for null first, or set a value.
5. **ArithmeticException** = also unchecked.
6. **Cause** = whole number division by zero, as in `10 / 0`.
7. **Decimal** = decimal division by zero gives `Infinity`, not an error.
8. **Modulus** = the `%` operator with zero also throws it.
9. **Fix** = check the divisor before dividing.

### Syntax
```java
try { int r = a / b; } catch (ArithmeticException e) { System.out.println(e); }
```

### Example
```java
String s = null;
try {
    System.out.println(s.length());
} catch (NullPointerException e) {
    System.out.println("null object");
}
```

### Exam tip
Write both names and their causes first, then the fixes. 7 minutes.

---

---

## Q.8(c) Develop a Java program to create custom exception for Negative odd numbers.

*June/July 2024, Q.8(c), 7 marks.*

### Definition
The program stops only numbers that are negative and odd together.
Every other number is accepted.
Like a gate guard with one odd rule: only that pair is stopped.

### Remember
**C-M-E-T** = Condition, Modulus, Extend, Try.

### Points
1. **Condition** = `n < 0 && n % 2 != 0`.
2. **Modulus (remainder)** = `-3 % 2` gives `-1` in Java, not zero.
3. **So** = the same test works for negative values.
4. **Class** = `NegativeOddException extends Exception`, so it is checked.
5. **Message** = the constructor builds it from the number.
6. **Accepted** = negative even numbers like -8 pass.
7. **Accepted** = positive numbers also pass.
8. **Loop** = each value has its own try-catch, so the loop runs on.

### Syntax
```java
if (n < 0 && n % 2 != 0) throw new NegativeOddException(n + " is negative odd");
```

### Example
```java
void test(int n) throws NegativeOddException {
    if (n < 0 && n % 2 != 0)
        throw new NegativeOddException("bad: " + n);
    System.out.println("ok " + n);
}
```

### Exam tip
Write the condition line first, then the exception class. 7 minutes.

---

---

## Q.9(b) Write a Java program to create 4 threads and each thread when run, will sleep for 500 milliseconds and print its name before "Before Quitting".

*June/July 2024, Q.9(b), 8 marks.*

### Definition
Four threads sleep for 500 milliseconds and then print.
All of them start almost together, so the order varies.
Like four people who set the same alarm.

### Remember
**N-S-J** = Name, Sleep, Join.

### Points
1. **Name** = the name comes through `super(name)`.
2. **Sleep** = `Thread.sleep(500)` pauses for half a second.
3. **Catch** = `sleep()` throws `InterruptedException`, so use try-catch.
4. **Together** = all four threads start almost together.
5. **Order** = so they wake together and the order varies.
6. **Array** = an array of threads keeps the code short.
7. **Join** = `join()` in a loop makes `main` wait for all four.
8. **Message** = each thread prints its name before "Before Quitting".

### Syntax
```java
Thread.sleep(500);   // inside try-catch, inside run()
```

### Example
```java
class T extends Thread {
    T(String n) { super(n); }
    public void run() {
        try { sleep(500); } catch (InterruptedException e) { }
        System.out.println(getName() + " Before Quitting"); }
}
```

### Exam tip
Write the class first, then the start loop and join loop. 8 minutes.

---

---

## Q.9(a) Explain various methods of thread class in Java.

*June/July 2024, Q.9(a), 6 marks.*

### Definition
The `Thread` class gives many small control methods.
Each method does one job on one thread.
Like a remote control: each button has one job.

### Remember
**S-R-S-J-I** = Start, Run, Sleep, Join, isAlive.

### Points
1. **start()** = it starts the thread and the JVM calls `run()`.
2. **run()** = it holds the work of the thread.
3. **sleep(ms)** = it pauses the current thread for that time.
4. **join()** = it waits until that thread dies.
5. **isAlive()** = it is true while the thread runs.
6. **Name** = `getName()` and `setName()` read or change it.
7. **Priority** = `getPriority()` and `setPriority(int)`, 1 to 10.
8. **currentThread()** = it returns the running thread object.
9. **getState()** = it returns NEW, RUNNABLE, TERMINATED and so on.
10. **yield, interrupt** = `yield()` gives the CPU, `interrupt()` wakes a sleeper.

### Syntax
```java
t.start(); t.sleep(500); t.join(); t.isAlive();
```

### Example
```java
Thread t = new Thread(() -> System.out.println("work"));
System.out.println(t.isAlive());   // false
t.start();
t.join();
System.out.println(t.isAlive());   // false
```

### Exam tip
Write the method names in a list first, then one line each. 6 minutes.

---

---

## Q.10(b) Write a Java program to create 4 Thread and each Thread generates random number and prints it and sleeps for 800 msec and quits.

*June/July 2024, Q.10(b), 8 marks.*

### Definition
Four threads each make a random number and then sleep 800 ms.
The numbers and the order change on every run.
Like four people each rolling a dice.

### Remember
**R-P-S-Q** = Random, Print, Sleep, Quit.

### Points
1. **Random** = `java.util.Random` makes the number.
2. **Range** = `nextInt(100) + 1` gives 1 to 100.
3. **Own object** = each thread makes its own `Random`.
4. **Sleep** = `sleep(800)` pauses after printing.
5. **Quit** = the thread ends when `run()` returns.
6. **Proof** = a line after the sleep shows the delay.
7. **Changes** = numbers and order change on every run.
8. **Catch** = `sleep()` needs try-catch for `InterruptedException`.

### Syntax
```java
int n = new Random().nextInt(100) + 1;
```

### Example
```java
class T extends Thread {
    public void run() {
        System.out.println(getName() + " " + new Random().nextInt(100));
        try { sleep(800); } catch (InterruptedException e) { }
        System.out.println(getName() + " quitting"); }
}
```

### Exam tip
Write the run body first, then the four start calls. 8 minutes.

---

---

## Q.10(a) Explain isAlive() and join() methods of Thread with example code snippet.

*June/July 2024, Q.10(a), 6 marks. Also BCS306A set 11, Q.9(b), 6 marks.*

### Definition
`isAlive()` checks whether a thread is still running.
`join()` waits until that thread ends.
Like asking "is he inside?" and then waiting at the gate.

### Remember
**A-J-W** = Alive, Join, Wait.

### Points
1. **isAlive true** = after `start()` and before the end.
2. **isAlive false** = before `start()`.
3. **Use** = it tells whether a child is still working.
4. **join** = it waits until that thread dies.
5. **join(ms)** = it waits at most the given time.
6. **Purpose** = `join()` stops `main` from ending first.
7. **Catch** = `join()` throws `InterruptedException`.
8. **Pattern** = start all threads, then join each one.
9. **After** = print the final summary after the joins.

### Syntax
```java
t.join();   // or: t.join(1000);
```

### Example
```java
Thread t = new Thread(() -> System.out.println("child work"));
System.out.println(t.isAlive());   // false
t.start();
t.join();
System.out.println("main ends after child");
```

### Exam tip
Write both method names and one line each first. 6 minutes.

---

---
