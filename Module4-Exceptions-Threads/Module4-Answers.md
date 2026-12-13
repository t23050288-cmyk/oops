# JAVA (1BCS302) Module 4: Exception Handling and Threads
## Memorization notes for 8 VTU question papers

> Every heading below is the question exactly as printed in the paper. The paper
> name and the question number sit in the italic line under it. Each answer has
> the same six parts: **Definition, Remember, Points, Syntax, Example, Exam tip**.
> Learn the Remember line first, then the points, then the small code block.
> All 33 programs are in [programs/](programs/), one folder per question.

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
An exception is a sudden error while the program runs.
It breaks the normal flow of the code.
Like a flat tyre on a trip: the car stops and someone must fix it.

### Remember
**T-C-F-T** = Try, Catch, Finally, Throw.

### Points
1. **Error kinds** = compile time and run time.
2. **Compile time** = spelling mistakes found by the compiler (the Java translator).
3. **Run time** = problems that appear while the program runs.
4. **Exception** = the run time error object. Java makes it.
5. **Object** = a live copy of a class.
6. **Throwable** = the parent of all error classes.
7. **Two children** = `Exception` and `Error`.
8. **Error** = a very bad JVM (Java machine) problem, like `OutOfMemoryError`.
9. **Exception branch** = the part our code handles.
10. **Five keywords** = try, catch, throw, throws, finally.

### Syntax
```java
try { riskyCode(); } catch (ExceptionType e) { handleError(e); } finally { cleanup(); }
```

### Example
```java
try {
    int r = 10 / 0;                 // risky line
} catch (ArithmeticException e) {
    System.out.println("Caught " + e);
}
```

### Exam tip
Write the word exception, its two kinds and the five keywords first. 8 minutes.

---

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
Exception handling catches an error and lets the program carry on.
The error object goes to a matching handler.
Like a hospital emergency ward: the patient is seen by one doctor.

### Remember
**O-S-M-R-P** = Object, Search, Match, Run, Propagate.

### Points
1. **Object first** = the error makes an exception object.
2. **Throw** = Java sends that object out.
3. **Search** = the runtime (the running Java system) looks for a catch.
4. **Match** = the type must be the same class or a parent.
5. **Run** = that catch block runs one time.
6. **Carry on** = the program continues after the catch.
7. **Propagate** = no match means the error climbs to the caller.
8. **Main** = if `main` fails, the program stops.
9. **Many catch** = one try can have many catch blocks.
10. **First only** = only the first matching catch runs.

### Syntax
```java
try { statements; } catch (Type1 e) { handler1; } catch (Type2 e) { handler2; } finally { cleanup; }
```

### Example
```java
try {
    int n = Integer.parseInt("12a");
} catch (NumberFormatException e) {
    System.out.println("Not a number");
}
```

### Exam tip
Write the try-catch-finally framework first, then the type table. 7 minutes.

---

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

## Q5. Exception and exception types in Java (package and access protection part: see Module 3, Q23 and Q25)

*June/July 2025 Makeup, Q.7(a), 5 marks.*

### Definition
An exception is a sudden error while the program runs.
Every exception type belongs to one of three baskets.
Like three hospital wards: general, serious and emergency.

Package and access protection are answered in Module 3 (Q23 and Q25).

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

## Q6. Give the general form of an exception handling block and write a Java program to illustrate multiple catch classes.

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
## Q8. Demonstrate the working of a nested try block with an example.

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
This program checks two things in turn, the text and the division.
Each check has its own guard.
Like two gates in a row: each gate has its own watchman.

### Remember
**P-D-M** = Parse, Divide, Message.

### Points
1. **Outer try** = it does the text to number work.
2. **Bad text** = a wrong string gives `NumberFormatException`.
3. **Inner try** = it does the division.
4. **Zero divisor** = it gives `ArithmeticException`.
5. **parseInt** = `Integer.parseInt` turns text into a number.
6. **Two guards** = two try blocks give two messages.
7. **No crash** = a bad input never stops the program.

### Syntax
```java
try { int n = Integer.parseInt(text); try { int r = a / n; } catch (ArithmeticException e) { } } catch (NumberFormatException e) { }
```

