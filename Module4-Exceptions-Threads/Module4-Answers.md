# JAVA (1BCS302) Module 4: Exception Handling and Threads
## Complete answer set from 8 VTU question papers

> Every question below is printed exactly as it appears in the paper. The paper
> name and question number are given under each heading. Answers follow the
> pattern **Definition -> Points -> Syntax -> Program -> Output -> Conclusion**.
> All 33 programs are in [programs/](programs/), one folder per question, and
> each one was **compiled and run with JDK 17**. The output pasted is real
> output from that run.

**Papers used:** Dec2023/Jan2024, June/July 2024, Dec2024/Jan2025,
June/July 2025, June/July 2025 Makeup, Dec2025/Jan2026, Model Set 1,
BCS306A paper set 11.

**A note on module numbers:** the printed papers put threads in "Module 5" and
packages in "Module 4". Since this set is by topic, everything on exceptions and
threads from all 8 papers is collected here. Package questions are answered in
the packages set.

---

# Part A: Exception Handling Basics

## Q1. Define Exception. Explain Exception handling mechanism provided in Java along with syntax and example.

*Dec2023/Jan2024, Q.8(a), 10 marks. Also asked as "Define exception and explain the exception handling mechanism with an example", BCS306A set 11, Q.7(b), 6 marks.*

### Definition
An **exception** is an abnormal condition that happens while the program is
running. It stops the normal flow of instructions. In Java an exception is an
**object** that is created when such a condition occurs, and that object is
thrown to the runtime system.

Example: dividing a number by zero, opening a file that does not exist, using a
null reference.

### Points
1. Errors in a program are of two kinds. **Compile time errors** are syntax
   mistakes, caught by the compiler. **Run time errors** happen while the
   program is running. Exceptions are run time errors.
2. Every exception is an object of a class. The root class is `Throwable`.
   Below it are two branches: `Exception` and `Error`.
3. `Error` means a serious problem that a normal program should not try to
   handle, for example `OutOfMemoryError`, `StackOverflowError`.
4. `Exception` is the branch we handle. Inside it, `RuntimeException` and its
   children are **unchecked**, the rest are **checked**.
5. Java handles exceptions with **five keywords**: `try`, `catch`, `throw`,
   `throws`, `finally`.
6. The risky code is kept inside `try`. If an exception occurs there, control
   jumps to a matching `catch` block. The lines after the faulty line in the
   try block are skipped.
7. `finally` runs whether an exception occurred or not. It is used for cleanup.
8. If no catch matches, the **default handler** of the JVM prints the stack
   trace and the program terminates. This is an **uncaught exception**.
9. Handling an exception lets the program continue with the next statement
   instead of dying.
10. Exception handling separates the error handling code from the normal logic,
    so the main code stays readable.

### Syntax
```java
try {
    // risky statements
} catch (ExceptionType e) {
    // handling code
} finally {
    // cleanup, always runs
}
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

### Uncaught exception (for the exam answer)
If the same division is written without try-catch, the JVM default handler
prints the following and the program stops there:
```
Exception in thread "main" java.lang.ArithmeticException: / by zero
        at ExceptionDemo.main(ExceptionDemo.java:4)
```
So the difference is simple. With a catch block the program lives on. Without
one the thread dies.

### Conclusion
Exception handling is a clean way to catch run time failures, report them and
keep the program running, using try, catch, throw, throws and finally.

---

## Q2. Discuss about exception handling in Java. Give the framework of the exception handling block. List the types of exception.

*Dec2024/Jan2025, Q.7(b), 8 marks.*

### Definition
Exception handling is the mechanism Java uses to detect a run time error,
transfer control to a handler and then continue the program in a controlled
way. The handler is a block of code written by the programmer.

### Points
1. When an error occurs, Java creates an exception object and **throws** it.
2. The runtime system looks for a `catch` block whose type matches the thrown
   object, or is a superclass of it.
3. If a match is found, the catch block runs and then execution continues after
   the try-catch.
4. If no match is found in the current method, the exception moves to the
   **caller** method. This is called **propagation**.
5. If it reaches `main` and still no handler is found, the default handler runs
   and the program ends.
6. A try block can have zero or more catch blocks and zero or one finally block.
7. Only **one** catch block runs for one exception, the first matching one.

### Framework (general form)
```
try {
    // statements that may cause an exception
}
catch (Type1 e) {
    // handler for Type1
}
catch (Type2 e) {
    // handler for Type2
}
finally {
    // optional, always executed
}
```
Flow:
```
try block
   |  no exception  ------------------> finally -> next statement
   |  exception thrown
   v
catch matching?  -- yes --> catch block --> finally -> next statement
   | no
   v
