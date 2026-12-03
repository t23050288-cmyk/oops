# JAVA (1BCS302) Module 4: Exception Handling and Threads
## Answers for 8 VTU question papers

> Every question below is printed exactly as it appears in the paper. The paper
> name and the question number are given under each heading. Each answer follows
> this order: **Definition, Points, Example, Syntax, Program, Output,
> Conclusion**. All 33 programs are in [programs/](programs/), one folder per
> question. Each program was **compiled and run with JDK 17**. The output shown
> is real output from that run.

**Papers used:** Dec2023/Jan2024, June/July 2024, Dec2024/Jan2025,
June/July 2025, June/July 2025 Makeup, Dec2025/Jan2026, Model Set 1,
BCS306A paper set 11.

**A note on module numbers:** the printed papers put threads in "Module 5" and
packages in "Module 4". This set is arranged by topic. So all exception and
thread questions from the 8 papers are collected here. Package questions are
answered in the packages set.

---

# Part A: Exception Handling Basics

## Q1. Define Exception. Explain Exception handling mechanism provided in Java along with syntax and example.

*Dec2023/Jan2024, Q.8(a), 10 marks. Also BCS306A set 11, Q.7(b), 6 marks.*

### Definition
Think of an exception as a sudden power cut at home. The work stops at once.
An exception (a sudden error while the program runs) breaks the normal flow.
In Java the backup generator is the `catch` block (the part that handles the error).

### Points
1. Errors come in two kinds: compile time and run time.
2. Compile time errors are spelling mistakes found by the compiler.
3. Run time errors happen while the program is running.
4. We call these run time errors exceptions.
5. Every exception is an object (a live copy of a class).
6. The parent of all exceptions is `Throwable`.
7. `Throwable` has two children: `Exception` and `Error`.
8. `Error` is a very bad problem, like `OutOfMemoryError`.
9. `Exception` is the branch our code handles.
10. Java uses five keywords: `try`, `catch`, `throw`, `throws`, `finally`.

```java
try {
    int r = 10 / 0;                  // risky line
} catch (ArithmeticException e) {
    System.out.println("Caught " + e);
}
```

### Syntax
```java
try { riskyCode(); } catch (ExceptionType e) { handleError(e); }
```

### Program (`programs/Q01/ExceptionDemo.java`)
```java
public class ExceptionDemo {
    public static void main(String[] args) {
        int a = 10, b = 0;
        try {
            int r = a / b;                        // risky line
            System.out.println("Result " + r);    // never reached
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e);
        }
        int[] marks = {40, 55, 60};
        try {
            System.out.println(marks[5]);         // only 3 elements
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e);
        }
        System.out.println("Program continues normally");
    }
}
```

**Output:**
```
Caught: java.lang.ArithmeticException: / by zero
Caught: java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
Program continues normally
```


### Conclusion
A power cut does not end the day. The generator starts and the work carries on.

---

## Q2. Discuss about exception handling in Java. Give the framework of the exception handling block. List the types of exception.

*Dec2024/Jan2025, Q.7(b), 8 marks.*

### Definition
Think of exception handling as a hospital emergency ward. A patient comes in and one doctor takes the case.
In Java the error object is the patient. The `catch` block is the doctor who takes the case.

### Points
1. An error makes an exception object. Java throws it.
2. The runtime looks for a matching `catch` block.
3. The match can be the same class or a parent class.
4. The catch block runs, then the program moves on.
5. If no catch matches, the error goes to the caller.
6. This upward trip is called propagation (passing up).
7. If `main` cannot catch it, the program stops.
8. One try can have many catch blocks and one finally.
9. Only the first matching catch block runs.

```java
try {
    int n = Integer.parseInt("12a");
} catch (NumberFormatException e) {
    System.out.println("Not a number");
}
```

### Syntax
```java
try { statements; } catch (Type1 e) { handler1; } catch (Type2 e) { handler2; } finally { cleanup; }
```

### Types of exception
| Type | Meaning | Examples |
|---|---|---|
| Checked | The compiler makes us handle it | `IOException`, `SQLException` |
| Unchecked | Found only while the program runs | `ArithmeticException`, `NullPointerException` |
| Error | A very bad problem inside the JVM (the Java machine that runs our code) | `OutOfMemoryError`, `StackOverflowError` |

Checked ones sit under `Exception`. Unchecked ones sit under `RuntimeException`.

### Program (`programs/Q02/TryCatchFramework.java`)
```java
public class TryCatchFramework {
    public static void main(String[] args) {
        String text = "12a";
        try {
            int n = Integer.parseInt(text);
            System.out.println("Number is " + n);
        } catch (NumberFormatException e) {
            System.out.println("Not a number: " + text);
        } finally {
            System.out.println("finally block runs");
        }
        System.out.println("Rest of the program runs");
    }
}
```

**Output:**
```
Not a number: 12a
finally block runs
Rest of the program runs
```


### Conclusion
The shape is one try, many catch blocks and one finally.
The error climbs up the call stack (the list of running methods).
It stops at the first handler that takes it.

---

## Q3. Define an exception, with syntax explain all five keywords used in exception handling.

*Dec2025/Jan2026, Q.7(c), 6 marks. Also June/July 2025, Q.7(b), 10 marks.*

### Definition
Think of an exception as a flat tyre on a trip. The trip stops suddenly, and someone
has to fix it. In Java that "someone" is the catch block. The fix lets the program carry on.

### Points
1. `try`: the risky part. We put the code that may fail inside it.
2. A `try` must have a `catch` or a `finally`, else Java will not compile.
3. `catch`: the repair shop. It receives the error object and fixes the problem.
4. The type written in `catch` decides which errors it can take.
5. `throw`: we push an error out ourselves, on purpose.
6. It takes one object: `throw new Type("message");`
7. `throws`: a warning line in the method header.
8. It tells the caller "this method may fail, be ready".
9. `finally`: the last stop. It runs whether the code worked or failed.
10. `finally` runs even if the method returns early.

```java
try {
    int n = Integer.parseInt("12a");   // fails here
} catch (NumberFormatException e) {
    System.out.println("Not a number"); // repaired here
}
```