### Example
```java
try {
    int n = Integer.parseInt("10");
    try { System.out.println(100 / n); } catch (ArithmeticException e) { }
} catch (NumberFormatException e) {
    System.out.println("bad number");
}
```

### Exam tip
Write the two guards first, then the five line snippet. 6 minutes.

---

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
`throw` raises an error on purpose. `throws` only warns the caller.
One acts inside the body, the other sits in the header.
Like a fire alarm (throw) and a fire notice on the door (throws).

### Remember
**O-B-S-N** = Object, Body, Stop, Nearest. **H-M-C-I** = Header, Many, Compulsory, Inform.

### Points
1. **throw object** = it is followed by one `Throwable` object.
2. **Anywhere** = it can sit anywhere inside the method body.
3. **Stop** = the work stops at the `throw` line.
4. **Nearest** = Java looks for the nearest matching catch.
5. **Types** = we can throw built in or custom exceptions.
6. **throws place** = after the parameter list of the method.
7. **Many** = it can list several types, separated by commas.
8. **Compulsory** = checked errors we do not catch must be declared.
9. **Inform only** = `throws` never raises an object.

### Syntax
```java
void method() throws ExceptionType { throw new ExceptionType("message"); }
```

### Example
```java
static void check(int age) throws IllegalArgumentException {
    if (age < 18) throw new IllegalArgumentException("too young");
}
try { check(15); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

### Exam tip
Write the two words and their places first, then the table. 4 minutes.

---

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
`throw` raises one error object. `throws` declares possible errors.
`throw` works at run time, `throws` sits in the header.
Like pulling the fire alarm (throw) and the fire notice (throws).

### Remember
**P-P-F-T** = Purpose, Position, Followed by, Type.

### Points
1. **Purpose** = `throw` raises, `throws` declares.
2. **Position** = `throw` in the body, `throws` in the header.
3. **Followed by** = `throw` one object, `throws` class names.
4. **Kind** = `throw` is a statement, `throws` is a clause.
5. **Count** = one object per `throw`, many classes per `throws`.
6. **new** = `throw` uses `new`, `throws` creates nothing.
7. **Compile effect** = `throws` forces handling of checked types.
8. **Duty** = `throws` pushes the handling work to the caller.

### Syntax
```java
void m() throws IOException { throw new IOException("msg"); }
```

### Example
```java
static void show() throws ArithmeticException {
    throw new ArithmeticException("bad value");
}
try { show(); } catch (ArithmeticException e) { System.out.println(e); }
```

### Exam tip
Draw a two column table first, then one example. 8 minutes.

---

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
`finally` holds the cleanup code that must always run.
It runs after success, after an error and after a return.
Like switching off the lights before you leave the room.

### Remember
**C-S-R-O** = Cleanup, Skip, Return, Once.

### Points
1. **Cleanup** = files, sockets (network links) and connections must close.
2. **Skip risk** = an error skips the lines after the bad line.
3. **No skip** = `finally` still runs in that case.
4. **Return** = `finally` runs before the method returns.
5. **Normal end** = it also runs when all lines succeed.
6. **Once** = the cleanup code is written in one place.
7. **No match** = it runs before the error goes up.
8. **Only escape** = `System.exit()` or a JVM crash can skip it.
9. **Legal form** = a try with only `finally` is allowed.

### Syntax
```java
try { risky(); } finally { cleanup(); }
```

### Example
```java
try {
    System.out.println(10 / 0);
} finally {
    System.out.println("cleanup runs");
}
```

### Exam tip
Write the four situations first, then the return rule. 8 minutes.

---

# Part C: Java's Built-in Exceptions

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
Built in exceptions are ready made error classes in Java.
We only use them, we never write them.
Like ready made medicines in a first aid box.

### Remember
**A-A-N-N-C** = Arithmetic, ArrayIndex, NullPointer, NumberFormat, ClassCast.

### Points
1. **ArithmeticException** = whole number division by zero. Unchecked.
2. **ArrayIndexOutOfBoundsException** = an index below 0 or too big.
3. **NullPointerException** = a method or field used through null.
4. **NumberFormatException** = a string that is not a number.
5. **ClassCastException** = an object cast to a wrong type.
6. **Parent** = all five extend `RuntimeException`.
7. **No force** = the compiler does not make us handle them.
8. **No import** = they sit in `java.lang`, which is auto imported.
9. **Catch** = a try-catch can still handle them.

### Syntax
```java
try { risky(); } catch (ArithmeticException e) { System.out.println(e); }
```

### Example
```java
try {
    int[] a = {1, 2};
    System.out.println(a[5]);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("bad index");
}
```

### Exam tip
Write three names and one line each first. 6 minutes.

---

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
## Q16. Built-in exceptions (part i; access protection for packages, part ii: see Module 3, Q22)

*June/July 2025, Q.8(b), 10 marks.*

### Definition
Built in exceptions sit in packages (folders that group classes).
Most of them live in `java.lang`.
Like books already on the library shelf, sorted by subject.

Part (i) is answered here. Part (ii), access protection, is answered in Module 3 (Q22).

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

## Q17. How do you create your own exception class? Explain with a program.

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
This bank program refuses a withdrawal that breaks the minimum balance rule.
The refusal is a custom exception with a clear message.
Like a shop rule: do not sell below cost.

### Remember
**E-B-C-T-C** = Extend, Balance, Check, Throw, Catch.

### Points
1. **Class** = `MinimumBalanceException extends Exception`, so it is checked.
2. **Fields** = `Account` keeps `balance` private and a fixed `MIN`.
3. **Check** = `withdraw()` tests balance minus amount against the minimum.
4. **Throw** = if the result is too low, it throws the error.
5. **Message** = the message states the shortfall clearly.
6. **Success** = otherwise it updates the balance and prints a line.
7. **Caller** = try-catch keeps the app alive after a failure.
8. **Better** = an error code can be ignored, an exception cannot.
9. **Safety** = balance changes only through `withdraw()`.

### Syntax
```java
if (balance - amount < MIN) throw new MinimumBalanceException("short of minimum");
```

### Example
```java
void withdraw(double amt) throws MinimumBalanceException {
    if (balance - amt < MIN)
        throw new MinimumBalanceException("below minimum");
    balance = balance - amt;
}
```

### Exam tip
Write the exception class first, then withdraw and the caller. 8 minutes.

---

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
## Q22. Discuss about chained exceptions.

*Dec2024/Jan2025, Q.8(c), 8 marks.*

### Definition
A chained exception keeps the original error inside the new one.
The new error says what failed, the old one says why.
Like a note that points to another note with the real reason.

### Remember
**C-I-G-P** = Cause, initCause, getCause, printStackTrace.

### Points
1. **Problem** = low level code fails with a technical error.
2. **Need** = high level code wants a clearer message.
3. **Loss** = dropping the old error loses the real reason.
4. **Chain** = chaining keeps both errors in one object.
5. **Constructor** = `Throwable` can take a cause.
6. **initCause** = it sets the cause later, and only once.
7. **getCause** = it returns the stored cause, or `null`.
8. **Depth** = the cause can have its own cause.
9. **Print** = `printStackTrace()` shows "Caused by:" lines.
10. **Custom** = custom exceptions should take `(String, Throwable)`.

### Syntax
```java
throw new MyException("high level failed", lowLevelException);
```

### Example
```java
try {
    Integer.parseInt("abc");
} catch (NumberFormatException e) {
    throw new RuntimeException("load failed", e);   // e is the cause
}
```

### Exam tip
Write the two line reason first, then the constructor form. 8 minutes.

---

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
A chained exception passes the real error up with a friendly one.
Each layer adds its own message and keeps the old object.
Like a parcel with a label inside a label.

### Remember
**L-M-T-R** = Low, Middle, Top, Root.

### Points
1. **Low** = a low level method fails and throws its own error.
2. **Middle** = the middle layer catches it and throws a new one.
3. **Pass** = the old object goes as the second argument.
4. **Store** = `super(message, cause)` keeps it.
5. **Top** = the top layer catches the outer exception.
6. **One getCause** = it returns the middle exception.
7. **Two getCause** = the second call returns the root exception.
8. **Print** = `printStackTrace()` shows the whole chain.
9. **Split** = the user sees a clean message, the log keeps detail.

### Syntax
```java
catch (LowException e) { throw new HighException("friendly message", e); }
```

### Example
```java
try {
    Integer.parseInt("x");
} catch (NumberFormatException e) {
    throw new RuntimeException("read failed", e);   // cause stored
}
// later: e.getCause() returns the inner error
```

### Exam tip
Draw the three layers first, then the constructor call. 8 minutes.

---

# Part F: The Java Thread Model and Creating Threads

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
Java gives two ways to make a thread.
A class can extend `Thread`, or implement `Runnable`.
Like hiring a worker directly, or hiring through an agency.

### Remember
**E-I-S-L** = Extend, Implement, Start, Lambda.

### Points
1. **Way 1** = declare a class that extends `java.lang.Thread`.
2. **Override** = write the work inside `run()`.
3. **Create** = make an object of that class.
4. **Start** = `start()` makes the JVM call `run()` in a new stack.
5. **Downside** = the class cannot extend any other class.
6. **Way 2** = implement `Runnable` and write `run()`.
7. **Wrap** = `new Thread(task)` takes the task object.
8. **Start it** = call `start()` on the thread object.
9. **Advantage** = the class can still extend another class.
10. **Lambda** = a short unnamed method: `new Thread(() -> work())`.

### Syntax
```java
new MyThread().start();   // way 1     new Thread(new MyTask()).start();   // way 2
```

### Example
```java
class MyTask implements Runnable {
    public void run() { System.out.println("task running"); }
}
new Thread(new MyTask()).start();
```

### Exam tip
Write both ways with three steps each, then one example. 8 minutes.

---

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

## Q27. Define Thread. With diagram explain the java thread model.

*Dec2025/Jan2026, Q.9(a), 7 marks.*

### Definition
The Java thread model is one program with many threads.
Each thread has its own stack and all share one heap.
Like one kitchen with many cooks: private trays, one stove.

### Remember
**M-C-S-P** = Main, Child, Stack, Priority.

### Points
1. **Main** = the JVM creates the main thread and calls `main()`.
2. **Children** = the main thread can create child threads.
3. **Own stack** = each child gets a stack and a program counter.
4. **Program counter** = it marks the current line of that thread.
5. **Shared heap** = all threads use the same object store.
6. **Care** = shared objects make talk cheap but need care.
7. **Scheduler** = the picker decides which thread gets the CPU.
8. **Preemptive** = a higher priority thread can take over.
9. **Priority** = 1 to 10, default 5.
10. **No order** = Java promises no order of running.

### Syntax
```java
Thread t = new Thread(runnableTask);   t.start();   // own stack, shared heap
```

### Example
```java
Thread t = new Thread(() -> System.out.println("child"));
t.start();
System.out.println(t.getName() + " " + t.getPriority());   // Thread-0 5
```

### Exam tip
Draw one heap box and two stack boxes first. 7 minutes.

---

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

## Q30. Define multi-threaded programming, thread priorities, synchronization, messaging and the main thread in Java.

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

## Q31. Define Multithreading, write a program to create multiple threads in java.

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
This program creates three threads with their own names.
Each thread prints its name, so we can tell who did what.
Like three workers with name tags.

### Remember
**N-L-S-J** = Name, Loop, Start, Join.

### Points
1. **Name** = a `Thread` subclass takes it through `super(name)`.
2. **Read** = `getName()` returns it and keeps output clear.
3. **Own counter** = each object has its own loop variable.
4. **Why** = stacks are separate, so the variables are separate.
5. **start once** = call `start()` one time per object.
6. **Twice** = a second `start()` throws `IllegalThreadStateException`.
7. **sleep** = `sleep()` in `run()` must sit inside try-catch.
8. **Why catch** = `run()` cannot declare `throws`.
9. **join** = `join()` makes `main` wait, so the last line prints last.
10. **Static** = shared class data, instance data stays per object.

### Syntax
```java
new MyThread("T" + i).start();   // one start per object
```

### Example
```java
class Worker extends Thread {
    Worker(String n) { super(n); }
    public void run() { System.out.println(getName() + " done"); }
}
new Worker("One").start();
new Worker("Two").start();
```

### Exam tip
Write the class with super(name) first, then main. 8 minutes.

---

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
This program makes a class `myThread` that calls the base constructor.
The child thread starts inside the constructor with `start()`.
Like a new worker who starts the moment he is hired.

### Remember
**S-S-C-J** = Super, Start, Concurrent, Join.

### Points
1. **Super** = `super(name)` calls `Thread(String)` and sets the name.
2. **Start place** = `start()` inside the constructor is allowed.
3. **But** = real code should start after the object is ready.
4. **No wait** = `start()` returns at once and does not wait.
5. **Main goes on** = `main` continues its own loop.
6. **Mixed output** = both loops print, so the lines get mixed.
7. **Proof** = the mixing shows both threads run at the same time.
8. **Sleep** = both sleep 300 ms, so they alternate line by line.
9. **Join** = `join()` at the end keeps `main` alive until the child ends.

### Syntax
```java
class myThread extends Thread { myThread(String n) { super(n); start(); } }
```

### Example
```java
class myThread extends Thread {
    myThread(String n) { super(n); start(); }
    public void run() { System.out.println(getName() + " child"); }
}
new myThread("child-1");
System.out.println("main thread");
```

### Exam tip
Write the constructor with super and start first. 8 minutes.

---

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
## Q37. Explain various methods of thread class in Java.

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
Thread priority tells the scheduler which thread matters more.
It is a number from 1 to 10 and only a hint.
Like a serious case token in a hospital: seen first, not always at once.

### Remember
**M-N-X-I** = Min, Norm, maX, Inherit.

### Points
1. **Constants** = `MIN_PRIORITY` 1, `NORM_PRIORITY` 5, `MAX_PRIORITY` 10.
2. **Methods** = `setPriority(int)` changes it, `getPriority()` reads it.
3. **Inherit** = a new thread takes the priority of its creator.
4. **Main** = the main thread has priority 5 by default.
5. **Take over** = a higher priority thread can take over.
6. **Hint** = priority only guides the scheduler (the picker).
7. **Real share** = the operating system decides the real CPU share.
8. **Range** = a value below 1 or above 10 throws `IllegalArgumentException`.
9. **Use** = important work stays ahead of background work.
10. **Limit** = priorities never replace synchronization for correctness.

### Syntax
```java
t.setPriority(Thread.MAX_PRIORITY);   // 1 to 10 only
```

### Example
```java
Thread t = new Thread(() -> System.out.println("work"));
t.setPriority(Thread.MAX_PRIORITY);
t.start();
System.out.println(t.getPriority());   // 10
```

### Exam tip
Write the three constants first, then the hint rule. 4 minutes.

---

# Quick revision table

| Topic | Memory hook | Question |
|---|---|---|
| Exception | T-C-F-T | `Q01` |
| Handling framework | O-S-M-R-P | `Q02` |
| Five keywords | T-C-TH-TS-F | `Q03` |
| Key terms | E-T-C-T-F-P | `Q04` |
| Exception types | C-U-E | `Q05` |
| Many catch | M-T-F-S-P | `Q06` |
| General form and throws | T-C-F-TH | `Q07` |
| Nested try | I-O-C | `Q08`, `Q09` |
| throw and throws | O-B-S-N / H-M-C-I | `Q10`, `Q11` |
| finally | C-S-R-O | `Q13` |
| Built in exceptions | A-A-N-N-C | `Q14`, `Q16` |
| Custom exception | P-D-C-T-C | `Q17` to `Q21` |
| Chained exception | C-I-G-P | `Q22`, `Q23` |
| Thread and ways | P-T-S-R | `Q24`, `Q25` |
| Thread model | M-C-S-P | `Q27` |
| Many threads | M-S-S-J | `Q31`, `Q32` |
| isAlive and join | A-J-W | `Q38` |
| Priority | M-N-X-I | `Q39` |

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