finally -> exception goes to caller
```

### Types of exception
| Type | Meaning | Examples |
|---|---|---|
| **Checked** | Compiler forces you to handle or declare it | `IOException`, `FileNotFoundException`, `SQLException`, `ClassNotFoundException`, `InterruptedException` |
| **Unchecked** | Checked only at run time, compiler does not force | `ArithmeticException`, `NullPointerException`, `ArrayIndexOutOfBoundsException`, `NumberFormatException`, `ClassCastException`, `IllegalArgumentException` |
| **Error** | Serious JVM level problem, not handled normally | `OutOfMemoryError`, `StackOverflowError`, `AssertionError` |

Checked exceptions extend `Exception` but not `RuntimeException`. Unchecked
exceptions extend `RuntimeException`. Errors extend `Error`.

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
The framework is one try, many catches, one finally, and the exception travels
up the call stack until somebody catches it.

---

## Q3. Define an exception, with syntax explain all five keywords used in exception handling.

*Dec2025/Jan2026, Q.7(c), 6 marks. Also June/July 2025, Q.7(b), 10 marks ("What is an exception? Explain the followings: (i) try (ii) catch (iii) throw (iv) throws (v) finally").*

### Definition
An exception is an abnormal event that occurs during program execution and
disturbs the normal flow. It is represented as an object of a class derived from
`Throwable`.

### Points
1. `try` holds the code that may fail. It must be followed by catch or finally.
2. `catch` receives the exception object and handles it. The parameter type
   decides which exception it can catch.
3. `throw` is used by the programmer to raise an exception on purpose. It takes
   one object: `throw new ExceptionType("message");`
4. `throws` is written in a method signature. It informs the caller that this
   method may pass some exception upward.
5. `finally` is the cleanup block. It runs in every case: normal exit, caught
   exception, uncaught exception, even a `return`.
6. `try` and `catch` go together in the method body. `throws` goes in the
   declaration. `throw` goes inside a statement.

### Syntax
```java
returnType methodName(params) throws ExceptionType {   // throws
    try {                                              // try
        if (bad) throw new ExceptionType("msg");        // throw
    } catch (ExceptionType e) {                         // catch
        // handle
    } finally {                                         // finally
        // cleanup
    }
}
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
Five keywords, five jobs: try guards, catch handles, throw raises, throws
warns, finally cleans up.

---

## Q4. Define an exception. What are the key terms used in exception handling? Explain.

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

## Q5. Define package, access protection, import packages, exception and exception types in Java.

*June/July 2025 Makeup, Q.7(a), 5 marks.*

Only the last two terms belong to this module. The package terms are answered
in the packages set.

### Definition
- **Exception**: an abnormal run time event, represented by an object of a
  class derived from `Throwable`, which interrupts the normal flow.
- **Exception types**: the categories into which all exceptions are divided.

### Points on exception types
1. **Checked exceptions**: the compiler checks them. The method must catch them
   or declare them with `throws`. Example: `IOException`, `SQLException`,
   `ClassNotFoundException`, `InterruptedException`.
2. **Unchecked exceptions**: subclasses of `RuntimeException`. The compiler
   does not force handling. Example: `ArithmeticException`,
   `NullPointerException`, `ArrayIndexOutOfBoundsException`.
3. **Errors**: problems from the JVM itself, not meant to be handled. Example:
   `OutOfMemoryError`, `StackOverflowError`.
4. Checked exceptions usually mean an outside resource failed. Unchecked ones
   usually mean a bug in the logic, like a wrong index or a null reference.

### Syntax
```java
class MyException extends Exception { }          // checked custom exception
class MyRuntimeException extends RuntimeException { }   // unchecked
```

### Conclusion
Exception types decide one thing: whether the compiler forces you to handle
the exception or not.

---

## Q6. Give the general form of an exception handling block and write a Java program to illustrate multiple catch classes.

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

## Q7. Explain the general form of an exception handling block and throws clause in Java exception handling.

*June/July 2025 Makeup, Q.8(b), 5 marks.*

### Definition
The general form is the standard layout of try, catch and finally. The **throws
clause** is the part of a method declaration that lists the exceptions the
method may send back to its caller.

### Points
1. The block is `try` followed by one or more `catch`, and an optional
   `finally`.
2. `throws` is written after the parameter list and before the body.
3. A method can list more than one exception, separated by commas.
4. `throws` does not throw anything by itself. It is only a warning to the
   caller.
5. For **checked** exceptions the throws clause is compulsory if the method does
   not handle them. For unchecked exceptions it is optional.
6. The caller must either catch the declared exception or declare it further
   up.

### Syntax
```java
try {
    // code
} catch (Type e) {
    // handler
} finally {
    // cleanup
}

returnType methodName(params) throws Type1, Type2 {
    // body
}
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
The block handles the error where it happens, and the throws clause tells the
caller what to be ready for.

---

# Part B: Nested try, throw and throws, finally

## Q8. Demonstrate the working of a nested try block with an example.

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

## Q9. Write a program to illustrate for nested try statements.

*BCS306A set 11, Q.8(a), 6 marks.*

### Definition
Same idea as above, shown with the classic example: converting command line
strings to numbers inside one try, and dividing inside a nested try.

### Points
1. The outer try does the parsing. A wrong string gives
   `NumberFormatException`.
2. The inner try does the division. A zero divisor gives
   `ArithmeticException`.
3. Both errors are reported differently, which is the point of nesting.
4. `Integer.parseInt` is the standard method that converts a string to an int
   and throws `NumberFormatException` when the text is not numeric.

### Syntax
```java
try {
    int a = Integer.parseInt(s1);
    try { int q = a / b; } catch (ArithmeticException e) { }
} catch (NumberFormatException e) { }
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
Two try blocks, two different error messages, and the program never crashes.