### Syntax
```java
try { risky(); } catch (Exception e) { fix(); } finally { cleanup(); }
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
Five keywords have five jobs. try guards, catch handles, throw raises, throws
warns and finally cleans up.

---

## Q4. Define an exception. What are the key terms used in exception handling? Explain.

*Model Set 1, Q.7(c), 6 marks.*

### Definition
Think of these terms as the parts of a first aid box. Each part has one clear job.
In Java the same is true for the words we use to handle errors.

### Key terms
1. **Exception**: the object that describes the error.
2. **Throwable**: the parent of everything we can throw.
3. **try**: the guarded block where risky code sits.
4. **catch**: the handler block. It names the error type.
5. **throw**: the line that raises an error object.
6. **throws**: the header clause that lists possible errors.
7. **finally**: the block that always runs at the end.
8. **Checked exception**: the compiler makes us handle it.
9. **Unchecked exception**: a `RuntimeException`, not forced by the compiler.
10. **Propagation**: passing an unhandled error up to the caller.

```java
try {
    int[] a = new int[3];
    System.out.println(a[5]);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Bad index");
}
```

### Syntax
```java
try { riskyCode(); } catch (ExceptionType e) { handle(e); } finally { cleanup(); }
```

### Conclusion
These words are the alphabet of the chapter. One short line for each is enough
for 6 marks.

---

## Q5. Define package, access protection, import packages, exception and exception types in Java.

*June/July 2025 Makeup, Q.7(a), 5 marks.*

### Definition
Think of exception types as three baskets. Every error drops into one of them.
An exception (a sudden error while the program runs) is the object in the basket.

Package and access protection belong to the packages set. Only the last two terms
are answered here.

### Points
1. **Checked exceptions**: the compiler checks them at compile time.
2. We must catch them or declare them with `throws`.
3. Examples are `IOException`, `SQLException` and `InterruptedException`.
4. **Unchecked exceptions** are children of `RuntimeException`.
5. The compiler does not force us to handle these.
6. Examples are `ArithmeticException` and `NullPointerException`.
7. **Errors** come from the JVM itself. We do not handle them.
8. Examples are `OutOfMemoryError` and `StackOverflowError`.

```java
try {
    int x = 5 / 0;
} catch (RuntimeException e) {          // unchecked
    System.out.println("Caught " + e);
}
```

### Syntax
```java
catch (ExceptionType e) { handle(e); }   // checked types also need try-catch or throws
```

### Conclusion
Exception types decide one thing. They decide whether the compiler forces us to
handle the error.

---

## Q6. Give the general form of an exception handling block and write a Java program to illustrate multiple catch classes.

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

## Q7. Explain the general form of an exception handling block and throws clause in Java exception handling.

*June/July 2025 Makeup, Q.8(b), 5 marks.*

### Definition
Think of the general form as a fixed recipe for handling errors. It always goes try, then catch, then finally.
`throws` (a warning line in the method header) is the label on the recipe.

### Points
1. The block is `try`, then one or more `catch`, then `finally`.
2. `finally` is optional in the block.
3. `throws` comes after the parameter list and before the body.
4. A method can list many exceptions, separated by commas.
5. `throws` does not raise anything. It only warns the caller.
6. For checked exceptions the clause is compulsory.
7. The caller must catch the error or declare it again.

```java
static void read() throws IOException {          // warns the caller
    throw new IOException("no file");
}
try { read(); } catch (IOException e) { System.out.println(e); }
```

### Syntax
```java
try { statements; } catch (ExceptionType e) { handler; } finally { cleanup; }
returnType methodName(parameters) throws ExceptionType1, ExceptionType2 { }
```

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

## Q8. Demonstrate the working of a nested try block with an example.

*Dec2025/Jan2026, Q.8(c), 6 marks. Also Model Set 1, Q.8(c), 6 marks.*

### Definition
Think of a nested try as a small box inside a big box. The small box keeps its own things first.
A nested try is a `try` block inside another `try`.

### Points
1. The inner try handles its own errors first.
2. If the inner catch cannot handle it, the outer catch tries.
3. If the outer catch also fails, the error goes to the caller.
4. This is the main use of nesting: two levels of safety.
5. Each try block is independent of the other.
6. An error in the inner block skips the rest of the outer block.
7. A broad handler stays outside and a specific handler stays inside.

```java
try {
    try { int x = 10 / 0; } catch (NullPointerException e) { }
} catch (ArithmeticException e) {
    System.out.println("outer caught it");
}
```

### Syntax
```java
try { statements; try { innerStatements; } catch (Type e) { } } catch (Type e) { }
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


### Conclusion
Nested try gives two levels of protection. The inner block handles local errors
and the outer block is the safety net.

---

## Q9. Write a program to illustrate for nested try statements.

*BCS306A set 11, Q.8(a), 6 marks.*

### Definition
Think of this program as two gates in a row. The first gate checks the text, the second gate does the division.
If a gate fails, its own guard catches it.

### Points
1. The outer try does the text to number work.
2. A wrong string gives `NumberFormatException`.
3. The inner try does the division.
4. A zero divisor gives `ArithmeticException`.
5. `Integer.parseInt` turns text into a number.
6. It throws `NumberFormatException` when the text is not a number.
7. Two try blocks give two different messages.

```java
try {
    int n = Integer.parseInt("12");
    try { System.out.println(100 / n); } catch (ArithmeticException e) { }
} catch (NumberFormatException e) {
    System.out.println("bad number");
}
```

### Syntax
```java
try { int n = Integer.parseInt(text);
      try { int r = a / n; } catch (ArithmeticException e) { } } catch (NumberFormatException e) { }
```

### Program (`programs/Q09/NestedTryDivision.java`)
```java
public class NestedTryDivision {
    static void divide(String s1, String s2) {
        try {
            int a = Integer.parseInt(s1);
            int b = Integer.parseInt(s2);
            try {
                System.out.println(a + " / " + b + " = " + (a / b));
            } catch (ArithmeticException e) {
                System.out.println("divide by zero");
            }
        } catch (NumberFormatException e) {
            System.out.println("Incorrect argument type");
        }
    }
    public static void main(String[] args) {
        divide("10", "4");
        divide("10", "0");
        divide("10", "aa");
    }
}
```

**Output:**
```
10 / 4 = 2
divide by zero
Incorrect argument type
```


### Conclusion
Two try blocks give two different messages. The program never crashes on a bad input.

---

## Q10. Discuss about throw and throws features.

*BCS306A set 11, Q.7(c), 4 marks.*

### Definition
Think of `throw` as shouting a warning out loud. Think of `throws` as a sign on the door that lists the dangers.
`throw` (raising an error on purpose) sends one object. `throws` (the header warning) only tells the caller.

### Points
1. `throw` is followed by one object of a `Throwable` class.
2. It can appear anywhere inside a method body.
3. The work stops at the `throw` line.
4. Then Java looks for the nearest matching catch block.
5. We can throw a built in or a custom exception.
6. `throws` comes after the parameter list of the method.
7. It can list many types, separated by commas.
8. It is compulsory for checked exceptions that we do not catch.
9. `throws` only informs. It never raises an object.

```java
static void age(int a) throws ArithmeticException {
    if (a < 18) throw new ArithmeticException("too young");
}
age(10);          // caller must handle or declare
```

### Syntax
```java
throw new ExceptionType("message");
returnType methodName(parameters) throws ExceptionType { }
```

