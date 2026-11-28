# Module 4 — All Definitions Cheat Sheet (Easy to Understand & Tell to Ma'am)

> Each concept: **simple definition → key points to remember → syntax (if applicable)**

---

## 1. Exception

**What it is:** An exception is an abnormal condition that happens while a program is running and stops the normal flow.

**Points to remember:**
- In Java an exception is an object, created when the abnormal condition occurs.
- It is thrown to the runtime system, which looks for a handler.
- Examples: divide by zero, array index out of range, null reference, file not found.
- Exceptions can be handled, so the program can continue instead of crashing.

**Syntax:**
```java
int r = a / b;   // may throw ArithmeticException
```

---

## 2. Exception Hierarchy and Types

**What it is:** All exceptions come under `Throwable`, which splits into `Exception` and `Error`.

**Points to remember:**
- `Throwable` is the top class, with `Exception` and `Error` below it.
- Checked exceptions must be handled or declared, for example `IOException`, `SQLException`.
- Unchecked exceptions are `RuntimeException` and its subclasses, for example `ArithmeticException`, `NullPointerException`, `ArrayIndexOutOfBoundsException`.
- `Error` means a serious JVM problem such as `StackOverflowError`, and is not handled normally.

**Syntax:**
```java
try { } catch (IOException e) { }
```

---

## 3. Uncaught Exception

**What it is:** An exception with no matching handler is uncaught, and the JVM prints a stack trace and ends the program.

**Points to remember:**
- The default handler prints the exception name, message and line numbers.
- Everything after the throwing line in `main` does not run.