---

## Q10. Discuss about throw and throws features.

*BCS306A set 11, Q.7(c), 4 marks.*

### Definition
`throw` is a statement used to raise an exception object manually. `throws` is
a clause used in a method declaration to announce the exceptions that the
method may pass to its caller.

### Points
1. `throw` is followed by one object of a class that extends `Throwable`.
2. `throw` can appear anywhere inside a method body, usually inside an `if`.
3. Execution stops at the `throw` line and the nearest matching catch is
   searched.
4. You can throw a built in exception or your own exception class.
5. `throws` comes after the parameter list of a method.
6. `throws` can list many exception types, separated by commas.
7. `throws` is compulsory for checked exceptions when the method does not catch
   them. It is optional for unchecked exceptions.
8. `throws` only informs. It does not create or raise any object.

### Syntax
```java
throw new ExceptionType("message");
returnType method(params) throws Type1, Type2 { }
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
`throw` raises one exception object at run time, `throws` declares the
possibility at compile time.

---

## Q11. Compare throw and throws keyword by providing suitable example program.

*Dec2024/Jan2025, Q.8(a), 10 marks.*

### Definition
`throw` creates and sends an exception. `throws` declares which exceptions a
method may send. One works inside the body, the other sits in the signature.

### Points (comparison)
| Point | `throw` | `throws` |
|---|---|---|
| Purpose | Actually raises an exception | Declares that an exception may come |
| Position | Inside a method body or block | In the method declaration, after the parameter list |
| What follows | One exception object | One or more exception class names |
| Keyword type | Statement | Clause, part of the signature |
| Number allowed | One object per statement, many statements possible | Many classes, separated by commas |
| Who acts | Programmer forces the error | Caller is warned to handle it |
| Compile effect | Nothing on its own | Compiler enforces handling for checked exceptions |
| Object created | Yes, `new` is used | No object is created |
| Example | `throw new ArithmeticException("zero");` | `void m() throws ArithmeticException` |

### Points (extra, for 10 marks)
1. `throw` is used when a rule is broken, for example marks out of range,
   balance below minimum, wrong argument type.
2. `throws` is used when a method calls a risky method and does not want to
   handle the error itself.
3. You can use both in one method: declare `throws` and also use `throw`.
4. A method with `throws` pushes the duty of handling onto its caller. If the
   caller also does not handle it, the exception reaches `main` and the default
   handler prints the stack trace.

### Syntax
```java
throw new ExceptionType("message");          // inside body
void method() throws ExceptionType { }       // in signature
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
`throw` is the action, `throws` is the declaration. A method throws an object
and declares what it throws.

---

## Q12. Write a program that contains one method that will throw an IllegalAccessException and use proper exception handles so that the exception should be printed.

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

## Q13. Explain about the need for finally block.

*Dec2024/Jan2025, Q.8(b), 8 marks.*

### Definition
`finally` is the block placed after try and catch. It is **guaranteed to run**,
whatever happens inside the try block.

### Points (why it is needed)
1. **Resource cleanup**: files, sockets, database connections and scanners must
   be closed even when an error occurs. finally does that.
2. **No leak on exception**: if the try block jumps out on an error, the code
   after it is skipped. finally is not skipped.
3. **Runs even with return**: if the try block has `return`, the finally block
   executes before the method actually returns.
4. **Runs even without an exception**: normal completion also goes through
   finally, so the cleanup is written only once.
5. **Runs even when no catch matches**: the exception is still passed upward,
   but only after finally finishes.
6. **Single place for cleanup**: without finally you would have to repeat the
   close code in try and in catch.
7. **Cannot be skipped** except by `System.exit()` or a JVM crash.
8. `try` with only `finally` and no catch is legal, and is used when the method
   only wants to clean up and let the exception go.

### Syntax
```java
try {
    // work
} catch (Exception e) {
    // handle
} finally {
    // must run
}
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

In both calls the finally line comes before the value is returned. That proves
finally runs even when there is a `return` in try and even when catch runs.

### Conclusion
finally is the cleanup guarantee of Java. Whatever path the try block takes,
the finally block runs.

---

# Part C: Java's Built-in Exceptions

## Q14. Enlist any three java Built-in exceptions and explain.

*BCS306A set 11, Q.8(b), 6 marks.*

### Definition
Built in exceptions are the exception classes that Java already provides in
`java.lang` and other packages. They cover the common run time errors, so the
programmer does not have to create them.

### Points
1. **ArithmeticException**: thrown when an arithmetic rule is broken, mainly
   integer division by zero. It is unchecked.
2. **ArrayIndexOutOfBoundsException**: thrown when an array is accessed with an
   index below 0 or above length minus 1. It is unchecked.
3. **NullPointerException**: thrown when a method or field is used through a
   null reference. It is unchecked.
4. **NumberFormatException**: thrown by `Integer.parseInt` and similar methods
   when the string is not a valid number.
5. **ClassCastException**: thrown when an object is cast to a type it does not
   belong to.
6. All the above extend `RuntimeException`, so the compiler does not force
   handling. They are still catchable.
7. `java.lang` is imported automatically, so these class names are available
   without any import statement.

### Syntax
```java
try { risky(); } catch (ArithmeticException e) { }
try { risky(); } catch (ArrayIndexOutOfBoundsException e) { }
try { risky(); } catch (NullPointerException e) { }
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
Java already has a ready made exception for every common mistake, so we only
create our own when the error is specific to our application.

