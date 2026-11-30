# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2024

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Explain the use of Type wrappers in Java with example.

### Definition

A type wrapper is a class that holds one primitive value as an object. We use it
when Java needs an object instead of a primitive. It also gives many helper methods
for converting and testing values.

### Points

1. Generics take reference types only, so `ArrayList<Integer>` is legal.
2. `ArrayList<int>` does not compile, so the wrapper is required.
3. Collections store objects only, so every stored value is boxed.
4. Wrappers turn text into numbers with `Integer.parseInt("123")`.
5. `Double.parseDouble("4.75")` and `Boolean.parseBoolean("true")` do the same.
6. Wrappers turn numbers into other forms with `Integer.toBinaryString(10)`.
7. `Integer.toHexString(255)` gives the hexadecimal text of a number.
8. `Character` gives tests like `isDigit()` and `isLetter()`.
9. `Integer.MAX_VALUE` gives the limit of an `int` without hard coding.
10. A wrapper can be `null`, so it can mean missing.

**Example:**

```java
Integer iOb = Integer.valueOf(100);    // object form of an int
int n = Integer.parseInt("123");       // text to int
String s = Integer.toBinaryString(10); // int to binary text
```

**Syntax:**

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);
int number = Integer.parseInt(String text);
```

### Program (programs/Q10/TypeWrapperUseDemo.java)

```java
public class TypeWrapperUseDemo {
    public static void main(String[] args) {
        int n = Integer.parseInt("123");
        double d = Double.parseDouble("4.75");

        System.out.println("parseInt      : " + n);
        System.out.println("parseDouble   : " + d);
        System.out.println("10 in binary  : " + Integer.toBinaryString(10));
        System.out.println("255 in hex    : " + Integer.toHexString(255));

        Character c = Character.valueOf('a');
        System.out.println("isDigit('7')  : " + Character.isDigit('7'));
        System.out.println("isLetter('a') : " + Character.isLetter(c));
        System.out.println("toUpperCase   : " + Character.toUpperCase(c));

        System.out.println("parseBoolean  : " + Boolean.parseBoolean("true"));
        System.out.println("Integer MAX   : " + Integer.MAX_VALUE);
    }
}
```

**Output:**
```
parseInt      : 123
parseDouble   : 4.75
10 in binary  : 1010
255 in hex    : ff
isDigit('7')  : true
isLetter('a') : true
toUpperCase   : A
parseBoolean  : true
Integer MAX   : 2147483647
```

**Conclusion:**

Type wrappers turn primitives into objects. They also
give ready made conversion and testing methods.

Source: *JuneJuly2024, Q.9(c) - 6 marks*.

---

---

## Q.10(c) Explain the concept of autoboxing/unboxing in expressions and methods.

### Definition

Auto-boxing turns a primitive into a wrapper object automatically. Auto-unboxing
turns a wrapper object back into a primitive automatically. The compiler adds the
conversion, so the source code stays clean.

### Points

1. In an expression, wrapper operands are unboxed before the operator runs.
2. The result is boxed only for a wrapper variable.
3. Mixed types are promoted after unboxing, by the usual numeric rules.
4. A method can take a wrapper and get a primitive.
5. The argument is boxed at the call, with no extra code.
6. A method can declare a wrapper return type.
7. A method can take a primitive and get a wrapper.
8. Widening beats boxing when a method is overloaded.
9. For an `int` argument, `f(long)` is chosen before `f(Integer)`.
10. A wrapper argument may be `null`.

**Example:**

```java
static int square(Integer v) { return v * v; }   // unboxed inside
static Integer makeBox(int v) { return v; }      // boxed on return

square(7);              // 7 is boxed at the call
int x = makeBox(25);    // result is unboxed
```

**Syntax:**

```java
returnType methodName(WrapperType param) { }   // argument boxed at the call
WrapperType methodName(primitiveType param) { return value; }  // boxed on return
```

### Program (programs/Q15/AutoboxExpressionsMethods.java)

```java
public class AutoboxExpressionsMethods {
    static int square(Integer v) {
        return v * v;
    }

    static Integer makeBox(int v) {
        return v;
    }

    public static void main(String[] args) {
        Integer iOb = 7;

        System.out.println("square(7)   : " + square(iOb));
        Integer boxed = makeBox(25);
        System.out.println("makeBox(25) : " + boxed);

        int plain = boxed + 5;
        System.out.println("boxed + 5   : " + plain);

        Double dOb = 2.5;
        System.out.println("dOb * 4     : " + (dOb * 4));
    }
}
```

**Output:**
```
square(7)   : 49
makeBox(25) : 25
boxed + 5   : 30
dOb * 4     : 10.0
```

**Conclusion:**

Auto-boxing and auto-unboxing let primitives and wrappers mix freely. The compiler
inserts every conversion for you.

Source: *JuneJuly2024, Q.10(c) - 6 marks*.

---

---
