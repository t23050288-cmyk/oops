# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2024

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Explain the use of Type wrappers in Java with example.

*JuneJuly2024, Q.9(c) - 6 marks*

### Definition

A type wrapper is a class that holds a single primitive value as an object. It is
used whenever Java needs an object in place of a primitive, and it also supplies a
large set of utility methods for converting and testing values.

### Points

1. Generics accept only reference types, so `ArrayList<Integer>` is legal while
   `ArrayList<int>` is not. The wrapper makes this possible.
2. The collections framework stores objects only, so every value kept in a
   `List`, `Set` or `Map` is boxed first.
3. Wrappers convert text into numbers: `Integer.parseInt("123")`,
   `Double.parseDouble("4.75")`, `Boolean.parseBoolean("true")`.
4. Wrappers convert numbers into other forms: `Integer.toBinaryString(10)`,
   `Integer.toHexString(255)`, `Integer.toString(50)`.
5. `Character` supplies tests and changes for single characters, like
   `isDigit()`, `isLetter()`, `isUpperCase()` and `toUpperCase()`.
6. Each wrapper holds the limits of its primitive, for example
   `Integer.MAX_VALUE` is 2147483647.
7. A wrapper can be `null`, so it can show that a value is missing. A primitive
   cannot do that.
8. Wrappers make it possible to pass a primitive by reference, because the object
   reference is passed and the object can be read by the called method.
9. The cost is a little memory and speed, and the risk of
   `NullPointerException` during unboxing.

### Syntax

```java
Integer iOb = Integer.valueOf(100);      // object form of an int
int n = Integer.parseInt("123");         // text to int
String s = Integer.toBinaryString(10);   // int to binary text
char c = Character.toUpperCase('a');     // character helper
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

### Conclusion

Type wrappers are used to turn primitives into objects for generics and
collections, and to reach ready made conversion and testing methods that
primitives do not have.

---

---

## Q.10(c) Explain the concept of autoboxing/unboxing in expressions and methods.

*JuneJuly2024, Q.10(c) - 6 marks*

### Definition

Auto-boxing converts a primitive into a wrapper object automatically, and
auto-unboxing converts a wrapper object back into a primitive automatically. The
conversion is inserted by the compiler, so the source code stays clean.

### Points

1. In an expression, wrapper operands are unboxed, the operator runs on
   primitives, and the result is boxed only if it is assigned to a wrapper.
2. Mixed types are promoted after unboxing, so `Integer` plus `Double` produces a
   `double`, and the result is boxed into a `Double` if needed.
3. A method can take a wrapper parameter and receive a plain primitive argument,
   because the argument is boxed at the call.
4. A method can declare a wrapper return type and return a primitive expression,
   because the value is boxed on return.
5. A method can take a primitive parameter and receive a wrapper argument, because
   the argument is unboxed at the call.
6. When a method is overloaded, Java tries widening before boxing. For an `int`
   argument, `f(long)` is picked before `f(Integer)`.
7. Overloading with both `f(Integer)` and `f(Long)` and calling it with an `int`
   is an ambiguity error, because neither boxing step is better than the other.
8. Auto-boxing is what makes generics usable with numbers, since `Gen<Integer>`
   works while `Gen<int>` does not compile.
9. Null is the danger. A wrapper argument or return value may be `null`, and
   unboxing it throws `NullPointerException`.

### Syntax

```java
static int square(Integer v) { return v * v; }   // unboxed inside
static Integer makeBox(int v) { return v; }      // boxed on return

square(7);        // 7 is boxed to Integer at the call
int x = makeBox(25);   // Integer is unboxed at the assignment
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

`square(7)` shows boxing on the way in and unboxing inside the method. `makeBox(25)`
shows boxing on the way out. The last line shows unboxing inside a multiplication
with a `Double`.

### Conclusion

Auto-boxing and auto-unboxing let primitives and wrappers be mixed freely in
expressions and method calls, with the compiler inserting every conversion.

---

---
