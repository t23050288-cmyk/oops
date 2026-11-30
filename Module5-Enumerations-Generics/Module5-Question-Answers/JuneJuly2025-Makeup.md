# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Implement Java code to demonstrate auto-boxing and auto-unboxing of type wrappers.

### Definition

Auto-boxing wraps a primitive into its type wrapper automatically. Auto-unboxing
takes the primitive back out of the wrapper automatically. Both are compiler
features from JDK 5, and both work with all eight wrapper classes.

### Points

1. Before JDK 5, boxing needed `Integer.valueOf(10)` or `new Integer(10)`.
2. Before JDK 5, unboxing needed `iOb.intValue()`.
3. Since JDK 5 the compiler adds those calls for you.
4. Auto-boxing works in a variable, an array and a method argument.
5. It also works in a return statement.
6. Auto-unboxing works in arithmetic, comparisons and `switch`.
7. An array of wrappers can be filled with plain numbers.
8. Mixed wrapper types are unboxed and then promoted.
9. Values from -128 to 127 are cached, so `==` is unreliable.
10. Unboxing `null` throws `NullPointerException`, which is the main risk.

**Example:**

```java
Integer[] nums = { 10, 20, 30 };   // auto-boxing in an array
int total = 0;
for (Integer n : nums) total = total + n;   // auto-unboxing
Double price = 99.5;               // auto-boxing
double gst = price * 0.18;         // auto-unboxing
```

**Syntax:**

```java
Integer[] arrayName = { value1, value2 };   // boxing in an array
int total = total + arrayName[0];           // unboxing in arithmetic
```

### Program (programs/Q17/AutoboxUnboxWrappers.java)

```java
public class AutoboxUnboxWrappers {
    public static void main(String[] args) {
        Integer[] nums = {10, 20, 30};
        int total = 0;
        for (Integer n : nums) {
            total = total + n;
        }
        System.out.println("total = " + total);

        Double price = 99.5;
        double gst = price * 0.18;
        Double bill = price + gst;
        System.out.println("price = " + price);
        System.out.println("gst   = " + gst);
        System.out.println("bill  = " + bill);

        Character grade = 'B';
        System.out.println("grade is a letter : " + Character.isLetter(grade));
    }
}
```

**Output:**
```
total = 60
price = 99.5
gst   = 17.91
bill  = 117.41
grade is a letter : true
```

**Conclusion:**

Auto-boxing and auto-unboxing work with every wrapper class. They also work in every
place where a primitive and an object type meet.

Source: *JuneJuly2025-Makeup, Q.9(c) - 10 marks*.

---

---

## Q.10(a) Define inter-thread communication, enumeration, type wrappers, auto-boxing and auto-unboxing in Java.

This is a short definition question. Four terms belong to this module, and the
thread term gets one line.

### Definition

**Enumeration:** a list of named constants, built with the `enum` keyword.
**Type wrapper:** a class that holds one primitive value as an object.
**Auto-boxing:** the compiler turns a primitive into its wrapper object for you.
**Auto-unboxing:** the compiler turns a wrapper object back into a primitive.
**Inter-thread communication:** one thread tells another that work is ready. It
uses `wait()`, `notify()` and `notifyAll()`.

### Points

1. Enumeration came in JDK 5 and is type safe.
2. Old code used `static final int` constants instead.
3. A type wrapper is needed because generics take objects only.
4. Before JDK 5, boxing was manual: `new Integer(100)`.
5. Before JDK 5, unboxing was manual: `iOb.intValue()`.
6. `Integer` wraps `int`, and `Character` wraps `char`.
7. Boxing happens in assignments, method calls, returns and expressions.
8. Unboxing a `null` wrapper throws `NullPointerException`.
9. The thread terms belong to the thread part of Module 5.

**Example:**

```java
enum Color { RED, GREEN, BLUE }        // enumeration
Integer old = Integer.valueOf(25);     // manual boxing
Integer auto = 99;                     // auto-boxing
int plain = auto;                      // auto-unboxing
```

**Syntax:**

```java
enum EnumName { C1, C2, C3 }              // enumeration form
WrapperType objectName = primitiveValue;  // auto-boxing form
```

### Program (programs/Q3/Module5TermsDemo.java)

```java
enum Color { RED, GREEN, BLUE }

public class Module5TermsDemo {
    public static void main(String[] args) {
        Color c = Color.GREEN;
        Integer iOb = Integer.valueOf(25);
        Integer auto = 99;
        int plain = auto;

        System.out.println("enum constant      : " + c + " at position " + c.ordinal());
        System.out.println("type wrapper       : " + iOb + " of class " + iOb.getClass().getSimpleName());
        System.out.println("auto-boxed value   : " + auto);
        System.out.println("auto-unboxed value : " + plain);
    }
}
```

**Output:**
```
enum constant      : GREEN at position 1
type wrapper       : 25 of class Integer
auto-boxed value   : 99
auto-unboxed value : 99
```

**Conclusion:**

An enum is a named constant object. A type wrapper is an object with a primitive
inside. Auto-boxing and auto-unboxing move values between the two forms.

Source: *JuneJuly2025-Makeup, Q.10(a) - 5 marks*.

---

---

## Q.10(b) Explain with syntax values( ) and values of ( ) methods in Java.

The printed question says "values of ( )". That is the OCR form of `valueOf( )`.
The compiler adds both methods to every enum.

### Definition

`values()` returns an array with every constant of the enum, in declaration order.
`valueOf(String)` takes a constant name as text and returns that constant object.
Both methods are public and static, and they belong to the enum type.

### Points

1. The compiler writes both methods, so you write neither.
2. You cannot declare your own `values()` with the same signature.
3. `values()` keeps declaration order, so index 0 is the first.
4. `values()` returns a new array on each call.
5. A caller can sort that array without harming the enum.
6. `values().length` gives the number of constants.
7. `valueOf()` matches the name exactly, capitals included.
8. A wrong name throws `IllegalArgumentException`.
9. A `null` argument throws `NullPointerException`.
10. `valueOf()` returns the same object that is already in the enum.

**Example:**

```java
Apple[] all = Apple.values();     // array of constants
Apple ap = Apple.valueOf("D");    // one constant from its name
boolean same = (ap == Apple.D);   // true, same object
```

**Syntax:**

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
```

### Program (programs/Q4/ValuesValueOfDemo.java)

```java
enum Apple { A, B, C, D, E }

public class ValuesValueOfDemo {
    public static void main(String[] args) {
        Apple[] all = Apple.values();
        for (int i = 0; i < all.length; i++) {
            System.out.println(i + " -> " + all[i]);
        }

        Apple ap = Apple.valueOf("D");
        System.out.println("valueOf(\"D\") = " + ap);
        System.out.println("same object as Apple.D ? " + (ap == Apple.D));
    }
}
```

**Output:**
```
0 -> A
1 -> B
2 -> C
3 -> D
4 -> E
valueOf("D") = D
same object as Apple.D ? true
```

**Conclusion:**

`values()` gives the whole list in order. `valueOf()` turns a
constant name back into the constant object.

Source: *JuneJuly2025-Makeup, Q.10(b) - 5 marks*.

---

---
