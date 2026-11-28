# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2025

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(b) Explain the followings: (i) Enumeration (ii) Type wrappers

*JuneJuly2025, Q.9(b) - 10 marks*

This question has two parts, so I answer each part separately and give one small
program for each.

### (i) Enumeration

#### Definition

An enumeration is a list of named constants declared with the `enum` keyword. Java
treats the list as a class, and each constant is an object of that class. It is
used when a variable should hold one value out of a small fixed set, like the days
of a week, the state of an order, or the result of a test.

#### Points

1. Introduced in JDK 5. Before that, programmers used `static final int`
   constants, which were not type safe.
2. Each constant is `public static final` and self typed, so `Day.WED` has the
   type `Day`.
3. Every enum extends `java.lang.Enum` implicitly. It cannot extend another class
   and cannot be extended.
4. An enum can have a constructor, fields, methods and interfaces, which makes it
   much stronger than a plain list of constants.
5. `values()` returns all constants as an array and `valueOf()` converts a string
   name into a constant.
6. `ordinal()` gives the position starting from 0, and `name()` gives the constant
   name as a string.
7. An enum works inside `switch`, and the `case` labels are written without the
   enum type, as in `case WED:`.
8. An enum cannot be created with `new`. The constants are the only objects.

#### Syntax

```java
enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

Day d = Day.WED;                       // refer to a constant
Day[] all = Day.values();              // all constants
Day e = Day.valueOf("FRI");            // from a string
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

The output shows three things worth remembering. `name()` returns the same text
that printing the constant gives. `ordinal()` of `WED` is 2, so counting starts at
0. The superclass of `Day` is `java.lang.Enum`, which proves that an enum is a
real class with `Enum` as its parent.

### (ii) Type wrappers

#### Definition

A type wrapper is a class that holds one primitive value inside an object. Java
gives one wrapper class for each of the eight primitive types. The wrappers are
`Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`, `Character` and `Boolean`,
and all of them live in `java.lang`.

#### Points

1. The six numeric wrappers extend `java.lang.Number`. `Character` and `Boolean`
   do not, because they are not numbers.
2. Each wrapper has a method to take the primitive back out, such as `intValue()`
   or `charValue()`.
3. Wrappers are needed wherever Java demands an object and refuses a primitive,
   mainly generics and the collections framework.
4. Wrappers carry useful helpers: `parseInt()`, `toBinaryString()`,
   `Character.isDigit()`, `Boolean.parseBoolean()` and so on.
5. Wrappers hold constants such as `Integer.MAX_VALUE` and
   `Integer.MIN_VALUE`.
6. A wrapper reference can be `null`, which a primitive cannot be. That is handy
   for a missing value, but it also causes `NullPointerException` if you unbox it
   without a check.
7. Wrapper objects are immutable and the classes are `final`, so the value inside
   never changes after creation.

#### Syntax

```java
Integer iOb = Integer.valueOf(50);   // primitive into a wrapper object
int i = iOb.intValue();              // value taken back out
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

### Conclusion

An enumeration gives a fixed set of named objects with automatic `values()` and
`valueOf()` support, and a type wrapper gives an object form of a primitive so
that primitives can be used where Java needs objects.

---

---

## Q.10(b) What is Autoboxing? Write a Java Program that demonstrates autoboxing/unboxing occurs inside expressions.

*JuneJuly2025, Q.10(b) - 10 marks*

### Definition

Autoboxing is the automatic conversion of a primitive value into an object of its
matching type wrapper. For example an `int` becomes an `Integer` without any
method call. The reverse process, taking the primitive back out, is called
auto-unboxing. Both were added in JDK 5.

### Points

1. The compiler inserts `Integer.valueOf(10)` for boxing and
   `iOb.intValue()` for unboxing, so the programmer writes neither.
2. It works in assignments, expressions, method calls, method returns, array
   initialisers, `switch` and conditions.
3. Inside an expression, wrapper operands are unboxed, the arithmetic runs on
   primitives, and the result is boxed again if it goes into a wrapper.
4. It removes the old manual code, which was long and easy to get wrong.
5. It is essential for generics, because a type parameter cannot be a primitive.
6. It makes the collections framework usable, since a `List` stores objects only.
7. Small values are cached. For `Integer`, values from -128 to 127 come from a
   cache, so `==` may be true there and false for larger values. Use `equals()`.
8. Unboxing a `null` wrapper throws `NullPointerException`, so null checks matter.
9. In overload resolution, widening beats boxing, and varargs comes last.

### Syntax

```java
Integer a = 10;        // auto-boxing
int b = a;             // auto-unboxing
Integer c = a + 5;     // unbox, add, box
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

Every arithmetic line here starts with two `Integer` objects. Java unboxes both,
adds or multiplies the plain `int` values, and boxes the answer back into an
`Integer` for `sum`, `diff` and `prod`. The `Boolean big` line boxes the result of
a comparison. The `Character` line unboxes `ch`, adds one to the character code,
and stores the cast result in a plain `char`.

### Conclusion

Autoboxing is the automatic primitive to wrapper conversion, and inside an
expression it lets wrapper objects take part in ordinary arithmetic as if they
were plain values.

---

---