---

## Q15. Explain Null Pointer Exception and Arithmetic Exception with an example.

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

## Q16. Explain the following terms with respect to packages (i) Built-in Exceptions (ii) Access protection for packages

*June/July 2025, Q.8(b), 10 marks.*

Part (i) is answered here. Part (ii), access protection, belongs to the
packages set.

### Definition
Built in exceptions are the ready made exception classes supplied by the Java
class library. They are grouped inside `java.lang` and the other standard
packages.

### Points
1. `java.lang` is imported automatically into every program, so its exception
   classes need no import.
2. The most general class is `Throwable`. Under it are `Exception` and `Error`.
3. Most built in exceptions used in daily code are children of
   `RuntimeException`, which is under `Exception`.
4. **Unchecked (RuntimeException) list**: `ArithmeticException`,
   `ArrayIndexOutOfBoundsException`, `ArrayStoreException`,
   `ClassCastException`, `IllegalArgumentException`,
   `IllegalMonitorStateException`, `NegativeArraySizeException`,
   `NullPointerException`, `NumberFormatException`, `SecurityException`,
   `StringIndexOutOfBoundsException`, `UnsupportedOperationException`.
5. **Checked list in java.lang**: `ClassNotFoundException`,
   `CloneNotSupportedException`, `IllegalAccessException`,
   `InstantiationException`, `InterruptedException`, `NoSuchFieldException`,
   `NoSuchMethodException`.
6. Other packages add their own, for example `java.io.IOException` and
   `java.io.FileNotFoundException`, `java.sql.SQLException`.
7. Built in exceptions carry a message. Printing the object prints the class
   name and the message.

### Syntax
```java
try { ... } catch (ArithmeticException e) { ... }   // no import needed
import java.io.IOException;                         // other packages need import
```

### Conclusion
Knowing the built in exception list saves work, because most common failures
already have a standard class to catch.

---

# Part D: Creating Your Own Exception Subclasses

## Q17. How do you create your own exception class? Explain with a program.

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

## Q18. Build a Java program for a banking application to throw an exception, where a person tries to withdraw the amount even though he/she has lesser than minimum balance (Create a custom exception)

*Dec2023/Jan2024, Q.7(b), 10 marks.*

### Definition
The bank keeps a minimum balance rule. When a withdrawal would break that rule,
the program raises a custom checked exception instead of silently allowing the
transaction.

### Points
1. The custom class `MinimumBalanceException` extends `Exception`, so it is
   checked and must be handled.
2. `Account` keeps `balance` private and `MIN` as a constant.
3. `withdraw()` first checks whether balance minus amount is below the minimum.
4. If yes, it throws the exception with a clear message.
5. If no, it updates the balance and prints the receipt line.
6. The caller uses try-catch, so one failed transaction does not stop the
   application.
7. This is better than returning an error code, because the error cannot be
   ignored by mistake.
8. Encapsulation is kept: the balance can only change through `withdraw()`.

### Syntax
```java
class MinimumBalanceException extends Exception {
    MinimumBalanceException(String msg) { super(msg); }
}
void withdraw(int amount) throws MinimumBalanceException {
    if (balance - amount < MIN) throw new MinimumBalanceException("...");
}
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
The custom exception protects the minimum balance rule and still lets the
program continue normally after refusing the transaction.

---

## Q19. Write a custom exception in Java called "less marks" and raise this exception when marks entered by valuator in the range [30-34]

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

## Q20. Develop a Java program to create custom exception for Negative odd numbers.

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

## Q21. Develop a Java program to raise a custom exception for division by zero using try, catch, throw and finally.

*Dec2024/Jan2025, Q.7(c), 8 marks. Also June/July 2025 Makeup, Q.8(c), 10 marks.*

### Definition
Here the programmer does not depend on the JVM's `ArithmeticException`.
Instead the code checks the divisor itself and throws a custom
`DivideByZeroException`. All four keywords are used in one program.

### Points
1. `DivideByZeroException` extends `Exception`, so it is checked.
2. `divide()` checks `b == 0` before dividing and uses `throw` to raise the
   custom object.
3. The header declares `throws DivideByZeroException`, so the caller is warned.
4. `main` wraps the call in `try` and handles it in `catch`.
5. `finally` prints a line for every attempt, successful or not.
6. This shows the full flow: check, throw, declare, catch, clean up.
7. The same logic works for any business rule, not only division.

### Syntax
```java
static int divide(int a, int b) throws DivideByZeroException {
    if (b == 0) throw new DivideByZeroException("...");
    return a / b;
}
try { divide(a, b); } catch (DivideByZeroException e) { } finally { }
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
try, catch, throw, throws and finally all appear in one small program, and the
finally line proves the cleanup runs on both paths.

---