### Program (`programs/Q10/ThrowThrowsDemo.java`)
```java
public class ThrowThrowsDemo {
    // throws: this method warns the caller
    static void withdraw(int balance, int amount) throws Exception {
        if (amount > balance)
            throw new Exception("not enough balance");   // throw: actual object
        System.out.println("withdrawn " + amount + ", left " + (balance - amount));
    }
    public static void main(String[] args) {
        try {
            withdraw(5000, 2000);
            withdraw(5000, 9000);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println("main ends");
    }
}
```

**Output:**
```
withdrawn 2000, left 3000
Caught: not enough balance
main ends
```


### Conclusion
`throw` raises one object at run time. `throws` declares the risk at compile time.

---

## Q11. Compare throw and throws keyword by providing suitable example program.

*Dec2024/Jan2025, Q.8(a), 10 marks.*

### Definition
Think of `throw` as pulling the fire alarm. Think of `throws` as the notice on the wall that says fire is possible.
One acts at run time, the other sits in the header.

### Points
1. Purpose: `throw` raises an error, `throws` declares it.
2. Position: `throw` sits in the body, `throws` in the header.
3. Followed by: `throw` takes one object, `throws` takes class names.
4. Type: `throw` is a statement, `throws` is a clause.
5. Count: one object per `throw`, many classes per `throws`.
6. Object: `throw` uses `new`, `throws` creates nothing.
7. Compile effect: `throws` forces handling for checked exceptions.
8. Duty: `throws` pushes the handling work to the caller.

```java
static void div(int b) throws ArithmeticException {    // declares
    if (b == 0) throw new ArithmeticException("zero");  // raises
}
try { div(0); } catch (ArithmeticException e) { System.out.println(e); }
```

### Syntax
```java
throw new ExceptionType("message");
returnType methodName(parameters) throws ExceptionType { }
```

### Program (`programs/Q11/ThrowVsThrows.java`)
```java
public class ThrowVsThrows {
    static void validate(int marks) {                    // no throws needed
        if (marks < 0 || marks > 100)
            throw new IllegalArgumentException("marks out of range: " + marks);
        System.out.println("marks accepted: " + marks);
    }
    static void readFile(String name) throws java.io.IOException {   // throws
        if (!name.endsWith(".txt"))
            throw new java.io.IOException("only .txt files allowed");
        System.out.println("file ok: " + name);
    }
    public static void main(String[] args) {
        try {
            validate(80);
            validate(120);
        } catch (IllegalArgumentException e) {
            System.out.println("throw caught: " + e.getMessage());
        }
        try {
            readFile("notes.txt");
            readFile("notes.pdf");
        } catch (java.io.IOException e) {
            System.out.println("throws caught: " + e.getMessage());
        }
        System.out.println("main ends");
    }
}
```

**Output:**
```
marks accepted: 80
throw caught: marks out of range: 120
file ok: notes.txt
throws caught: only .txt files allowed
main ends
```


### Conclusion
`throw` is the action and `throws` is the declaration. A method throws an object
and declares the type.

---

## Q12. Write a program that contains one method that will throw an IllegalAccessException and use proper exception handles so that the exception should be printed.

*Model Set 1, Q.7(b), 7 marks.*

### Definition
Think of this error as a locked room. You reach for the handle and the door will not open.
`IllegalAccessException` (an error for touching something we may not touch) is checked by the compiler.

### Points
1. It is a checked exception, so `throws` is compulsory.
2. The method header must write `throws IllegalAccessException`.
3. The caller must use try-catch, or the code will not compile.
4. Printing `e` shows the class name and the message.
5. `getMessage()` shows only the message text.
6. A checked exception must be declared by the thrower.

```java
static void open() throws IllegalAccessException {
    throw new IllegalAccessException("access denied");
}
try { open(); } catch (IllegalAccessException e) { System.out.println(e); }
```

### Syntax
```java
returnType methodName(parameters) throws IllegalAccessException { throw new IllegalAccessException("msg"); }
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
The thrower declares the error and the caller catches it. Then it prints cleanly
instead of killing the program.

---

## Q13. Explain about the need for finally block.

*Dec2024/Jan2025, Q.8(b), 8 marks.*

### Definition
Think of `finally` as switching off the lights before you leave. You do it whether the day went well or badly.
`finally` (the part that always runs at the end) holds the cleanup code.

### Points
1. Cleanup: files, sockets and connections must always be closed.
2. If the try block jumps out on an error, later code is skipped.
3. `finally` is not skipped in that case.
4. If the try block has `return`, `finally` still runs first.
5. Normal completion also goes through `finally`.
6. So the cleanup code is written only once.
7. If no catch matches, `finally` runs before the error goes up.
8. Only `System.exit()` or a JVM crash can skip it.
9. A `try` with only `finally` and no catch is legal.

```java
try {
    System.out.println("work");
    return;                       // finally still runs
} finally {
    System.out.println("cleanup");
}
```

### Syntax
```java
try { statements; } catch (ExceptionType e) { handler; } finally { cleanup; }
```

### Program (`programs/Q13/FinallyDemo.java`)
```java
public class FinallyDemo {
    static int divide(int x) {
        try {
            int r = 10 / x;
            return r;
        } catch (ArithmeticException e) {
            System.out.println("catch: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("finally runs for x = " + x);
        }
    }
    public static void main(String[] args) {
        System.out.println("returned " + divide(2));
        System.out.println("returned " + divide(0));
        System.out.println("main ends");
    }
}
```

**Output:**
```
finally runs for x = 2
returned 5
catch: / by zero
finally runs for x = 0
returned -1
main ends
```


### Conclusion
`finally` is the cleanup promise of Java. Whatever path the try block takes, the
finally block runs.

---

# Part C: Java's Built-in Exceptions

## Q14. Enlist any three java Built-in exceptions and explain.

*BCS306A set 11, Q.8(b), 6 marks.*

### Definition
Think of built in exceptions as ready made medicines in a first aid box. Java already packed them for common problems.
We do not have to write these classes ourselves.

### Points
1. **ArithmeticException**: whole number division by zero. It is unchecked.
2. **ArrayIndexOutOfBoundsException**: an array index below 0 or too large.
3. **NullPointerException**: a method or field used through a null reference.
4. **NumberFormatException**: a string that is not a valid number.
5. **ClassCastException**: an object cast to a wrong type.
6. All of them extend `RuntimeException`, so handling is not forced.
7. `java.lang` is imported for us, so no import line is needed.
8. We can still catch them with a try-catch block.

```java
try {
    int[] a = new int[2];
    System.out.println(a[3]);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("index problem: " + e.getMessage());
}
```

### Syntax
```java
try { statements; } catch (ExceptionType e) { handler; }
```

### Program (`programs/Q14/BuiltInExceptionsDemo.java`)
```java
public class BuiltInExceptionsDemo {
    public static void main(String[] args) {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("1. " + e);
        }
        try {
            int[] a = new int[3];
            a[5] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("2. " + e);
        }
        try {
            int n = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("3. " + e);
        }
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("4. " + e);
        }
        try {
            Object o = "hello";
            Integer i = (Integer) o;
        } catch (ClassCastException e) {
            System.out.println("5. " + e);
        }
    }
}
```

**Output:**
```
1. java.lang.ArithmeticException: / by zero
2. java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 3
3. java.lang.NumberFormatException: For input string: "abc"
4. java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>" is null
5. java.lang.ClassCastException: class java.lang.String cannot be cast to class java.lang.Integer (java.lang.String and java.lang.Integer are in module java.base of loader 'bootstrap')
```


### Conclusion
Java already has an exception for every common mistake. We write our own only for
our app rules.

---

## Q15. Explain Null Pointer Exception and Arithmetic Exception with an example.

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

## Q16. Explain the following terms with respect to packages (i) Built-in Exceptions (ii) Access protection for packages

*June/July 2025, Q.8(b), 10 marks.*

### Definition
Think of built in exceptions as books already on the library shelf. They sit in packages (folders that group classes), mostly `java.lang`.
We only take them down and use them.

Part (i) is answered here. Part (ii), access protection, belongs to the packages
set.

### Points
1. `java.lang` is imported for us, so its classes need no import.
2. The most general class is `Throwable`.
3. Under `Throwable` are `Exception` and `Error`.
4. Most daily exceptions are children of `RuntimeException`.
5. Unchecked: `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `NullPointerException`.
6. More unchecked: `NumberFormatException`, `ClassCastException`, `IllegalArgumentException`.
7. Checked in java.lang: `ClassNotFoundException`, `IllegalAccessException`, `InterruptedException`.
8. Other packages add their own, like `IOException` and `SQLException`.
9. Built in exceptions carry a message and a class name.