**Syntax:**
```java
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

---

## 4. try and catch

**What it is:** `try` holds the risky statements and `catch` holds the handling code for a particular exception type.

**Points to remember:**
- A `try` must be followed by at least one `catch` or a `finally`.
- When an exception occurs, the rest of the `try` block is skipped and the matching `catch` runs.
- If no exception occurs, `catch` is skipped.

**Syntax:**
```java
try { risky(); } catch (ArithmeticException e) { System.out.println(e); }
```

---

## 5. Multiple catch Clauses

**What it is:** One `try` can have several `catch` blocks, each for a different exception type.

**Points to remember:**
- They are checked in order, top to bottom.
- A subclass must come before its superclass, otherwise the later block is unreachable.
- Only the first matching handler runs.

**Syntax:**
```java
try { } catch (ArithmeticException e) { } catch (ArrayIndexOutOfBoundsException e) { } catch (Exception e) { }
```

---

## 6. Nested try

**What it is:** A `try` block written inside another `try` block.

**Points to remember:**
- The inner handler is tried first, then the outer one.
- Used when one part of a risky block needs separate handling.
- If the inner block has no match, the exception moves to the outer `try`.

**Syntax:**
```java
try { try { } catch (Exception e) { } } catch (Exception e) { }
```

---

## 7. throw

**What it is:** `throw` is used to raise an exception object yourself, at the point you decide.

**Points to remember:**
- Takes exactly one exception object: `throw new MyException("msg");`
- Execution stops at the `throw` line and control moves to the handler.
- Used for your own validation rules, for example age below 18.

**Syntax:**
```java
if (age < 18) throw new ArithmeticException("Not eligible");
```

---

## 8. throws

**What it is:** `throws` declares that a method may pass an exception up to whoever calls it.

**Points to remember:**
- Written in the method signature, can list many exception types separated by commas.
- Used mainly for checked exceptions.
- The caller must then handle it or declare it again.
- `throw` raises one object, `throws` declares the possibility.

**Syntax:**
```java
void read() throws IOException { }
```

---

## 9. finally

**What it is:** `finally` is a block that always runs, whether an exception occurred or not.

**Points to remember:**
- Used to close files, release connections, free resources.
- Runs even if there is a `return` in `try` or `catch`.
- The only case it does not run is `System.exit()`.

**Syntax:**
```java
try { } catch (Exception e) { } finally { System.out.println("done"); }
```

---

## 10. Java's Built-in Exceptions

**What it is:** The ready-made exception classes in the standard library.

**Points to remember:**
- Arithmetic: `ArithmeticException`.
- Array: `ArrayIndexOutOfBoundsException`, `NegativeArraySizeException`.
- Null: `NullPointerException`.
- String and number: `NumberFormatException`, `StringIndexOutOfBoundsException`.
- Class: `ClassNotFoundException`, `ClassCastException`.
- Input output: `IOException`, `FileNotFoundException`.

**Syntax:**
```java
int n = Integer.parseInt("abc");   // NumberFormatException
```

---

## 11. Custom Exception (User-defined)

**What it is:** Your own exception class, written by extending `Exception` or `RuntimeException`.

**Points to remember:**
- Extend `Exception` for a checked one, `RuntimeException` for an unchecked one.
- Give a constructor that passes the message to the parent with `super(msg)`.
- Used when the built-in exceptions do not describe your rule.

**Syntax:**
```java
class AgeException extends Exception { AgeException(String m) { super(m); } }
```

---

## 12. Chained Exceptions

**What it is:** Chained exceptions keep the original cause inside a new exception, so the full reason is not lost.

**Points to remember:**
- Pass the cause as a second argument: `new MyException("msg", cause)`.
- `getCause()` returns the original exception.
- `initCause()` sets the cause when the constructor does not take one.

**Syntax:**
```java
throw new MyException("read failed", ioEx);
```

---

## 13. Thread and the Java Thread Model

**What it is:** A thread is a single path of execution inside a program, and the thread model lets many such paths run in one program.

**Points to remember:**
- Java supports multithreading, so several threads share the same memory and run apparently at the same time.
- Each thread has its own stack and program counter, but shares objects.
- Threads are used for background work, so the user interface does not freeze.
- The scheduler decides which thread runs, so order is not guaranteed.

**Syntax:**
```java
Thread t = new Thread(() -> System.out.println("running"));
```

---

## 14. The Main Thread

**What it is:** The thread that starts automatically when a Java program runs and calls `main()`.

**Points to remember:**
- It is created by the JVM before `main` runs.
- Any thread you create is a child of the main thread.
- The program ends when all non-daemon threads finish.

**Syntax:**
```java
Thread t = Thread.currentThread();  System.out.println(t.getName());   // main
```

---

## 15. Creating a Thread

**What it is:** A thread is created either by extending `Thread` or by implementing `Runnable`.

**Points to remember:**
- Extending `Thread`: override `run()`, then call `start()`.
- Implementing `Runnable`: pass the object to `new Thread(r)`, then call `start()`.
- Always call `start()`, not `run()`. Calling `run()` directly runs on the current thread.
- `Runnable` is preferred because the class can still extend another class.

**Syntax:**
```java
class T extends Thread { public void run() { } }  new T().start();
class R implements Runnable { public void run() { } }  new Thread(new R()).start();
```

---

## 16. Creating Multiple Threads

**What it is:** Running several threads at the same time from one program.

**Points to remember:**
- Create several thread objects and call `start()` on each.
- The output order is not fixed, the scheduler decides.
- Shared data between threads needs care, otherwise results become wrong.

**Syntax:**
```java
for (int i = 1; i <= 3; i++) new Worker(i).start();
```

---

## 17. isAlive() and join()

**What it is:** `isAlive()` tells whether a thread is still running, and `join()` makes the caller wait for a thread to finish.

**Points to remember:**
- `isAlive()` returns true before the thread finishes and false after.
- `join()` blocks the calling thread until the other thread ends.
- `join()` is used when a result must be complete before moving on.

**Syntax:**
```java
t.join();  if (t.isAlive()) System.out.println("still running");
```

---

## 18. Thread Priorities

**What it is:** A number from 1 to 10 that hints to the scheduler which thread should be preferred.

**Points to remember:**
- Constants: `MIN_PRIORITY` 1, `NORM_PRIORITY` 5, `MAX_PRIORITY` 10.
- It is only a hint, so a high priority thread is not guaranteed to run first.
- Set with `setPriority()` and read with `getPriority()`.

**Syntax:**
```java
t.setPriority(Thread.MAX_PRIORITY);
```

---

## 19. Thread States (Life Cycle)

**What it is:** The stages a thread passes through from creation to death.

**Points to remember:**
- New: object created, `start()` not called yet.
- Runnable: ready to run, waiting for the scheduler.
- Running: currently executing.
- Blocked or Waiting: waiting for a lock, or for `sleep()`, `wait()` or `join()`.
- Terminated: `run()` has finished.
- Read with `getState()`, and `isAlive()` is false before `start()` and after death.

**Syntax:**
```java
Thread.State s = t.getState();   // NEW, RUNNABLE, BLOCKED, WAITING, TERMINATED
```