# Part E: Chained Exceptions

## Q22. Discuss about chained exceptions.

*Dec2024/Jan2025, Q.8(c), 8 marks.*

### Definition
A **chained exception** is an exception that keeps a second exception as its
cause. It is used when one error leads to another, and we want to keep the
original reason instead of losing it.

### Points
1. When a low level error happens, the high level code often wants to report a
   different, more meaningful error.
2. If the low level exception is simply replaced, the real reason is lost. That
   makes debugging hard.
3. Chaining keeps both. The new exception carries the old one inside it.
4. Java supports this in the `Throwable` class with two things: a constructor
   that takes a cause, and the methods `initCause()` and `getCause()`.
5. The constructors are:
   `Throwable(Throwable cause)`,
   `Throwable(String message, Throwable cause)`.
6. `initCause(Throwable)` sets the cause later, and can be called only once.
7. `getCause()` returns the stored cause, or `null` if there is none.
8. The cause can itself have a cause, which makes a chain of any length.
9. Printing the stack trace shows the chain with "Caused by:" lines, so the
   full story is visible.
10. Custom exceptions should also provide a `(String, Throwable)` constructor so
    they can be chained.

### Syntax
```java
try {
    // low level work
} catch (LowException e) {
    throw new HighException("high level message", e);   // chain
}
Throwable cause = e.getCause();
e.initCause(otherException);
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
Chaining means "this failed because that failed", and `getCause()` lets the
handler walk back to the root reason.

---

## Q23. What is chained exception? Give an example that illustrates the mechanics of handling chained exceptions.

*BCS306A set 11, Q.8(c), 8 marks. Also Dec2025/Jan2026, Q.7(b), 7 marks ("With sample code, explain chained exception").*

### Definition
A chained exception is an exception that stores another exception as its cause,
so the original failure is not lost when a new one is thrown.

### Points (mechanics, step by step)
1. A low level method fails and throws its own exception, for example
   `ArithmeticException`.
2. The middle layer catches it and throws a new exception, passing the old
   object as the second constructor argument.
3. The constructor calls `super(message, cause)`, which stores the cause inside
   the `Throwable`.
4. The top layer catches the outer exception.
5. `getCause()` returns the middle exception. Calling `getCause()` again returns
   the root exception.
6. `printStackTrace()` prints the whole chain with "Caused by:" sections.
7. This gives layered applications clean error messages plus full technical
   detail.

### Syntax
```java
class HighException extends Exception {
    HighException(String msg, Throwable cause) { super(msg, cause); }
}
throw new HighException("what failed", lowLevelException);
Throwable c = e.getCause();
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

The chain is three levels deep. Service wraps Database, Database wraps
Arithmetic, and `getCause()` walks the chain back to the real reason.

### Conclusion
Chaining keeps the business friendly message on top and the technical truth
underneath, and `getCause()` is the tool that reads it.

---

# Part F: The Java Thread Model and Creating Threads

## Q24. Define a thread. Also discuss the different ways of creating a thread.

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

## Q25. Explain the two ways in which Java threads can be instantiated. Support your explanation with a sample program.

*Dec2024/Jan2025, Q.9(b), 10 marks.*

### Definition
Instantiating a thread means creating a `Thread` object and starting it. Java
allows this through the `Thread` class or through the `Runnable` interface.

### Points (way 1: extends Thread)
1. Declare a class that extends `java.lang.Thread`.
2. Override the `run()` method with the work of the thread.
3. Create an object of that class. The object **is** a thread object.
4. Call `start()` on it. The JVM then calls `run()` in a new stack.
5. This way is simple, but the class cannot extend any other class, because Java
   allows only one superclass.

### Points (way 2: implements Runnable)
1. Declare a class that implements `Runnable` and write `run()`.
2. Create an object of that class. It is only a task, not a thread.
3. Wrap it: `Thread t = new Thread(runnableObject);`
4. Call `t.start()`.
5. This way is preferred when the class must extend some other class, and it
   separates the task from the thread machinery.
6. `Runnable` is a functional interface with only `run()`, so a lambda can be
   used: `new Thread(() -> { ... })`.

### Syntax
```java
class A extends Thread { public void run() { } }        // way 1
new A().start();

class B implements Runnable { public void run() { } }   // way 2
new Thread(new B()).start();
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
Extending Thread gives you a thread object directly, implementing Runnable
gives you a task that a Thread object runs. Both end with `start()`.

---

## Q26. Explain the different methods of creating threads in Java.

*June/July 2025 Makeup, Q.9(b), 5 marks.*

### Definition
Java offers two standard ways to create a thread, and a third short form using
an anonymous class or a lambda expression.

### Points
1. **By extending `Thread`**: override `run()`, create the object, call
   `start()`. Simple but blocks inheritance.
2. **By implementing `Runnable`**: write `run()` in a class, pass the object to
   `new Thread(obj)`, call `start()`. Preferred in practice.
3. **By anonymous class**: `new Thread() { public void run() { ... } }.start();`
   No separate class file is needed.
4. **By lambda**: `new Thread(() -> System.out.println("hi")).start();` This
   works because `Runnable` has a single abstract method.
5. **By `ExecutorService`**: `Executors.newFixedThreadPool(3)` and `submit()`
   for real applications, where threads are reused instead of created fresh.
6. In every case `run()` holds the code and `start()` launches the thread.

### Syntax
```java
new Thread(new MyTask()).start();
new Thread(() -> { /* work */ }).start();
```

### Code snippets (all four styles)
```java
// 1. extends Thread
class A extends Thread { public void run() { System.out.println("A"); } }
new A().start();