```java
try {
    Object o = "text";
    Integer n = (Integer) o;
} catch (ClassCastException e) {
    System.out.println("wrong cast: " + e.getMessage());
}
```

### Syntax
```java
catch (ExceptionType e) { handler(e); }   // one class per clause
```

### Conclusion
Knowing the built in list saves work. Most common failures already have a class
to catch.

---

# Part D: Creating Your Own Exception Subclasses

## Q17. How do you create your own exception class? Explain with a program.

*June/July 2025, Q.8(a), 10 marks. Also Dec2025/Jan2026, Q.8(b), 7 marks.*

### Definition
Think of a custom exception as a shirt made to your size. The shop has none that fits, so you order one.
In Java we write a new class that extends `Exception`.

### Points
1. Choose the parent: `Exception` for checked, `RuntimeException` for unchecked.
2. Declare the class: `class MyException extends Exception { }`.
3. Add a no argument constructor for errors without a message.
4. Add a constructor that takes a string and calls `super(msg)`.
5. Add extra fields if the handler needs more details.
6. Override `toString()` for a custom printed form.
7. Throw it with `throw new MyException(...)` where the rule breaks.
8. Declare it with `throws` in the method header.
9. Catch it with a `catch (MyException e)` block at the caller.
10. After that it behaves like any built in exception.

```java
class LowMarksException extends Exception {
    LowMarksException(String msg) { super(msg); }
}
throw new LowMarksException("marks below 35");
```

