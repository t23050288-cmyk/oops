# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2025

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(b) Explain the followings: (i) Enumeration (ii) Type wrappers

This question has two parts. I answer each part with its own short program.

### (i) Enumeration

#### Definition

An enumeration is a list of named constants. Java
treats the list as a class, and each constant is an object. We use it for small
fixed sets of values. The days of a week are one example.

#### Points

1. It arrived in JDK 5, replacing `static final int` constants.
2. Old `int` constants were not type safe.
3. Each constant is public, static and final.
4. Each constant has the enum type, so `Day.WED` is a `Day`.
5. Every enum extends `java.lang.Enum` in the background.
6. An enum can have fields, a constructor and methods.
7. `values()` returns all constants as an array.
8. `valueOf()` turns a name string into a constant.
9. `ordinal()` gives the position, and counting starts at 0.
10. `name()` gives the constant name as text.

**Example:**

```java
enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

Day d = Day.WED;                 // one constant
System.out.println(d.ordinal()); // 2
Day[] all = Day.values();        // all seven constants
```

**Syntax:**

```java
enum Day { MON, TUE, WED }        // declaration form
Day d = Day.valueOf("TUE");       // use form
```

#### Program (programs/Q2/EnumBasicDemo.java)

```java
enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

public class EnumBasicDemo {
    public static void main(String[] args) {
        Day d = Day.WED;
        System.out.println("constant   : " + d);
        System.out.println("name()     : " + d.name());
        System.out.println("ordinal()  : " + d.ordinal());
        System.out.println("class      : " + d.getClass().getName());
        System.out.println("superclass : " + d.getClass().getSuperclass().getName());

        switch (d) {
            case SAT:
            case SUN:
                System.out.println("It is a weekend");
                break;
            default:
                System.out.println("It is a working day");
        }
    }
}
```

**Output:**
```
constant   : WED
name()     : WED
ordinal()  : 2
class      : Day
superclass : java.lang.Enum
It is a working day
```

The output shows three useful facts. `name()` returns the same text as printing
the constant. The ordinal of `WED` is 2, so counting starts at 0. The parent of
`Day` is `java.lang.Enum`, which proves an enum is a real class.

### (ii) Type wrappers

#### Definition

A type wrapper holds one primitive value inside an object. Java has
one wrapper for each of the eight primitive types. All of them live in `java.lang`.

#### Points

1. The six numeric wrappers extend `java.lang.Number`.
2. `Character` and `Boolean` do not extend `Number`.
3. Each wrapper has a method to take the value out.
4. `intValue()` and `charValue()` are two examples.
5. Generics and collections need objects, so they need wrappers.
6. Wrappers also give handy helpers like `parseInt()`.
7. Each wrapper holds the limits, like `Integer.MAX_VALUE`.
8. A wrapper can be `null`, but a primitive cannot.
9. Wrapper objects are immutable, so their value never changes.

**Example:**

```java
Integer iOb = Integer.valueOf(75);   // wrapper object
int n = iOb.intValue();              // value back out
int m = Integer.parseInt("123");     // text to int
```

**Syntax:**

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);
primitiveType value = objectName.xxxValue();
```

#### Program (programs/Q2/WrapperBasicsDemo.java)

```java
public class WrapperBasicsDemo {
    public static void main(String[] args) {
        Integer iOb = Integer.valueOf(50);
        int i = iOb.intValue();
        System.out.println("wrapper object : " + iOb + " of class " + iOb.getClass().getName());
        System.out.println("primitive int  : " + i);

        Double dOb = Double.valueOf(2.5);
        System.out.println("double value   : " + dOb.doubleValue());

        Character cOb = Character.valueOf('R');
        System.out.println("char value     : " + cOb.charValue());

        Boolean bOb = Boolean.valueOf(false);
        System.out.println("boolean value  : " + bOb.booleanValue());
    }
}
```

**Output:**
```
wrapper object : 50 of class java.lang.Integer
primitive int  : 50
double value   : 2.5
char value     : R
boolean value  : false
```

**Conclusion:**

An enum gives a fixed list of constants. A type wrapper gives a primitive value an
object form, so generics can use it.

Source: *JuneJuly2025, Q.9(b) - 10 marks*.

---

---

## Q.10(b) What is Autoboxing? Write a Java Program that demonstrates autoboxing/unboxing occurs inside expressions.

### Definition

Autoboxing turns a primitive value into an object of its wrapper class
automatically. So an `int` becomes an `Integer` with no method call. The reverse
step, taking the primitive back out, is auto-unboxing. Both arrived in JDK 5.

### Points

1. The compiler adds `Integer.valueOf(10)` for boxing.
2. It adds `iOb.intValue()` for unboxing.
3. It works in assignments, expressions, method calls and returns.
4. It also works in array initialisers, `switch` and conditions.
5. Inside an expression, wrapper operands are unboxed first.
6. The arithmetic runs on primitives.
7. It removes the old manual code.
8. Generics need it, because a type parameter cannot be a primitive.
9. Collections need it, because a `List` stores objects only.
10. Unboxing a `null` wrapper throws `NullPointerException`.

**Example:**

```java
Integer a = 10;        // auto-boxing
int b = a;             // auto-unboxing
Integer c = a + 5;     // unbox, add, box
```

**Syntax:**

```java
WrapperType objectName = primitiveValue;   // auto-boxing
primitiveType value = objectName;          // auto-unboxing
```

### Program (programs/Q16/AutoboxInsideExpressions.java)

```java
public class AutoboxInsideExpressions {
    public static void main(String[] args) {
        Integer a = 10, b = 3;

        Integer sum = a + b;
        Integer diff = a - b;
        Integer prod = a * b;

        System.out.println("sum  = " + sum);
        System.out.println("diff = " + diff);
        System.out.println("prod = " + prod);

        Boolean big = (a > b);
        System.out.println("a > b is " + big);

        Character ch = 'A';
        char next = (char) (ch + 1);
        System.out.println("ch = " + ch + ", next = " + next);

        int total = sum + prod + diff;
        System.out.println("total = " + total);
    }
}
```

**Output:**
```
sum  = 13
diff = 7
prod = 30
a > b is true
ch = A, next = B
total = 50
```

**Conclusion:**

Autoboxing is the automatic primitive to wrapper conversion. Inside an expression
it lets wrapper objects join ordinary arithmetic like plain values.

Source: *JuneJuly2025, Q.10(b) - 10 marks*.

---

---