// 2. implements Runnable
class B implements Runnable { public void run() { System.out.println("B"); } }
new Thread(new B()).start();

// 3. anonymous class
new Thread() { public void run() { System.out.println("C"); } }.start();

// 4. lambda, Runnable has only one method
new Thread(() -> System.out.println("D")).start();
```
The two standard ways are shown running together in the program for
question 25 and question 28.

### Conclusion
The two textbook methods are Thread and Runnable. The lambda and executor forms
are shortcuts built on the same Runnable idea.

---

## Q27. Define Thread. With diagram explain the java thread model.

*Dec2025/Jan2026, Q.9(a), 7 marks.*

### Definition
A thread is a single sequential flow of control within a program. The Java
thread model says that a program can have many such flows, each with its own
stack, all sharing one heap.

### Points (the model)
1. When a Java program starts, the JVM creates the **main thread** and calls
   `main()` inside it.
2. The main thread can create child threads. Each child gets its own stack and
   program counter.
3. All threads share the same heap, so objects are common. This is why thread
   communication is cheap and also why synchronization is needed.
4. The **thread scheduler** decides which runnable thread gets the CPU. On a
   single core it switches quickly, giving the effect of parallel work.
5. Java threads are **preemptive**. A higher priority thread can take over from
   a lower priority one.
6. Every thread has a priority from 1 to 10, default 5.
7. A thread has a name, an id and a state. `getState()` returns a
   `Thread.State` value.
8. Java does not guarantee the order in which threads run. The programmer must
   use `join()` or synchronization to control the order.

### The five states (diagram)
```
              start()                 scheduler                run() returns
   NEW  ------------------->  RUNNABLE  ---------->  RUNNING  ----------->  TERMINATED
                                ^   ^                    |
                                |   |  yield() /         |
                                |   |  time slice over   |
                                |   +--------------------+
                                |
                                |  sleep(), wait(), join(),
                                |  I/O wait, lock wait
                                |
                            BLOCKED / WAITING / TIMED_WAITING
                       (returns to RUNNABLE when the wait is over)
```

| State | Meaning |
|---|---|
| `NEW` | object created, `start()` not called yet |
| `RUNNABLE` | ready to run, waiting for the CPU |
| `RUNNING` | actually executing on the CPU |
| `BLOCKED` / `WAITING` / `TIMED_WAITING` | waiting for a lock, for `notify()`, or for a timeout |
| `TERMINATED` | `run()` finished, thread is dead |

### Syntax
```java
Thread t = Thread.currentThread();     // get the main thread
t.getName();  t.getPriority();  t.getState();
t.setName("MyThread");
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

`Thread[main,5,main]` means name, priority, group. The three state prints show
the child moving NEW to RUNNABLE to TERMINATED.

### Conclusion
The Java thread model is many flows of control, one shared heap, one scheduler,
and a life cycle of five states.

---

## Q28. What is multithreading? List and explain the methods to implement multithreading.

*June/July 2025, Q.9(a), 10 marks.*

### Definition
**Multithreading** is the ability of a program to run two or more threads at
the same time. Each thread does a separate job, and all of them share the same
memory of the program.

### Points
1. It is a form of multitasking. Process based multitasking runs several
   programs, thread based multitasking runs several threads of one program.
2. Threads are light weight. Context switching between them is cheap because
   they share one address space.
3. On a single CPU the threads share time, which looks like parallel work. On a
   multi core CPU they really run in parallel.
4. The main uses are: keeping the UI responsive, doing background work, servers
   handling many clients, and games with animation.
5. Java supports multithreading in the language itself, through
   `java.lang.Thread` and `java.lang.Runnable`.

### Methods to implement multithreading
1. **Extending the Thread class**
   - Write `class MyThread extends Thread`.
   - Override `public void run()`.
   - Create the object and call `start()`.
   - Advantage: short and direct. Disadvantage: no other class can be extended.
2. **Implementing the Runnable interface**
   - Write `class MyTask implements Runnable` with `run()`.
   - Create `Thread t = new Thread(new MyTask())`.
   - Call `t.start()`.
   - Advantage: the class can still extend another class, and task is separate
     from thread. This is the recommended way.
3. **Using an anonymous class or lambda** (short form of Runnable)
   - `new Thread(() -> work()).start();`
4. **Using `ExecutorService`** (thread pool)
   - `ExecutorService pool = Executors.newFixedThreadPool(3);`
   - `pool.submit(task);` reuses threads instead of creating new ones.