### Syntax
```java
class MyException extends Exception { MyException(String msg) { super(msg); } }
throw new MyException("message");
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
Write the class, extend `Exception`, pass the message to `super`. Then throw it
where the rule breaks and catch it at the caller.

---

## Q18. Build a Java program for a banking application to throw an exception, where a person tries to withdraw the amount even though he/she has lesser than minimum balance (Create a custom exception)

*Dec2023/Jan2024, Q.7(b), 10 marks.*

### Definition
Think of this as a shop rule that says "do not sell below cost". The counter refuses the deal and explains why.
In Java the rule sits in `withdraw()` and the refusal is a custom exception.

### Points
1. `MinimumBalanceException` extends `Exception`, so it is checked.
2. `Account` keeps `balance` private and `MIN` as a constant.
3. `withdraw()` checks balance minus amount against the minimum.
4. If the result is too low, it throws the error.
5. The message states the shortfall clearly.
6. Otherwise it updates the balance and prints a receipt line.
7. The caller uses try-catch, so one failure does not stop the app.
8. This is better than an error code, which can be ignored.
9. The balance changes only through `withdraw()`.

```java
class MinimumBalanceException extends Exception {
    MinimumBalanceException(String msg) { super(msg); }
}
if (balance - amount < MIN) throw new MinimumBalanceException("low balance");
```

### Syntax
```java
void withdraw(double amount) throws MinimumBalanceException { if (balance - amount < MIN) throw new MinimumBalanceException("msg"); }
```

### Program (`programs/Q18/BankDemo.java`)
```java
class MinimumBalanceException extends Exception {
    MinimumBalanceException(String msg) {
        super(msg);
    }
}
class Account {
    private int balance;
    private final int MIN = 1000;
    Account(int balance) { this.balance = balance; }
    void withdraw(int amount) throws MinimumBalanceException {
        if (balance - amount < MIN)
            throw new MinimumBalanceException(
                "Cannot withdraw " + amount + ". Balance " + balance + " would fall below minimum " + MIN);
        balance = balance - amount;
        System.out.println("Withdrawn " + amount + ", balance " + balance);
    }
}
public class BankDemo {
    public static void main(String[] args) {
        Account acc = new Account(5000);
        try {
            acc.withdraw(2000);
            acc.withdraw(4000);          // would leave 1000-1000 = below min
        } catch (MinimumBalanceException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
        System.out.println("Thank you for banking with us");
    }
}
```

**Output:**
```
Withdrawn 2000, balance 3000
Transaction failed: Cannot withdraw 4000. Balance 3000 would fall below minimum 1000
Thank you for banking with us
```


### Conclusion
The custom exception protects the minimum balance rule. The program still runs
after refusing the deal.

---

## Q19. Write a custom exception in Java called "less marks" and raise this exception when marks entered by valuator in the range [30-34]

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

## Q20. Develop a Java program to create custom exception for Negative odd numbers.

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

## Q21. Develop a Java program to raise a custom exception for division by zero using try, catch, throw and finally.

*Dec2024/Jan2025, Q.7(c), 8 marks. Also June/July 2025 Makeup, Q.8(c), 10 marks.*

### Definition
Think of a careful cashier who checks the amount before pressing the button. Here the code checks the divisor before dividing.
It raises its own error instead of waiting for the JVM.

### Points
1. `DivideByZeroException` extends `Exception`, so it is checked.
2. `divide()` checks `b == 0` before dividing.
3. It uses `throw` to raise the custom object.
4. The header declares `throws DivideByZeroException`.
5. `main` wraps the call in a `try` block.
6. A `catch` block handles the error.
7. `finally` prints a line for every attempt.
8. This shows the full flow: check, throw, declare, catch, clean up.
9. The same pattern works for any business rule.

```java
class DivideByZeroException extends Exception {
    DivideByZeroException(String msg) { super(msg); }
}
static int divide(int a, int b) throws DivideByZeroException { if (b == 0) throw new DivideByZeroException("zero"); return a / b; }
```

### Syntax
```java
int divide(int a, int b) throws DivideByZeroException { if (b == 0) throw new DivideByZeroException("msg"); return a / b; }
try { divide(a, b); } catch (DivideByZeroException e) { handler; } finally { cleanup; }
```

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

## Q22. Discuss about chained exceptions.

*Dec2024/Jan2025, Q.8(c), 8 marks.*

### Definition
Think of a chained exception as a note that points to another note. The top note gives the short reason, the lower note gives the real one.
In Java the second exception is kept as the cause (the reason behind the error).

### Points
1. Low level code often fails with a technical error.
2. High level code wants a clearer, more useful message.
3. If the old exception is dropped, the real reason is lost.
4. Chaining keeps both exceptions in one object.
5. `Throwable` has a constructor that takes a cause.
6. `initCause()` sets the cause later, and only once.
7. `getCause()` returns the stored cause, or `null`.
8. The cause can have its own cause, so chains get long.
9. `printStackTrace()` shows the chain with "Caused by:" lines.
10. Custom exceptions should also take a `(String, Throwable)` pair.

```java
try {
    int r = 10 / 0;
} catch (ArithmeticException e) {
    throw new RuntimeException("calculation failed", e);   // keeps the cause
}
```

### Syntax
```java
throw new ExceptionType("message", causeObject);
Throwable root = e.getCause();
```

### Program (`programs/Q22/ChainedExceptionDemo.java`)
```java
public class ChainedExceptionDemo {
    static void lowLevel() {
        int[] a = new int[2];
        System.out.println(a[5]);            // causes ArrayIndexOutOfBounds
    }
    static void highLevel() {
        try {
            lowLevel();
        } catch (ArrayIndexOutOfBoundsException e) {
            // wrap the real cause inside a new exception
            throw new RuntimeException("Failed while reading record", e);
        }
    }
    public static void main(String[] args) {
        try {
            highLevel();
        } catch (RuntimeException e) {
            System.out.println("Outer: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
```

**Output:**
```
Outer: Failed while reading record
Cause: java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 2
```


### Conclusion
Chaining means this failed because that failed. `getCause()` lets the handler walk
back to the root reason.

---

## Q23. What is chained exception? Give an example that illustrates the mechanics of handling chained exceptions.

*BCS306A set 11, Q.8(c), 8 marks. Also Dec2025/Jan2026, Q.7(b), 7 marks.*

### Definition
Think of it as a parcel with a label inside a label. The outside label is friendly, the inside label has the real detail.
Java keeps both exceptions, and `getCause()` reads the inner one.

### Points
1. A low level method fails and throws its own exception.
2. The middle layer catches it and throws a new one.
3. The old object is passed as the second constructor argument.
4. The constructor calls `super(message, cause)` and stores it.
5. The top layer catches the outer exception.
6. `getCause()` returns the middle exception.
7. A second `getCause()` call returns the root exception.
8. `printStackTrace()` prints the whole chain with "Caused by:".
9. The user sees a clean message and the log keeps the detail.

```java
try {
    databaseCall();
} catch (SQLException e) {
    throw new ServiceException("save failed", e);
}
// later: e.getCause() walks the chain
```

### Syntax
```java
class ServiceException extends Exception { ServiceException(String msg, Throwable cause) { super(msg, cause); } }
Throwable root = outer.getCause();
```

### Program (`programs/Q23/ChainedMechanicsDemo.java`)
```java
class DatabaseException extends Exception {
    DatabaseException(String msg, Throwable cause) {
        super(msg, cause);                 // pass the cause up
    }
}
class ServiceException extends Exception {
    ServiceException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
public class ChainedMechanicsDemo {
    static void readTable() throws DatabaseException {
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            throw new DatabaseException("table read failed", e);
        }
    }
    static void getStudent() throws ServiceException {
        try {
            readTable();
        } catch (DatabaseException e) {
            throw new ServiceException("student service failed", e);
        }
    }
    public static void main(String[] args) {
        try {
            getStudent();
        } catch (ServiceException e) {
            System.out.println("Top message : " + e.getMessage());
            Throwable c1 = e.getCause();
            System.out.println("Cause 1     : " + c1);
            Throwable c2 = c1.getCause();
            System.out.println("Root cause  : " + c2);
        }
    }
}
```

**Output:**
```
Top message : student service failed
Cause 1     : DatabaseException: table read failed
Root cause  : java.lang.ArithmeticException: / by zero
```


### Conclusion
Chaining keeps a friendly message on top and the technical truth underneath.
`getCause()` is the tool that reads it.

---

# Part F: The Java Thread Model and Creating Threads

## Q24. Define a thread. Also discuss the different ways of creating a thread.

*Dec2023/Jan2024, Q.9(a), 6 marks. Also Model Set 1, Q.9(a), 7 marks.*

### Definition
Think of a thread as one cook in a kitchen. Two cooks can work at the same time and share the same kitchen.
A thread (one small worker inside the program) is one flow of control.

### Points
1. A program in running state is called a process (a full running program).
2. A process can be split into smaller units called threads.
3. Every Java program starts with one main thread.
4. Threads of one program share the heap (the common memory store).
5. Each thread has its own stack (its own small work area).
6. Shared memory makes talk between threads cheap, but needs care.
7. Way 1: extend the `Thread` class and override `run()`.
8. Way 2: implement `Runnable` and pass the object to `Thread`.
9. The work goes in `run()`, and `start()` begins the thread.
10. `start()` makes a new stack and calls `run()` there.

```java
class MyThread extends Thread {
    public void run() { System.out.println("child running"); }
}
new MyThread().start();       // start, never call run()
```

### Syntax
```java
class MyThread extends Thread { public void run() { work(); } }
new Thread(runnableObject).start();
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


### Conclusion
A thread is one flow of control. Java gives two ways to make one: extend Thread or
implement Runnable.

---

## Q25. Explain the two ways in which Java threads can be instantiated. Support your explanation with a sample program.

*Dec2024/Jan2025, Q.9(b), 10 marks.*

### Definition
Think of two ways to hire a worker. You can hire him yourself, or you can hire an agency that brings him.
Java lets a class extend `Thread`. Or the class can implement `Runnable` and hand the task to a `Thread`.

### Points
1. Way 1: declare a class that extends `java.lang.Thread`.
2. Override `run()` with the work of the thread.
3. Create an object of that class, which is a thread object.
4. Call `start()` so the JVM calls `run()` in a new stack.
5. Downside: the class cannot extend any other class.
6. Way 2: implement `Runnable` and write `run()` there.
7. Create a task object and wrap it: `new Thread(task)`.
8. Call `start()` on the thread object.
9. Advantage: the class can still extend another class.
10. A lambda works too: `new Thread(() -> work())`.

```java
class A extends Thread { public void run() { System.out.println("A"); } }
class B implements Runnable { public void run() { System.out.println("B"); } }
new A().start();
new Thread(new B()).start();
```

### Syntax
```java
class MyThread extends Thread { public void run() { work(); } }      // way 1
new Thread(new MyTask()).start();                                    // way 2
```

### Program (`programs/Q25/ThreadInstantiateDemo.java`)
```java
class MyThread extends Thread {
    MyThread(String name) { super(name); }
    public void run() {
        System.out.println(getName() + " is running");
    }
}
class MyRunnable implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is running");
    }
}
public class ThreadInstantiateDemo {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread("Child-Thread");   // first way
        Thread t2 = new Thread(new MyRunnable(), "Runnable-Thread");  // second way
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("main thread ends");
    }
}
```

**Output:**
```
Child-Thread is running
Runnable-Thread is running
main thread ends
```


### Conclusion
Extending Thread gives a thread object directly. Implementing Runnable gives a
task that a Thread runs. Both end with `start()`.

---

## Q26. Explain the different methods of creating threads in Java.

*June/July 2025 Makeup, Q.9(b), 5 marks.*

### Definition
Think of several doors that all lead to the same room. Each door is a different way to start a thread.
The room is `run()`, and every door ends with `start()`.

### Points
1. Extending `Thread`: override `run()`, create the object, call `start()`.
2. Implementing `Runnable`: write `run()`, wrap it in `new Thread(obj)`.
3. Anonymous class: `new Thread() { public void run() { ... } }.start();`
4. Lambda: `new Thread(() -> work()).start();`
5. Executor: `Executors.newFixedThreadPool(3)` and `submit(task)`.
6. An executor reuses threads instead of making new ones.
7. In every case `run()` holds the code and `start()` launches it.

```java
new Thread(() -> System.out.println("lambda thread")).start();
Runnable r = () -> System.out.println("runnable");
new Thread(r).start();
```

### Syntax
```java
new Thread(lambdaOrRunnable).start();
ExecutorService pool = Executors.newFixedThreadPool(3);
```

### Conclusion
The two textbook ways are Thread and Runnable. Lambda and executor forms are
shortcuts on the same idea.

---

## Q27. Define Thread. With diagram explain the java thread model.

*Dec2025/Jan2026, Q.9(a), 7 marks.*

### Definition
Think of the Java thread model as one kitchen with many cooks. Each cook has a private tray, and all share the same stove.
In Java each thread has its own stack (its own tray). All threads share one heap (the common store).

### Points
1. The JVM creates the main thread and calls `main()` in it.
2. The main thread can create child threads.
3. Each child gets its own stack and program counter (its place marker).
4. All threads share the same heap, so objects are common.
5. Shared objects make talk cheap but need care.
6. The thread scheduler (the picker) decides which thread gets the CPU.
7. Java threads are preemptive: a higher priority can take over.
8. Every thread has a priority from 1 to 10, default 5.
9. A thread also has a name, an id and a state.
10. Java does not promise any order of thread running.

### The five states (diagram)
```text
NEW --> RUNNABLE --> RUNNING --> TERMINATED
             |--> BLOCKED / WAITING / TIMED_WAITING --> RUNNABLE
```

| State | Meaning |
|---|---|
| `NEW` | object made, `start()` not called |
| `RUNNABLE` | ready to run, waiting for the CPU |
| `RUNNING` | running on the CPU now |
| `BLOCKED` | waiting for a lock |
| `WAITING` | waiting for another thread |
| `TIMED_WAITING` | waiting with a time limit |
| `TERMINATED` | `run()` finished, the thread is dead |

```java
Thread t = new Thread(() -> System.out.println("work"));
System.out.println(t.getState());     // NEW
t.start();                            // now RUNNABLE
t.join();                             // now TERMINATED
```

### Syntax
```java
Thread t = new Thread(task); t.start();
Thread.State state = t.getState();
```

### Program (`programs/Q27/MainThreadDemo.java`)
```java
public class MainThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t = Thread.currentThread();
        System.out.println("Current thread : " + t);
        System.out.println("Name           : " + t.getName());
        System.out.println("Priority       : " + t.getPriority());
        System.out.println("State          : " + t.getState());
        t.setName("MyThread");
        System.out.println("After rename   : " + t);

        Thread child = new Thread(() -> {
            try { Thread.sleep(200); } catch (InterruptedException e) { }
        }, "Child");
        System.out.println("Child before start : " + child.getState());
        child.start();
        System.out.println("Child after start  : " + child.getState());
        child.join();
        System.out.println("Child after join   : " + child.getState());
    }
}
```

**Output:**
```
Current thread : Thread[main,5,main]
Name           : main
Priority       : 5
State          : RUNNABLE
After rename   : Thread[MyThread,5,main]
Child before start : NEW
Child after start  : RUNNABLE
Child after join   : TERMINATED
```


### Conclusion
The model is many flows of control on one shared heap. One scheduler runs them,
and each thread moves through five states.

---

## Q28. What is multithreading? List and explain the methods to implement multithreading.

*June/July 2025, Q.9(a), 10 marks.*

### Definition
Think of multithreading as one shop with many counters open. Each counter serves a customer at the same time.
In Java each counter is a thread, and all of them share the shop.

### Points
1. It is a form of multitasking inside one program.
2. Process based multitasking runs several programs at once.
3. Thread based multitasking runs several threads of one program.
4. Threads are light, so switching between them is cheap.
5. On one CPU, threads share time and look parallel.
6. On many cores, threads really run side by side.
7. Common uses: smooth screens, servers, games and background work.
8. Java supports it with `java.lang.Thread` and `java.lang.Runnable`.
9. Extend `Thread`: write `run()`, then call `start()`.
10. Implement `Runnable`: pass the task to `new Thread(task)`.

```java
new Thread(() -> System.out.println("lambda task")).start();     // short form
ExecutorService pool = Executors.newFixedThreadPool(2);          // thread pool
pool.submit(() -> System.out.println("pool task"));
pool.shutdown();
```

### Syntax
```java
class MyThread extends Thread { public void run() { work(); } }   // method 1
new Thread(new MyTask()).start();                                 // method 2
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


### Conclusion
Multithreading means many flows of control in one program. Java gives Thread,
Runnable, lambdas and thread pools.

---

## Q29. List and explain benefits of multi-threading.

*June/July 2025, Q.10(a), 10 marks.*

### Definition
Think of it as extra hands in the same shop. The work finishes sooner and the counter never looks closed.
In Java these extra hands are threads inside one program.

### Points
1. Better CPU use: the CPU works while another thread waits.
2. Responsiveness: a background thread keeps the window active.
3. Parallel work: on many cores the total job finishes faster.
4. Cheap switch: threads share one memory space.
5. Easy sharing: threads share the heap, so passing data is simple.
6. Low memory cost: a thread needs only a stack.
7. Better design: a program splits into independent tasks.
8. Servers: each client gets its own thread.
9. Fast start: a thread starts faster than a full process.
10. Java support: `Thread`, `Runnable` and executors are built in.

```java
new Thread(() -> downloadFile()).start();      // long job in background
System.out.println("window still responds");   // main thread stays free
```

### Syntax
```java
Thread worker = new Thread(() -> backgroundJob()); worker.start();
```

### Conclusion
The benefits come down to three things. Better CPU use, faster response and
cheaper data sharing.

---

## Q30. Define multi-threaded programming, thread priorities, synchronization, messaging and the main thread in Java.

*June/July 2025 Makeup, Q.9(a), 5 marks.*

### Definition
Think of thread priority as a VIP line at a ticket counter. The officer picks the VIP first, but the order is not promised.
`setPriority` (which thread gets picked first) only gives a hint.

Synchronization (making threads take turns) is not answered here. Messaging
belongs to that same section.

### Points
1. Priorities are constants: `MIN_PRIORITY` 1, `NORM_PRIORITY` 5, `MAX_PRIORITY` 10.
2. A new thread inherits the priority of its creator.
3. `setPriority(int)` sets it and `getPriority()` reads it.
4. A higher priority thread is picked first by the scheduler.
5. Priority is a hint, not a promise.
6. A value outside 1 to 10 throws `IllegalArgumentException`.
7. The JVM creates the main thread and calls `main()` inside it.
8. `Thread.currentThread()` returns the running thread object.
9. Main is often the last thread to finish, because it starts others.

```java
Thread t = Thread.currentThread();          // main thread
System.out.println(t.getName());            // main
t.setPriority(Thread.MAX_PRIORITY);         // 10
```

### Syntax
```java
threadObject.setPriority(Thread.NORM_PRIORITY);
int p = threadObject.getPriority();
```

### Conclusion
The definitions are short. Many threads in one program. A 1 to 10 priority
hint. A main thread that starts everything.

---

# Part G: Creating Many Threads

## Q31. Define Multithreading, write a program to create multiple threads in java.

*Dec2025/Jan2026, Q.10(a), 7 marks. Also Model Set 1, Q.10(a), 7 marks.*

### Definition
Think of three friends running errands at the same time. Each one finishes on his own, and none waits for the other.
In Java each friend is a thread, started with `start()`.

### Points
1. Every program starts with one thread, `main`.
2. `main` can create any number of child threads.
3. Each child runs its own `run()` in its own stack.
4. The scheduler decides the order, so output order changes.
5. `start()` must be used to get real side by side running.
6. Calling `run()` directly just runs it in `main`.
7. `sleep(ms)` pauses a thread and lets others run.
8. `join()` makes `main` wait for the children.

```java
Thread t1 = new Thread(() -> System.out.println("one"));
Thread t2 = new Thread(() -> System.out.println("two"));
t1.start(); t2.start();
t1.join(); t2.join();
```

### Syntax
```java
Thread t = new Thread(task); t.start();
t.join();   // main waits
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


### Conclusion
Three thread objects, three `start()` calls and three `join()` calls. The program
then has three children running with main.

---

## Q32. Write a program to create multiple threads in JAVA.

*BCS306A set 11, Q.9(a), 10 marks. Also Dec2024/Jan2025, Q.9(a), 10 marks.*

### Definition
Think of three workers with name tags. Each one prints his own name, so we can tell who did what.
In Java the name comes from `super(name)`, and `getName()` reads it.

### Points
1. A class extending `Thread` can take a name through `super(name)`.
2. `getName()` returns that name and keeps the output clear.
3. Each object has its own loop counter, because stacks are separate.
4. `start()` is called once per object.
5. Calling `start()` twice throws `IllegalThreadStateException`.
6. `sleep()` in `run()` must sit inside try-catch.
7. `run()` cannot declare `throws`, so we catch `InterruptedException`.
8. `join()` makes `main` wait, so the last line prints last.
9. Threads share static data, but instance data belongs to each object.

```java
class T extends Thread {
    T(String n) { super(n); }
    public void run() { System.out.println(getName()); }
}
new T("T1").start();
```

### Syntax
```java
class MyThread extends Thread { MyThread(String name) { super(name); } public void run() { work(); } }
new MyThread("T1").start();
```

### Program (`programs/Q32/MultipleThreadsNamed.java`)
```java
class Worker extends Thread {
    Worker(String name) { super(name); }
    public void run() {
        for (int i = 1; i <= 2; i++) {
            System.out.println(getName() + " prints " + i);
            try { Thread.sleep(150); } catch (InterruptedException e) { }
        }
        System.out.println(getName() + " done");
    }
}
public class MultipleThreadsNamed {
    public static void main(String[] args) throws InterruptedException {
        Worker w1 = new Worker("One");
        Worker w2 = new Worker("Two");
        Worker w3 = new Worker("Three");
        w1.start();
        w2.start();
        w3.start();
        w1.join();
        w2.join();
        w3.join();
        System.out.println("All child threads finished");
    }
}
```

**Output:**
```
Three prints 1
Two prints 1
One prints 1
Three prints 2
Two prints 2
One prints 2
Two done
Three done
One done
All child threads finished
```


### Conclusion
Three named threads run together. The join calls make main print its last line only
after all children finish.

---

## Q33. Write a Java program to create 4 threads and each thread when run, will sleep for 500 milliseconds and print its name before "Before Quitting".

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

## Q34. Write a Java program to create 4 Thread and each Thread generates random number and prints it and sleeps for 800 msec and quits.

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

## Q35. Develop a Java program to create a class myThread. Call the base class constructor in this class's constructor using super and start the thread. The run method of the class starts after this. It can be observed that both main thread and created child thread are executed concurrently.

*Dec2023/Jan2024, Q.10(c), 8 marks.*

### Definition
Think of a new worker who starts the moment he is hired. The desk gives him a name, and he walks to his seat.
In Java `super(name)` sets the name and `start()` sends the thread to work.

### Points
1. `super(name)` calls `Thread(String)` and sets the name.
2. `start()` inside the constructor is allowed but not ideal.
3. In real code, start the thread after the object is ready.
4. `start()` returns at once and does not wait for `run()`.
5. `main` continues its own loop while the child runs.
6. Both loops print, so the lines get mixed.
7. That mixing proves the two threads run at the same time.
8. Both sleep for 300 ms, so they alternate almost line by line.
9. `join()` at the end keeps `main` alive until the child ends.

```java
class MyThread extends Thread {
    MyThread(String name) { super(name); start(); }
    public void run() { System.out.println(getName() + " running"); }
}
new MyThread("Child-1");
```

### Syntax
```java
class MyThread extends Thread { MyThread(String name) { super(name); start(); } public void run() { work(); } }
new MyThread("Child-1");
```

### Program (`programs/Q35/MyThreadSuper.java`)
```java
class myThread extends Thread {
    myThread(String name) {
        super(name);                    // call base class constructor
        System.out.println("child constructor finished, starting " + getName());
        start();                        // start the thread from constructor
    }
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " : " + i);
            try { Thread.sleep(300); } catch (InterruptedException e) { }
        }
        System.out.println(getName() + " finished");
    }
}
public class MyThreadSuper {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("main thread starts");
        myThread t = new myThread("Child-1");
        for (int i = 1; i <= 3; i++) {
            System.out.println("main : " + i);
            Thread.sleep(300);
        }
        t.join();
        System.out.println("main thread ends");
    }
}
```

**Output:**
```
main thread starts
child constructor finished, starting Child-1
main : 1
Child-1 : 1
main : 2
Child-1 : 2
main : 3
Child-1 : 3
Child-1 finished
main thread ends
```


### Conclusion
`super(name)` sets the name and `start()` in the constructor launches the thread.
Then main and the child run side by side.

---

## Q36. Develop a Java program to illustrate creation of threads using runnable interface (start method start each of the newly created thread. Inside the run method there is sleep() method for suspending the thread for 500 milliseconds).

*June/July 2025 Makeup, Q.10(c), 10 marks.*

### Definition
Think of one task sheet given to two workers. Each worker does the same steps and pauses in between.
In Java the sheet is a `Runnable` (a task we can hand to a thread).

### Points
1. `Task implements Runnable` and defines `run()`.
2. `new Thread(new Task("Task-1"))` wraps the task in a thread.
3. `start()` makes a new stack and calls `run()` there.
4. `Thread.sleep(500)` pauses the running thread for 500 ms.
5. `sleep()` must sit in try-catch, because `run()` cannot throw.
6. The sleep makes the two tasks take turns.
7. Both tasks print step 1 before either prints step 2.
8. `join()` makes `main` wait for both threads.
9. This design is better because `Task` can still extend a class.

```java
class Task implements Runnable {
    public void run() { System.out.println("step 1");
        try { Thread.sleep(500); } catch (InterruptedException e) { }
        System.out.println("step 2"); }
}
new Thread(new Task()).start();
```

### Syntax
```java
class Task implements Runnable { public void run() { work(); } }
new Thread(new Task()).start();
```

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

## Q37. Explain various methods of thread class in Java.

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

## Q38. Explain isAlive() and join() methods of Thread with example code snippet.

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

## Q39. Discuss the significance of thread priorities in JAVA.

*BCS306A set 11, Q.9(c), 4 marks.*

### Definition
Think of thread priority as the serious case token in a hospital. The serious case is seen first, but not always at once.
In Java the number runs from 1 to 10, and it is only a hint.

### Points
1. The constants are `MIN_PRIORITY` 1, `NORM_PRIORITY` 5, `MAX_PRIORITY` 10.
2. `setPriority(int)` changes it and `getPriority()` reads it.
3. A new thread inherits the priority of its creator.
4. The main thread has priority 5 by default.
5. A higher priority thread can take over from a lower one.
6. Priority is only a hint to the scheduler (the picker).
7. The operating system decides the real CPU share.
8. A value below 1 or above 10 throws `IllegalArgumentException`.
9. Priorities keep important work ahead of background work.
10. They never replace synchronization for correctness.

```java
Thread t = new Thread(() -> System.out.println("work"));
t.setPriority(Thread.MAX_PRIORITY);     // 10
t.start();
System.out.println(t.getPriority());
```

### Syntax
```java
threadObject.setPriority(Thread.MAX_PRIORITY);
int p = threadObject.getPriority();
```

### Program (`programs/Q39/ThreadPriorityDemo.java`)
```java
class PThread extends Thread {
    PThread(String name) { super(name); }
    public void run() {
        System.out.println(getName() + " running with priority " + getPriority());
    }
}
public class ThreadPriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("MIN = " + Thread.MIN_PRIORITY
                + ", NORM = " + Thread.NORM_PRIORITY
                + ", MAX = " + Thread.MAX_PRIORITY);
        PThread t1 = new PThread("Low");
        PThread t2 = new PThread("Normal");
        PThread t3 = new PThread("High");
        t1.setPriority(Thread.MIN_PRIORITY);      // 1
        t2.setPriority(Thread.NORM_PRIORITY);     // 5
        t3.setPriority(Thread.MAX_PRIORITY);      // 10
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("main priority " + Thread.currentThread().getPriority());
    }
}
```

**Output:**
```
MIN = 1, NORM = 5, MAX = 10
Normal running with priority 5
Low running with priority 1
High running with priority 10
main priority 5
```


### Conclusion
Priorities guide the scheduler to prefer important threads. They never replace
proper synchronization.

---

# Quick revision table

| Topic | Key line to remember | Program |
|---|---|---|
| Exception | run time error object, child of Throwable | `Q01` |
| Five keywords | try, catch, throw, throws, finally | `Q03` |
| Many catch | first match runs, specific before general | `Q06` |
| Nested try | inner fails, outer catches | `Q08`, `Q09` |
| throw vs throws | action vs declaration | `Q11` |
| finally | always runs, even after return | `Q13` |
| Built in exceptions | Arithmetic, ArrayIndex, NullPointer | `Q14` |
| Custom exception | extends Exception, `super(msg)`, throw, catch | `Q17` |
| Chained exception | `super(msg, cause)` and `getCause()` | `Q22`, `Q23` |
| Thread | one flow of control, light weight process | `Q24` |
| Two ways | extend Thread or implement Runnable | `Q25` |
| Thread model | own stack, shared heap, five states | `Q27` |
| Many threads | many `start()`, then `join()` | `Q31`, `Q32` |
| isAlive / join | check it, then wait for it | `Q38` |
| Priority | 1 to 10, hint only | `Q39` |