### Syntax
```java
class MyThread extends Thread { public void run() { } }
new MyThread().start();

class MyTask implements Runnable { public void run() { } }
new Thread(new MyTask()).start();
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

The two lines may swap places on another run, since the two threads are
independent.

### Conclusion
Multithreading means many flows of control in one program, and Java implements
it through Thread, Runnable, lambdas and thread pools.

---

## Q29. List and explain benefits of multi-threading.

*June/July 2025, Q.10(a), 10 marks.*

### Definition
Multithreading lets one program do several jobs at the same time by running
several threads inside it.

### Points (benefits)
1. **Better CPU use**: when one thread waits for I/O, the CPU runs another
   thread. Idle time is reduced.
2. **Responsiveness**: in a GUI, a long job runs in a background thread and the
   window still reacts to clicks.
3. **Parallel work on multicore**: threads are distributed across cores, so the
   total work finishes faster.
4. **Cheap context switch**: threads share one address space, so switching is
   much cheaper than switching processes.
5. **Easy sharing of data**: threads share the heap, so no special IPC
   mechanism is needed to pass data.
6. **Lower memory cost**: a thread needs only a stack, not a whole new process
   image. Thousands of threads are possible.
7. **Better structure**: a program can be split into independent tasks, each
   with its own thread, which is easier to design than one big loop.
8. **Server handling**: a server can give each client its own thread, so many
   clients are served at once.
9. **Faster startup than processes**: creating a thread is quicker than creating
   a process.
10. **Natural fit for Java**: the language and library support it directly, with
    `Thread`, `Runnable`, executors and concurrent collections.

### Syntax
```java
Thread t = new Thread(() -> doBackgroundWork());
t.start();        // UI thread stays free
```

### Conclusion
The benefits come down to three things: better CPU use, faster response, and
cheaper sharing of data.

---

## Q30. Define multi-threaded programming, thread priorities, synchronization, messaging and the main thread in Java.

*June/July 2025 Makeup, Q.9(a), 5 marks.*

The first, second and fifth terms belong to this module and are answered
below. Synchronization and messaging are covered in the synchronization
section of the syllabus.

### Definition
- **Multi-threaded programming**: writing a program as several threads that run
  concurrently and share the same memory, so that work happens in parallel.
- **Thread priority**: a number from 1 to 10 that hints the scheduler about how
  important a thread is.
- **Main thread**: the first thread of every Java program, created by the JVM,
  which executes `main()` and from which all other threads are created.

### Points
1. Priorities are constants in `Thread`: `MIN_PRIORITY` is 1, `NORM_PRIORITY` is
   5, `MAX_PRIORITY` is 10.
2. A new thread inherits the priority of the thread that created it.
3. `setPriority(int)` sets it, `getPriority()` reads it.
4. A higher priority thread is preferred by the scheduler and can preempt a
   lower priority one. Priority is a hint, not a guarantee.
5. Setting a value outside 1 to 10 throws `IllegalArgumentException`.
6. The main thread is important because it creates the child threads, and it is
   usually the last to finish because it does the shutdown work.
7. `Thread.currentThread()` gives a reference to the main thread, and then its
   name, priority and state can be changed like any other thread.

### Syntax
```java
Thread t = Thread.currentThread();     // main thread
t.setPriority(Thread.MAX_PRIORITY);
t.setName("MainThread");
```

### Conclusion
These definitions are short: many threads in one program, a 1 to 10 priority
hint, and a main thread that starts everything.

---

# Part G: Creating Multiple Threads

## Q31. Define Multithreading, write a program to create multiple threads in java.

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

## Q32. Write a program to create multiple threads in JAVA.

*BCS306A set 11, Q.9(a), 10 marks. Also Dec2024/Jan2025, Q.9(a), 10 marks ("Define thread. Demonstrate creation of multiple threads with a program").*

### Definition
Creating multiple threads means making more than one `Thread` object and
starting each one, so that several flows of control run at the same time.

### Points
1. A class extending `Thread` can take the thread name through `super(name)`.
2. `getName()` returns that name, which makes the output easy to follow.
3. Each object has its own copy of the loop counter, because each thread has its
   own stack.
4. `start()` is called once per object. Calling `start()` twice on the same
   object throws `IllegalThreadStateException`.
5. `sleep()` inside `run()` must be wrapped in try-catch for
   `InterruptedException`, because `run()` cannot declare `throws`.
6. `join()` is used so that main waits and the final line prints last.
7. Threads share static data. Instance data belongs to the individual object.

### Syntax
```java
class Worker extends Thread {
    Worker(String name) { super(name); }
    public void run() { }
}
new Worker("One").start();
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

The first six lines change order on every run. Only the last line is fixed,
because of the three join calls.

### Conclusion
Three named threads run together, and the join calls make sure main prints its
last line only after all children are done.

---

## Q33. Write a Java program to create 4 threads and each thread when run, will sleep for 500 milliseconds and print its name before "Before Quitting".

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

## Q34. Write a Java program to create 4 Thread and each Thread generates random number and prints it and sleeps for 800 msec and quits.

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

## Q35. Develop a Java program to create a class myThread. Call the base class constructor in this class's constructor using super and start the thread. The run method of the class starts after this. It can be observed that both main thread and created child thread are executed concurrently.

*Dec2023/Jan2024, Q.10(c), 8 marks.*

### Definition
`myThread` extends `Thread`. Its constructor calls `super(name)` to pass the
name to the base class, then calls `start()`. After that `run()` begins, and it
runs at the same time as `main`.

### Points
1. `super(name)` calls `Thread(String)` and sets the thread name.
2. `start()` inside the constructor is allowed, though in real code it is safer
   to start from outside after the object is fully built.
3. `start()` returns immediately. It does not wait for `run()` to finish.
4. Main continues with its own loop while the child runs its loop.
5. Both loops print, and the lines get mixed, which is the proof of concurrency.
6. Both sleep for 300 ms, so they alternate almost line by line.
7. `join()` at the end keeps main alive until the child finishes.

### Syntax
```java
class myThread extends Thread {
    myThread(String name) {
        super(name);   // base class constructor
        start();       // launch the thread
    }
    public void run() { }
}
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

The lines alternate between main and Child-1. That is the concurrent execution
the question asks us to observe.

### Conclusion
`super(name)` sets the name, `start()` in the constructor launches the thread,
and main and child then run side by side.

---

## Q36. Develop a Java program to illustrate creation of threads using runnable interface (start method start each of the newly created thread. Inside the run method there is sleep() method for suspending the thread for 500 milliseconds).

*June/July 2025 Makeup, Q.10(c), 10 marks.*

### Definition
Here the task is written in a class that implements `Runnable`. Two `Thread`
objects are created around that task, and `start()` is called on each. Inside
`run()`, `sleep(500)` suspends the thread.

### Points
1. `Task implements Runnable` and defines `run()`.
2. `new Thread(new Task("Task-1"))` wraps the task in a thread.
3. `start()` creates the new stack and calls `run()` there.
4. `Thread.sleep(500)` pauses the running thread for 500 ms.
5. `sleep()` must be in try-catch because `run()` cannot declare `throws`.
6. The sleep makes the two tasks interleave, so both print step 1 before either
   prints step 2.
7. `join()` makes main wait for both threads.
8. This design is preferred over extending Thread because `Task` can still
   extend another class.

### Syntax
```java
class Task implements Runnable {
    public void run() {
        try { Thread.sleep(500); } catch (InterruptedException e) { }
    }
}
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

Both tasks print step 1 first, then both wake up after 500 ms and print step 2.
That is the effect of the sleep call.

### Conclusion
Runnable plus `new Thread(task)` plus `start()` plus `sleep(500)` gives two
threads that suspend and resume independently.

---

# Part H: Thread Methods, isAlive(), join() and Priorities

## Q37. Explain various methods of thread class in Java.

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

## Q38. Explain isAlive() and join() methods of Thread with example code snippet.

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

## Q39. Discuss the significance of thread priorities in JAVA.

*BCS306A set 11, Q.9(c), 4 marks.*

### Definition
Thread priority is an integer from 1 to 10 that tells the thread scheduler how
important a thread is compared with others. Higher priority threads are
preferred for CPU time.

### Points
1. The constants are `Thread.MIN_PRIORITY` (1), `Thread.NORM_PRIORITY` (5) and
   `Thread.MAX_PRIORITY` (10).
2. `setPriority(int)` changes the priority and `getPriority()` reads it.
3. A new thread inherits the priority of the thread that created it. Main has
   priority 5 by default.
4. When a higher priority thread becomes ready, it can preempt a lower priority
   running thread.
5. Priority is only a **hint**. The actual CPU share depends on the operating
   system, so a high priority thread is not guaranteed to run first.
6. A value below 1 or above 10 causes `IllegalArgumentException`.
7. Priorities are useful to keep important work, like a UI refresh or a control
   loop, ahead of background work.
8. They are not a substitute for synchronization. Correctness must not depend on
   priorities.

### Syntax
```java
t.setPriority(Thread.MAX_PRIORITY);   // 10
int p = t.getPriority();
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

Notice that the High thread did not print first even though its priority is 10.
That is the practical lesson: priority is a suggestion to the scheduler, not an
order.

### Conclusion
Priorities guide the scheduler to prefer important threads, but they never
replace proper synchronization.

---

# Quick revision table

| Topic | Key line to remember | Program |
|---|---|---|
| Exception | run time error object, child of Throwable | `Q01` |
| Five keywords | try, catch, throw, throws, finally | `Q03` |
| Multiple catch | first matching block runs, specific before general | `Q06` |
| Nested try | inner fails, outer catches | `Q08`, `Q09` |
| throw vs throws | action vs declaration | `Q11` |
| finally | always runs, even after return | `Q13` |
| Built in exceptions | Arithmetic, ArrayIndex, NullPointer, NumberFormat, ClassCast | `Q14` |
| Custom exception | extends Exception, `super(msg)`, throw, catch | `Q17` |
| Chained exception | `super(msg, cause)` and `getCause()` | `Q22`, `Q23` |
| Thread | one flow of control, light weight process | `Q24` |
| Two ways | extend Thread or implement Runnable | `Q25` |
| Thread model | own stack, shared heap, five states | `Q27` |
| Multiple threads | many `start()`, then `join()` | `Q31`, `Q32` |
| isAlive / join | check it, then wait for it | `Q38` |
| Priority | 1 to 10, hint only | `Q39` |
