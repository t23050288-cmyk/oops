# JAVA Module 5 Answers
## Enumerations, Type Wrappers, Autoboxing and Generics

This file answers every Module 5 question part that appears in the eight BCS306A
papers I have, judged by topic and not by the printed module number. Some papers
print these topics under Q.9 and some under Q.10, and a few mix them with thread
questions, so I picked only the parts that belong to enumerations, type wrappers,
autoboxing and generics.

Every answer follows the same order: definition, points, syntax, a small example,
a complete program with its real output, and a one line conclusion.

All programs sit in [programs/](programs/), one folder per question. Every one of
them was compiled with `javac` and run with `java` on JDK 17 before the output was
pasted here. Nothing in the output blocks is typed by hand.

A small warning about the question text. The papers are partly typed and partly
OCR, so a few words come out strange: `valueof` for `valueOf`, `values of ( )` for
`valueOf( )`, `value Of()` for `valueOf()`. I have kept the question exactly as
printed, and the answer always uses the correct Java name `valueOf()`.

### Where each question comes from

| Q | Topic | Paper | Printed as | Marks |
|---|---|---|---|---|
| 1 | Enumeration, values() and valueOf() | Dec2024-Jan2025 | Q.10(a) | 10 |
| 2 | Enumeration and type wrappers | JuneJuly2025 | Q.9(b) | 10 |
| 3 | Five definitions | JuneJuly2025-Makeup | Q.10(a) | 5 |
| 4 | Syntax of values() and valueOf() | JuneJuly2025-Makeup | Q.10(b) | 5 |
| 5 | values() and valueOf() with example | Dec2025-Jan2026 | Q.9(c) | 6 |
| 6 | compareTo() and equals() on constants | Dec2025-Jan2026 | Q.10(b) | 7 |
| 7 | values() and valueOf() discussed | ModelSet1 | Q.9(c) | 6 |
| 8 | Syntax of values() and valueOf() | BCS306A11 | Q.10(a) | 6 |
| 9 | Type wrappers summarized | Dec2023-Jan2024 | Q.10(a) | 6 |
| 10 | Use of type wrappers | JuneJuly2024 | Q.9(c) | 6 |
| 11 | Type wrappers and autoboxing | Dec2024-Jan2025 | Q.10(b) | 10 |
| 12 | Numeric type wrapper methods | BCS306A11 | Q.10(b) | 6 |
| 13 | Program for unboxing | Dec2023-Jan2024 | Q.9(c) | 8 |
| 14 | Autoboxing in expressions and operators | Dec2023-Jan2024 | Q.10(b) | 6 |
| 15 | Autoboxing in expressions and methods | JuneJuly2024 | Q.10(c) | 6 |
| 16 | Autoboxing program with expressions | JuneJuly2025 | Q.10(b) | 10 |
| 17 | Autoboxing and unboxing of wrappers | JuneJuly2025-Makeup | Q.9(c) | 10 |
| 18 | Autoboxing in expressions | Dec2025-Jan2026 | Q.10(c) | 6 |
| 19 | Autoboxing in expressions | ModelSet1 | Q.10(c) | 6 |
| 20 | Type wrapper plus autoboxing program | BCS306A11 | Q.10(c) | 8 |
| 21 | Boolean and Character boxing (syllabus) | not printed | - | - |
| 22 | A simple generics example (syllabus) | not printed | - | - |
| 23 | Generic class with two type parameters | not printed | - | - |
| 24 | General form of a generic class | not printed | - | - |

Generics is the one gap. None of the eight papers prints a generics question, but
the syllabus lists three generics sub topics and they are easy marks, so Q.22 to
Q.24 cover them from the textbook. If a generics question shows up in your paper,
those three answers are ready.

---

## Q1. What is enumeration? Explain the methods values( ) and valueof( ).

*Dec2024-Jan2025, Q.10(a) - 10 marks*

### Definition

An enumeration is a list of named constants. In Java it is created with the
`enum` keyword, and the whole list becomes a proper class type. Each name inside
the list is called an enumeration constant, and each constant is an object of that
enum type. The feature came in with JDK 5.

```java
enum Apple { A, B, C, D, E }
```

Here `A`, `B`, `C`, `D` and `E` are the constants. They are not integers and not
strings. They are five objects of the class `Apple`.

### Points

1. `enum` is a data type of its own. It is a class type, not a set of `int`
   constants like the old `static final` style.
2. Every constant is implicitly `public`, `static` and `final`. You cannot change
   or reassign a constant after it is declared.
3. The constants are self typed. `A` has the type `Apple`, not `int`.
4. Every enum automatically extends `java.lang.Enum`. Because Java allows only one
   superclass, an enum cannot extend any other class.
5. An enum is implicitly `final`, so no other class can extend an enum.
6. You cannot create an enum object with `new`. The only objects that exist are
   the constants written in the list.
7. An enum may have its own constructor, instance variables and methods. The
   constructor is implicitly private and runs once for each constant.
8. An enum can implement an interface, so it can take part in polymorphism.
9. Two methods are added automatically to every enum: `values()` and
   `valueOf(String)`. You never write them yourself.
10. Enums work neatly with `switch`, with `EnumSet` and with `EnumMap`, and they
    are type safe, so a wrong constant is caught at compile time.

### The two built in methods

`values()` returns an array that holds all the constants of the enum, in the same
order in which they were declared. It is a fresh array every time, so changing the
array does not harm the enum.

`valueOf(String str)` does the reverse job. You give it the name of a constant as
a string and it gives back that constant object. The name must match exactly,
including capital letters. If no constant has that name, Java throws an
`IllegalArgumentException`. If you pass `null`, it throws a `NullPointerException`.

### Syntax

```java
enum Apple { A, B, C, D, E }                    // declare the enum

public static enum-type[] values()              // general form of values()
public static enum-type valueOf(String str)     // general form of valueOf()

Apple[] all = Apple.values();                   // use values()
Apple ap    = Apple.valueOf("C");               // use valueOf()
```

A small example:

```java
enum Apple { A, B, C, D, E }

Apple[] all = Apple.values();      // all = {A, B, C, D, E}
Apple ap = Apple.valueOf("C");     // ap  = C
int pos = ap.ordinal();            // pos = 2
```

### Program (programs/Q1/EnumDemo.java)

```java
enum Apple { A, B, C, D, E }

public class EnumDemo {
    public static void main(String[] args) {
        System.out.println("Here are all Apple constants:");
        for (Apple a : Apple.values()) {
            System.out.println(a + " has ordinal " + a.ordinal());
        }
        System.out.println("Total constants = " + Apple.values().length);

        Apple ap = Apple.valueOf("C");
        System.out.println("valueOf(\"C\") gives " + ap);

        try {
            ap = Apple.valueOf("Winesap");
            System.out.println(ap);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
```

**Output:**
```
Here are all Apple constants:
A has ordinal 0
B has ordinal 1
C has ordinal 2
D has ordinal 3
E has ordinal 4
Total constants = 5
valueOf("C") gives C
Exception: No enum constant Apple.Winesap
```

The loop prints the constants in declaration order because `values()` keeps that
order. The last line proves that `valueOf()` is strict about spelling. `Winesap`
is not in the list, so the call fails with `IllegalArgumentException`, and the
catch block prints the message that Java itself supplies.

### Conclusion

An enumeration is a fixed, type safe list of named constant objects, and
`values()` plus `valueOf()` are the two automatic methods that let a program walk
through that list or convert a string name back into a constant.

---

## Q2. Explain the followings: (i) Enumeration (ii) Type wrappers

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

## Q3. Define inter-thread communication, enumeration, type wrappers, auto-boxing and auto-unboxing in Java.

*JuneJuly2025-Makeup, Q.10(a) - 5 marks*

This is a short definition question. Four of the five terms belong to this module,
so I define them properly and keep the thread term to one line because it is
answered with the thread questions.

### Definition

**Enumeration:** an enumeration is a list of named constants created with the
`enum` keyword, where the whole list is a class type and every constant is an
object of that type.

**Type wrapper:** a type wrapper is a class that wraps one primitive value inside
an object, for example `Integer` for `int` or `Character` for `char`.

**Auto-boxing:** auto-boxing is the automatic conversion of a primitive value into
its matching wrapper object, done by the compiler without any method call.

**Auto-unboxing:** auto-unboxing is the automatic conversion of a wrapper object
back into its primitive value, again done by the compiler.

**Inter-thread communication:** inter-thread communication is the mechanism by
which one thread tells another thread that some work is ready, using `wait()`,
`notify()` and `notifyAll()` inside synchronized code. It belongs to the thread
part of Module 5, not to this part.

### Points

1. Enumeration came in JDK 5, and it replaced the old habit of writing
   `static final int` constants, which were not type safe.
2. A type wrapper exists because generics and collections work only with objects,
   never with primitives.
3. Boxing and unboxing were manual before JDK 5. You wrote
   `new Integer(100)` and `iOb.intValue()`.
4. From JDK 5 the compiler inserts those calls itself, and this is called
   auto-boxing and auto-unboxing.
5. The wrapper for `int` is `Integer`, for `char` it is `Character`, and for
   `boolean` it is `Boolean`. The names are not always the same as the primitive.
6. Auto-boxing happens in assignments, method arguments, method returns,
   expressions, array initialisers and `switch`.
7. One caution: unboxing a `null` wrapper throws `NullPointerException`.

### Syntax

```java
enum Color { RED, GREEN, BLUE }   // enumeration

Integer iOb = Integer.valueOf(25); // type wrapper, manual boxing
Integer auto = 99;                 // auto-boxing
int plain = auto;                  // auto-unboxing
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

### Conclusion

An enumeration is a named constant object, a type wrapper is an object holding a
primitive, and auto-boxing and auto-unboxing are the compiler's automatic
conversions between the two forms.

---

## Q4. Explain with syntax values( ) and values of ( ) methods in Java.

*JuneJuly2025-Makeup, Q.10(b) - 5 marks*

The printed question says "values of ( )", which is the OCR form of `valueOf( )`.
Both methods are added automatically to every enum, so no programmer writes them.

### Definition

`values()` returns an array containing every constant of the enum, in declaration
order. `valueOf(String)` takes the name of a constant as a string and returns the
matching constant object. Both are implicitly declared `public static` members of
the enum type.

### Syntax

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
```

Used in code:

```java
Apple[] all = Apple.values();    // array of constants
Apple ap = Apple.valueOf("D");   // one constant from its name
```

### Points

1. Both methods are generated by the compiler. You cannot declare your own
   `values()` with the same signature.
2. `values()` keeps the declaration order, so the first constant sits at index 0.
3. `values()` returns a new array on each call, so a program can sort or change
   that array without touching the enum.
4. The length of the array is the number of constants, which is useful in a loop.
5. `valueOf()` matches the name exactly, capitals included. `"d"` will not find
   `D`.
6. If the name is not found, `valueOf()` throws `IllegalArgumentException`.
7. If the argument is `null`, `valueOf()` throws `NullPointerException`.
8. `valueOf()` returns the same object that is already in the enum, so the result
   can be compared with `==`.
9. These two methods are the normal bridge between text input and enum constants,
   for example when a menu choice is read as a string.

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

The last line is the interesting one. `valueOf("D")` did not build a new object.
It handed back the constant `D` that already existed, so `ap == Apple.D` is true.

### Conclusion

`values()` gives the whole list of constants as an ordered array and `valueOf()`
turns a constant name back into the constant object, and together they cover
almost every enum loop a program needs.

---

## Q5. With suitable example, explain values( ) and valueOf( ) method in enumeration.

*Dec2025-Jan2026, Q.9(c) - 6 marks*

### Definition

`values()` and `valueOf()` are the two methods that every enum gets for free.
`values()` returns an array of all the constants of the enum. `valueOf(String)`
returns the single constant whose name matches the string that is passed.

They are implicitly declared as `public static` members of the enum type, so they
are called with the enum name and never with an object.

### Points

1. The compiler adds both methods when it compiles the `enum` declaration, so the
   programmer writes no code for them.
2. `values()` is the standard way to loop over an enum, either with a normal `for`
   or with the enhanced `for`.
3. The array from `values()` is in declaration order, so index 0 is the first
   constant written in the list.
4. `values()` gives a new array each time, so the enum itself can never be
   damaged by the caller.
5. `valueOf()` is used when the constant name arrives as text, from a menu, a file
   or a command line argument.
6. The match is case sensitive. `"rainy"` does not match `RAINY`.
7. A wrong name throws `IllegalArgumentException`, so a real program should keep
   the call inside a `try` block or check the input first.
8. The returned object is the same constant object that already exists in the
   enum, so identity comparison with `==` also works.
9. An enum may also carry its own constructor and fields, and `valueOf()` still
   returns the constant with all its data intact.

### Syntax

```java
public static enum-type[] values()
public static enum-type valueOf(String str)

for (Season s : Season.values()) { ... }   // walk the list
Season s = Season.valueOf("RAINY");        // pick one by name
```

### Example

```java
enum Season {
    SUMMER(45), RAINY(28), WINTER(18);
    private int temp;
    Season(int t) { temp = t; }
    int getTemp() { return temp; }
}

Season s = Season.valueOf("RAINY");   // s is RAINY, and getTemp() gives 28
```

### Program (programs/Q5/EnumValueOfExample.java)

```java
enum Season {
    SUMMER(45), RAINY(28), WINTER(18);

    private int temp;

    Season(int t) {
        temp = t;
    }

    int getTemp() {
        return temp;
    }
}

public class EnumValueOfExample {
    public static void main(String[] args) {
        for (Season s : Season.values()) {
            System.out.println(s + " average temperature " + s.getTemp());
        }

        Season s = Season.valueOf("RAINY");
        System.out.println("valueOf(\"RAINY\") temperature = " + s.getTemp());
        System.out.println("name of s = " + s.name() + ", ordinal = " + s.ordinal());
    }
}
```

**Output:**
```
SUMMER average temperature 45
RAINY average temperature 28
WINTER average temperature 18
valueOf("RAINY") temperature = 28
name of s = RAINY, ordinal = 1
```

This program shows that the constants are more than names. Each one carries its
own copy of the `temp` field, and `valueOf()` hands back the constant with its
data still attached.

### Conclusion

`values()` walks the whole enum in declaration order and `valueOf()` converts a
name string into the constant object, and both come free with every enum.

---

## Q6. Demonstrates the usage of compareTo( ) and equals( ) method with enumeration constants.

*Dec2025-Jan2026, Q.10(b) - 7 marks*

### Definition

Every enum inherits `java.lang.Enum`, and that class supplies `compareTo()` and
`equals()`.

`compareTo(E other)` compares two constants of the same enum by their ordinal
position and returns a negative number, zero or a positive number.

`equals(Object obj)` tells whether two references point to the same constant. For
enums it behaves exactly like `==`.

### Points

1. An enum implements `Comparable<E>`, so `compareTo()` is available without any
   extra code.
2. The comparison uses `ordinal()`, which means the declaration order decides
   which constant is smaller.
3. `a.compareTo(b)` returns a negative value when `a` comes before `b`, zero when
   they are the same constant, and a positive value when `a` comes after `b`.
4. The exact number is the difference of the ordinals, so `B` minus `D` gives -2.
5. `equals()` is `final` in `Enum`, so nobody can override it and break it.
6. `equals()` compares identity, not text. Two constants with the same name in two
   different enums are not equal.
7. `compareTo()` throws `NullPointerException` if the argument is `null`, and it
   throws `ClassCastException` if the other constant belongs to another enum.
8. Because enums are comparable, they sort naturally in `TreeSet`, `TreeMap` and
   `Arrays.sort()`, and they keep declaration order inside `EnumSet`.
9. A normal `switch` on an enum is often cleaner than a chain of `equals()` tests.

### Syntax

```java
int r = a.compareTo(b);        // negative, zero or positive
boolean same = a.equals(b);    // true only for the same constant
```

### Program (programs/Q6/EnumCompareToEquals.java)

```java
enum Apple { A, B, C, D, E }
enum Fruit { APPLE, MANGO }

public class EnumCompareToEquals {
    public static void main(String[] args) {
        Apple a1 = Apple.B, a2 = Apple.D;

        System.out.println("B.compareTo(D) = " + a1.compareTo(a2));
        System.out.println("D.compareTo(B) = " + a2.compareTo(a1));
        System.out.println("B.compareTo(B) = " + a1.compareTo(a1));

        System.out.println("B.equals(B)     = " + a1.equals(Apple.B));
        System.out.println("B.equals(D)     = " + a1.equals(a2));
        System.out.println("B.equals(MANGO) = " + a1.equals(Fruit.MANGO));

        int before = 0, after = 0;
        for (Apple a : Apple.values()) {
            if (a.compareTo(Apple.C) < 0) before++;
            if (a.compareTo(Apple.C) > 0) after++;
        }
        System.out.println("constants before C = " + before + ", constants after C = " + after);
    }
}
```

**Output:**
```
B.compareTo(D) = -2
D.compareTo(B) = 2
B.compareTo(B) = 0
B.equals(B)     = true
B.equals(D)     = false
B.equals(MANGO) = false
constants before C = 2, constants after C = 2
```

`B.compareTo(D)` gives -2 because `B` has ordinal 1 and `D` has ordinal 3. The
reverse call gives +2. The third call gives 0. `equals()` gives true only for the
same constant, and it gives false even when the other constant has a similar
looking name in a different enum.

### Conclusion

`compareTo()` orders enum constants by their declaration position and `equals()`
checks identity, and together they make enums safe to sort, search and compare.

---

## Q7. Discuss values() and value Of() methods in Enumerations with suitable examples.

*ModelSet1, Q.9(c) - 6 marks*

The printed text "value Of()" is the OCR form of `valueOf()`.

### Definition

`values()` is a static method that returns an array of all constants of an enum.
`valueOf()` is a static method that returns the constant whose name matches a
given string. Both are added by the compiler to every enum type.

### Points

1. Both methods are implicitly `public static`, so they are called as
   `EnumName.values()` and `EnumName.valueOf("NAME")`.
2. `values()` is the usual way to print all choices, fill a combo box, or validate
   user input.
3. The array follows declaration order, which is why the output of an enum loop
   looks the same on every run.
4. `values().length` gives the number of constants without hard coding it.
5. `valueOf()` is the reverse of `toString()`. Printing a constant gives its name,
   and `valueOf()` turns that name back into the constant.
6. `valueOf()` is case sensitive and throws `IllegalArgumentException` for an
   unknown name.
7. A safe pattern is to compare the input against every name from `values()`
   before calling `valueOf()`.
8. Enums can also be used in a `switch`, which is often shorter than a set of
   `if` tests on the constant.
9. The pair is heavily used in menu driven programs, where the menu text is the
   constant name and the choice comes back as a string.

### Syntax

```java
enum-type[] array = enum-type.values();
enum-type constant = enum-type.valueOf(String str);
```

### Example

```java
Month[] months = Month.values();       // 12 constants
Month m = Month.valueOf("AUG");        // m = AUG
System.out.println(m.ordinal());       // 7
```

### Program (programs/Q7/EnumValuesDiscuss.java)

```java
enum Month { JAN, FEB, MAR, APR, MAY, JUN, JUL, AUG, SEP, OCT, NOV, DEC }

public class EnumValuesDiscuss {
    public static void main(String[] args) {
        Month[] months = Month.values();
        System.out.println("Number of months = " + months.length);

        System.out.print("All constants    : ");
        for (Month m : months) {
            System.out.print(m + " ");
        }
        System.out.println();

        Month m = Month.valueOf("AUG");
        System.out.println("valueOf(\"AUG\") ordinal = " + m.ordinal());

        switch (m) {
            case DEC:
            case JAN:
            case FEB:
                System.out.println("Season is winter");
                break;
            default:
                System.out.println("Season is not winter");
        }
    }
}
```

**Output:**
```
Number of months = 12
All constants    : JAN FEB MAR APR MAY JUN JUL AUG SEP OCT NOV DEC 
valueOf("AUG") ordinal = 7
Season is not winter
```

### Conclusion

`values()` exposes the full constant list in declaration order and `valueOf()`
converts a name string back into its constant, which is exactly what a menu driven
program needs.

---

## Q8. With Syntax, explain values () and value of( ) methods.

*BCS306A11, Q.10(a) - 6 marks*

### Definition

`values()` and `valueOf()` are the two predefined methods of every enumeration.
`values()` returns an array of all constants, and `valueOf()` returns one constant
for a given name. Both are declared by the compiler inside the enum class.

### General form (syntax)

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
```

Declaration and use together:

```java
enum Direction { NORTH, EAST, SOUTH, WEST }

Direction[] dirs = Direction.values();      // array of 4 constants
Direction d = Direction.valueOf("SOUTH");   // one constant
```

### Points

1. `enum-type` in the signature is the name of the enum itself, so `values()` on
   `Direction` returns `Direction[]`.
2. The return type is an array, not a list, so `length` and the index operator
   work directly.
3. `values()` can be used in an enhanced `for` loop without any index variable.
4. `valueOf()` takes exactly one `String` argument and returns one constant.
5. The string must be the exact constant name. Spaces and lower case letters are
   not accepted.
6. `valueOf()` throws `IllegalArgumentException` when the name is not found, and
   `NullPointerException` when the argument is `null`.
7. You cannot declare these methods yourself with the same signature. The
   compiler already provides them and will report a duplicate method error.
8. There is also a two argument form, `Enum.valueOf(Class<T>, String)`, used by
   library code, but the one argument form is what programs normally call.
9. These methods exist only for enums, not for ordinary classes.

### Program (programs/Q8/EnumSyntaxDemo.java)

```java
enum Direction { NORTH, EAST, SOUTH, WEST }

public class EnumSyntaxDemo {
    public static void main(String[] args) {
        // general form: enum-type[] array = enum-type.values();
        Direction[] dirs = Direction.values();
        System.out.println("values() length = " + dirs.length);

        // general form: enum-type constant = enum-type.valueOf("NAME");
        Direction d = Direction.valueOf("SOUTH");
        System.out.println("valueOf gives " + d + " at index " + d.ordinal());

        System.out.println("First constant = " + dirs[0]);
        System.out.println("Last constant  = " + dirs[dirs.length - 1]);
    }
}
```

**Output:**
```
values() length = 4
valueOf gives SOUTH at index 2
First constant = NORTH
Last constant  = WEST
```

The program uses both general forms exactly as written above. `values()` gives the
array, and `dirs[dirs.length - 1]` reaches the last constant without knowing its
name.

### Conclusion

The syntax is short: `enum-type[] a = enum-type.values()` for the whole list and
`enum-type c = enum-type.valueOf("NAME")` for one constant.

---

## Q9. Summarize the type wrappers supported in Java.

*Dec2023-Jan2024, Q.10(a) - 6 marks*

### Definition

A type wrapper is a class that encapsulates one primitive value inside an object.
Java provides eight wrapper classes, one for each primitive type, all in the
`java.lang` package, so no import is needed.

### The eight wrappers

| Primitive | Wrapper | Constructor (old form) | Value method |
|---|---|---|---|
| byte | `Byte` | `Byte(byte b)` | `byteValue()` |
| short | `Short` | `Short(short s)` | `shortValue()` |
| int | `Integer` | `Integer(int i)` | `intValue()` |
| long | `Long` | `Long(long l)` | `longValue()` |
| float | `Float` | `Float(float f)` | `floatValue()` |
| double | `Double` | `Double(double d)` | `doubleValue()` |
| char | `Character` | `Character(char c)` | `charValue()` |
| boolean | `Boolean` | `Boolean(boolean b)` | `booleanValue()` |

### Points

1. Six of them, `Byte`, `Short`, `Integer`, `Long`, `Float` and `Double`, extend
   `java.lang.Number`. `Character` and `Boolean` do not.
2. `Number` declares the six conversion methods `byteValue()`, `shortValue()`,
   `intValue()`, `longValue()`, `floatValue()` and `doubleValue()`, so any numeric
   wrapper can be converted into any numeric primitive.
3. `Character` offers character helpers such as `isDigit()`, `isLetter()`,
   `isUpperCase()`, `toUpperCase()` and `toLowerCase()`.
4. `Boolean` offers `booleanValue()`, `parseBoolean()` and the constants
   `TRUE` and `FALSE`.
5. Wrapper classes are `final` and their objects are immutable, so the value inside
   never changes after the object is built.
6. Each numeric wrapper carries `MAX_VALUE` and `MIN_VALUE`, which saves the
   programmer from remembering the limits of each type.
7. The constructors are deprecated since Java 9. The correct modern way is
   `Integer.valueOf(100)`, which may reuse a cached object.
8. Wrappers are required by generics and by the collections framework, because
   both work with objects only.
9. A wrapper reference may be `null`, which is useful for an unknown value but
   dangerous if it is unboxed without a check.

### Syntax

```java
Integer iOb = Integer.valueOf(100);   // int into a wrapper
int i = iOb.intValue();               // wrapper back into int
```

### Program (programs/Q9/TypeWrappersSummary.java)

```java
public class TypeWrappersSummary {
    public static void main(String[] args) {
        Byte b = Byte.valueOf((byte) 12);
        Short s = Short.valueOf((short) 32000);
        Integer i = Integer.valueOf(2000000);
        Long l = Long.valueOf(9000000000L);
        Float f = Float.valueOf(3.25f);
        Double d = Double.valueOf(99.99);
        Character c = Character.valueOf('J');
        Boolean bool = Boolean.valueOf(true);

        System.out.println("Byte      : " + b);
        System.out.println("Short     : " + s);
        System.out.println("Integer   : " + i);
        System.out.println("Long      : " + l);
        System.out.println("Float     : " + f);
        System.out.println("Double    : " + d);
        System.out.println("Character : " + c);
        System.out.println("Boolean   : " + bool);
        System.out.println("int range : " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("char range: " + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE);
    }
}
```

**Output:**
```
Byte      : 12
Short     : 32000
Integer   : 2000000
Long      : 9000000000
Float     : 3.25
Double    : 99.99
Character : J
Boolean   : true
int range : -2147483648 to 2147483647
char range: 0 to 65535
```

### Conclusion

Java has eight type wrappers, one per primitive, and each one stores a primitive as
an object and offers conversion methods plus useful limits and helpers.

---

## Q10. Explain the use of Type wrappers in Java with example.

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

## Q11. Explain about type wrappers and auto boxing.

*Dec2024-Jan2025, Q.10(b) - 10 marks*

### Definition

A type wrapper is a class that encapsulates a primitive value inside an object.
Java has eight of them: `Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`,
`Character` and `Boolean`.

Boxing is the process of putting a primitive value inside a wrapper object.
Unboxing is the process of taking the value back out. Since JDK 5 both happen
automatically, and that is called auto-boxing and auto-unboxing.

### Part 1: type wrappers

1. All eight wrappers sit in `java.lang` and are `final` and immutable.
2. The six numeric ones extend `Number`, which declares `byteValue()`,
   `shortValue()`, `intValue()`, `longValue()`, `floatValue()` and
   `doubleValue()`.
3. `Character` and `Boolean` are separate, because they are not numbers.
4. Each wrapper has a constructor and a `valueOf()` factory. The constructors are
   deprecated since Java 9, so `Integer.valueOf(100)` is the correct call today.
5. Wrappers are needed by generics and collections, which accept objects only.
6. They provide parsing methods, formatting methods and limit constants.
7. They allow `null`, which a primitive cannot hold.

| Wrapper | Constructor form | Value method | Extra use |
|---|---|---|---|
| `Character` | `Character(char ch)` | `charValue()` | `isDigit()`, `toUpperCase()` |
| `Boolean` | `Boolean(boolean b)`, `Boolean(String s)` | `booleanValue()` | `parseBoolean()` |
| `Byte` | `Byte(byte b)` | `byteValue()` | `MAX_VALUE`, `MIN_VALUE` |
| `Short` | `Short(short s)` | `shortValue()` | `MAX_VALUE`, `MIN_VALUE` |
| `Integer` | `Integer(int i)` | `intValue()` | `parseInt()`, `toBinaryString()` |
| `Long` | `Long(long l)` | `longValue()` | `parseLong()` |
| `Float` | `Float(float f)` | `floatValue()` | `isNaN()`, `MAX_VALUE` |
| `Double` | `Double(double d)` | `doubleValue()` | `parseDouble()`, `MAX_VALUE` |

### Part 2: boxing and auto-boxing

Old style, written by hand:

```java
Integer iOb = Integer.valueOf(100);   // boxing
int i = iOb.intValue();               // unboxing
```

New style, done by the compiler:

```java
Integer iOb = 100;    // auto-boxing, compiler inserts Integer.valueOf(100)
int i = iOb;          // auto-unboxing, compiler inserts iOb.intValue()
```

### Points

1. Auto-boxing converts a primitive into its wrapper automatically. Auto-unboxing
   does the opposite.
2. The compiler inserts `valueOf()` and `xxxValue()` calls, so the bytecode is the
   same as the manual version.
3. It works in assignments, method arguments, method return values, expressions,
   array initialisers, `switch` and conditions.
4. It removes a lot of boring code and prevents the small mistakes that manual
   boxing used to cause.
5. It is essential for generics, because a type parameter can never be a
   primitive.
6. Small values are cached. `Integer.valueOf()` returns the same object for values
   from -128 to 127, so `==` happens to work there and fails outside that range.
   Always use `equals()` to compare wrapper values.
7. Unboxing a `null` wrapper throws `NullPointerException`, so a check is needed
   when a wrapper may be null.
8. When a method is overloaded, Java prefers widening a primitive over boxing it.
   For an `int` argument, `f(long)` is chosen before `f(Integer)`.

### Syntax

```java
Integer iOb = 100;    // auto-boxing
int i = iOb;          // auto-unboxing
iOb++;                // unbox, increment, box again
```

### Program (programs/Q11/TypeWrappersAndAutobox.java)

```java
public class TypeWrappersAndAutobox {
    public static void main(String[] args) {
        // old style: boxing and unboxing done by hand
        Integer manual = Integer.valueOf(100);
        int x = manual.intValue();

        // new style: Java does it automatically
        Integer auto = 200;
        int y = auto;

        System.out.println("manually boxed value   : " + manual);
        System.out.println("manually unboxed value : " + x);
        System.out.println("auto boxed value       : " + auto);
        System.out.println("auto unboxed value     : " + y);
        System.out.println("used in expression     : " + (auto + 50));
    }
}
```

**Output:**
```
manually boxed value   : 100
manually unboxed value : 100
auto boxed value       : 200
auto unboxed value     : 200
used in expression     : 250
```

### Conclusion

Type wrappers give primitives an object form, and auto-boxing plus auto-unboxing
let the programmer move between the two forms without writing `valueOf()` and
`intValue()` by hand.

---

## Q12. List and Discuss the Numeric type wrappers methods.

*BCS306A11, Q.10(b) - 6 marks*

### Definition

The numeric type wrappers are `Byte`, `Short`, `Integer`, `Long`, `Float` and
`Double`. All six extend `java.lang.Number`, and each one provides methods to take
the value out in any numeric form, to parse text, and to read the limits of the
type.

### The methods

| Method | Belongs to | What it does |
|---|---|---|
| `byteValue()` | `Number` | returns the value as a `byte` |
| `shortValue()` | `Number` | returns the value as a `short` |
| `intValue()` | `Number` | returns the value as an `int` |
| `longValue()` | `Number` | returns the value as a `long` |
| `floatValue()` | `Number` | returns the value as a `float` |
| `doubleValue()` | `Number` | returns the value as a `double` |
| `parseInt(String)` | `Integer` | converts text into an `int` |
| `parseDouble(String)` | `Double` | converts text into a `double` |
| `toString()` | all | returns the value as text |
| `toBinaryString(int)` | `Integer` | binary form of a number |
| `toHexString(int)` | `Integer` | hexadecimal form of a number |
| `compare(a, b)` | all | returns negative, zero or positive |
| `equals(Object)` | all | compares two wrapper values |
| `MAX_VALUE`, `MIN_VALUE` | all | largest and smallest value of the type |
| `valueOf(String)` | all | builds a wrapper from text |

### Points

1. The six `xxxValue()` methods are declared in `Number`, so they are common to
   all numeric wrappers and one object can give its value in any numeric type.
2. A conversion to a smaller type may lose data. `Double.valueOf(45.67).intValue()`
   gives 45, because the fraction is dropped, not rounded.
3. `parseInt()` and `parseDouble()` are `static`, so they are called on the class
   name, and they throw `NumberFormatException` when the text is not a number.
4. `toString()` gives the same text that printing the object gives, because
   printing calls `toString()`.
5. `toBinaryString()`, `toHexString()` and `toOctalString()` are handy in digital
   logic and debugging work.
6. `compare(a, b)` is a static method added in Java 7 and returns -1, 0 or 1. It
   is safer than subtracting two numbers.
7. `equals()` compares the stored values, while `==` compares references, so
   `equals()` is the correct choice for wrapper objects.
8. `MAX_VALUE` and `MIN_VALUE` are `static final` constants, for example
   `Integer.MAX_VALUE` is 2147483647 and `Integer.MIN_VALUE` is -2147483648.
9. `Float` and `Double` add `isNaN()` and `isInfinite()`, which help when a
   calculation produces an invalid or endless result.

### Syntax

```java
Integer iOb = Integer.valueOf(100);
int i = iOb.intValue();               // value method
int n = Integer.parseInt("250");      // text to int
System.out.println(Integer.MAX_VALUE);
```

### Program (programs/Q12/NumericWrapperMethods.java)

```java
public class NumericWrapperMethods {
    public static void main(String[] args) {
        Integer iOb = Integer.valueOf(100);

        System.out.println("intValue()    : " + iOb.intValue());
        System.out.println("doubleValue() : " + iOb.doubleValue());
        System.out.println("byteValue()   : " + iOb.byteValue());
        System.out.println("toString()    : " + iOb.toString());
        System.out.println("MAX_VALUE     : " + Integer.MAX_VALUE);
        System.out.println("MIN_VALUE     : " + Integer.MIN_VALUE);
        System.out.println("parseInt()    : " + Integer.parseInt("250"));
        System.out.println("compare(10,20): " + Integer.compare(10, 20));
        System.out.println("equals()      : " + Integer.valueOf(5).equals(Integer.valueOf(5)));

        Double dOb = Double.valueOf(45.67);
        System.out.println("doubleValue() : " + dOb.doubleValue());
        System.out.println("intValue()    : " + dOb.intValue());

        Long lOb = Long.valueOf(7000L);
        System.out.println("longValue()   : " + lOb.longValue());
        System.out.println("floatValue()  : " + lOb.floatValue());
    }
}
```

**Output:**
```
intValue()    : 100
doubleValue() : 100.0
byteValue()   : 100
toString()    : 100
MAX_VALUE     : 2147483647
MIN_VALUE     : -2147483648
parseInt()    : 250
compare(10,20): -1
equals()      : true
doubleValue() : 45.67
intValue()    : 45
longValue()   : 7000
floatValue()  : 7000.0
```

Notice the two lines for `Double`. `doubleValue()` keeps the fraction and
`intValue()` throws it away, which is the behaviour to remember in an exam.

### Conclusion

The numeric wrappers share the six `xxxValue()` methods from `Number` and add
parsing, formatting, comparison and limit constants of their own.

---

## Q13. Develop a Java program for automatic conversion of wrapper class type into corresponding primitive type that demonstrates unboxing.

*Dec2023-Jan2024, Q.9(c) - 8 marks*

### Definition

Unboxing is the process of extracting the primitive value that is stored inside a
type wrapper object. When the compiler does this automatically it is called
auto-unboxing, and it has been available since JDK 5. Before that, every extraction
needed an explicit call such as `iOb.intValue()`.

### Points

1. Auto-unboxing is the reverse of auto-boxing. Boxing goes from primitive to
   object, unboxing goes from object to primitive.
2. The compiler inserts the matching `xxxValue()` call, for example `intValue()`
   for `Integer` and `charValue()` for `Character`.
3. Unboxing happens in assignment, in arithmetic, in comparison, in method
   arguments, in method returns and in conditions.
4. It is needed because operators like `+` and `>` work on primitives only. When
   both sides are wrapper objects, Java unboxes them first.
5. A wrapper can be unboxed into a wider primitive directly, for example an
   `Integer` object can be assigned to a `long` or `double` variable.
6. Unboxing a `null` wrapper throws `NullPointerException`. This is the most common
   mistake with wrappers.
7. The manual form `iOb.intValue()` still works and is useful when you want the
   conversion to be visible in the code.
8. The wrapper object itself is not changed by unboxing, because wrapper objects
   are immutable.

### Syntax

```java
Integer iOb = Integer.valueOf(500);
int i = iOb;               // auto-unboxing
int j = iOb.intValue();    // manual unboxing
```

### Example

```java
Double dOb = Double.valueOf(9.75);
double d = dOb;            // d = 9.75
```

### Program (programs/Q13/UnboxingDemo.java)

```java
public class UnboxingDemo {
    public static void main(String[] args) {
        Integer iOb = Integer.valueOf(500);
        Double dOb = Double.valueOf(9.75);
        Character cOb = Character.valueOf('K');
        Boolean bOb = Boolean.valueOf(true);

        int i = iOb;
        double d = dOb;
        char c = cOb;
        boolean b = bOb;

        System.out.println("Integer   " + iOb + " -> int     " + i);
        System.out.println("Double    " + dOb + " -> double  " + d);
        System.out.println("Character " + cOb + " -> char    " + c);
        System.out.println("Boolean   " + bOb + " -> boolean " + b);

        int old = iOb.intValue();
        System.out.println("intValue() gives " + old);

        int sum = iOb + 20;
        System.out.println("after adding 20  " + sum);
    }
}
```

**Output:**
```
Integer   500 -> int     500
Double    9.75 -> double  9.75
Character K -> char    K
Boolean   true -> boolean true
intValue() gives 500
after adding 20  520
```

Four different wrapper types are unboxed here. In every case the object on the
left of the assignment is turned into the primitive on the right by the compiler,
with no method call written by the programmer. The `intValue()` line shows the old
manual way, and the last line shows unboxing inside an expression.

### Conclusion

Unboxing takes the primitive back out of a wrapper object, and since JDK 5 the
compiler does it automatically wherever a primitive is needed.

---

## Q14. Explain Autoboxing/Unboxing that occurs in expressions and operators.

*Dec2023-Jan2024, Q.10(b) - 6 marks*

### Definition

Auto-boxing is the automatic wrapping of a primitive into its wrapper class.
Auto-unboxing is the automatic unwrapping of a wrapper back into its primitive.
Inside an expression the compiler unboxes the operands, applies the operator, and
boxes the result again if it is assigned to a wrapper.

### Points

1. Arithmetic operators such as `+`, `-`, `*` and `/` work on primitives, so both
   wrapper operands are unboxed first.
2. The result of the arithmetic is a primitive. It is boxed again only if it is
   stored in a wrapper variable.
3. The increment and decrement operators work on wrappers. `++iOb` means unbox,
   add one, and box the new value.
4. Compound assignment works too. `iOb += 5` is unbox, add, box.
5. Comparison operators unbox both sides, so `iOb > 150` is legal for an `Integer`.
6. A boolean expression can be stored in a `Boolean`, because the `boolean` result
   is boxed automatically.
7. Mixed wrapper types are unboxed and then promoted by the usual numeric rules.
   `Integer` plus `Double` gives a `double`.
8. The ternary operator can return a wrapper when both branches are compatible.
9. Two cautions. First, unboxing a `null` wrapper throws `NullPointerException`.
   Second, `==` between two wrapper objects compares references, not values, so
   `equals()` must be used for value comparison.

### Syntax

```java
Integer iOb = 100;        // auto-boxing in assignment
iOb++;                    // unbox, add 1, box
Integer r = iOb * 2;      // unbox, multiply, box the result
boolean b = iOb > 50;     // unbox, compare
```

### Example

```java
Integer iOb = 100;
++iOb;                       // iOb is 101
Integer iOb2 = iOb + (iOb / 3);   // 101 + 33 = 134
```

### Program (programs/Q14/AutoboxExpressions.java)

```java
public class AutoboxExpressions {
    public static void main(String[] args) {
        Integer iOb = 100;
        System.out.println("start         : " + iOb);

        ++iOb;
        System.out.println("after ++iOb   : " + iOb);

        Integer iOb2 = iOb + (iOb / 3);
        System.out.println("iOb + iOb/3   : " + iOb2);

        iOb *= 2;
        System.out.println("after iOb *= 2: " + iOb);

        int i = iOb + 5;
        System.out.println("mixed with int: " + i);

        if (iOb > 150) {
            System.out.println("iOb is greater than 150");
        }
    }
}
```

**Output:**
```
start         : 100
after ++iOb   : 101
iOb + iOb/3   : 134
after iOb *= 2: 202
mixed with int: 207
iOb is greater than 150
```

This is the same calculation that the textbook uses, so the numbers 101 and 134 are
worth remembering. `iOb * 2` gives 202 because `++` and `*=` already changed the
object step by step, and every step was an unbox, an operation and a box.

### Conclusion

In expressions and with operators, Java unboxes the wrapper operands, performs the
operation on primitives, and boxes the result again when it is stored in a wrapper.

---

## Q15. Explain the concept of autoboxing/unboxing in expressions and methods.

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

## Q16. What is Autoboxing? Write a Java Program that demonstrates autoboxing/unboxing occurs inside expressions.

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

## Q17. Implement Java code to demonstrate auto-boxing and auto-unboxing of type wrappers.

*JuneJuly2025-Makeup, Q.9(c) - 10 marks*

### Definition

Auto-boxing wraps a primitive into its type wrapper automatically. Auto-unboxing
takes the primitive back out of the wrapper automatically. Both are compiler
features added in JDK 5, and both work with all eight wrapper classes.

### Points

1. Boxing before JDK 5 needed `Integer.valueOf(10)` or `new Integer(10)`.
   Unboxing needed `iOb.intValue()`.
2. Since JDK 5 the compiler inserts those calls wherever the types do not match.
3. Auto-boxing works in a single variable, in an array initialiser, in a method
   argument and in a return statement.
4. Auto-unboxing works in arithmetic, in comparisons, in assignments to
   primitives and in `switch`.
5. An array of wrappers can be filled with plain numbers, and a `for` loop can add
   them into a primitive total.
6. Mixed wrapper types are unboxed and then promoted, so `Integer` plus `Double`
   gives a `double`.
7. The result of an expression is boxed only if it is stored in a wrapper.
8. Values in the range -128 to 127 are cached for `Integer`, `Short`, `Byte`,
   `Long` and `Character`, so `==` is unreliable for wrapper comparison.
9. Unboxing `null` throws `NullPointerException`. This is the main risk of the
   feature.

### Syntax

```java
Integer[] nums = {10, 20, 30};   // auto-boxing in an array
int total = 0;
for (Integer n : nums) total = total + n;   // auto-unboxing

Double price = 99.5;      // auto-boxing
double gst = price * 0.18;   // auto-unboxing in an expression
Double bill = price + gst;   // result auto-boxed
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

Three different wrappers are used here. The array of `Integer` is filled with plain
numbers, the loop unboxes each one to add it into an `int`, and the `Double` lines
show unboxing, arithmetic and boxing in two statements. The `Character` line shows
that a wrapper object can be passed straight to a static helper method, which
unboxes it.

### Conclusion

Auto-boxing and auto-unboxing work with every wrapper class and in every context
where a primitive and an object type meet, and the compiler writes the conversion
code.

---

## Q18. Explain autoboxing / unboxing in expressions.

*Dec2025-Jan2026, Q.10(c) - 6 marks*

### Definition

Autoboxing is the automatic wrapping of a primitive into a wrapper object.
Unboxing is the automatic unwrapping of a wrapper object into a primitive. In an
expression the compiler unboxes the operands, applies the operator, and boxes the
result only if it is assigned to a wrapper.

### Points

1. Arithmetic operators need primitives, so wrapper operands are unboxed before
   the operation.
2. The result of the arithmetic is a primitive value.
3. That result is boxed again when it is stored in a wrapper variable.
4. `++` and `--` work on wrappers. The compiler unboxes, changes the value by one,
   and boxes the new value.
5. Compound operators like `+=`, `-=` and `*=` also work, with the same unbox and
   box steps.
6. Comparison and logical operators unbox their operands and produce a `boolean`,
   which can be boxed into a `Boolean`.
7. The ternary operator returns a wrapper when both branches fit the wrapper type.
8. Mixed wrapper types are unboxed and promoted by the normal numeric rules, so
   `Integer` plus `Double` gives a `double`.
9. Unboxing a `null` wrapper throws `NullPointerException`, so a wrapper that may
   be null must be checked before it is used in an expression.

### Syntax

```java
Integer iOb = 10;
iOb++;                 // unbox, increment, box
iOb += 5;              // unbox, add, box
Integer res = iOb * 2; // unbox, multiply, box
boolean b = res > 25;  // unbox, compare
```

### Example

```java
Integer iOb = 10;
iOb++;                       // 11
Integer res = iOb * 2;       // 22
```

### Program (programs/Q18/AutoboxExprOperators.java)

```java
public class AutoboxExprOperators {
    public static void main(String[] args) {
        Integer iOb = 10;

        iOb++;
        System.out.println("after iOb++  : " + iOb);

        iOb += 5;
        System.out.println("after iOb += 5: " + iOb);

        Integer res = iOb * 2;
        System.out.println("iOb * 2      : " + res);

        boolean bigger = res > 25;
        System.out.println("res > 25     : " + bigger);

        Integer small = (res > 25) ? res : 0;
        System.out.println("ternary      : " + small);

        iOb--;
        System.out.println("after iOb--  : " + iOb);
    }
}
```

**Output:**
```
after iOb++  : 11
after iOb += 5: 16
iOb * 2      : 32
res > 25     : true
ternary      : 32
after iOb--  : 15
```

The output steps through the whole idea: 10 becomes 11 after `++`, becomes 16 after
`+= 5`, and the multiplication gives 32. The comparison and the ternary line show
that a `boolean` and a chosen value can both be boxed without any explicit call.

### Conclusion

In an expression Java unboxes the wrapper operands, runs the operator on plain
values, and boxes the result when it is stored back into a wrapper.

---

## Q19. Explain auto-boxing/unboxing in expressions.

*ModelSet1, Q.10(c) - 6 marks*

### Definition

Auto-boxing is the automatic conversion of a primitive into its wrapper class.
Auto-unboxing is the automatic conversion of a wrapper object back into its
primitive. When wrappers appear in an expression, Java unboxes them, does the
arithmetic with primitives, and boxes the answer if the answer is kept in a
wrapper.

### Points

1. The compiler inserts the conversion calls, so the source code has no
   `valueOf()` or `intValue()`.
2. Unboxing happens before the operator runs, because operators are defined for
   primitives.
3. Boxing of the result happens only when the result is assigned to a wrapper. A
   result assigned to a primitive stays primitive.
4. When the two operands have different wrapper types, both are unboxed and the
   usual numeric promotion applies. `Integer` and `Double` give a `double`.
5. Division follows the operand types. `Integer / 2` is integer division, so 5
   divided by 2 gives 2, not 2.5.
6. Comparison operators unbox and return a `boolean`, which is not boxed unless it
   is stored in a `Boolean`.
7. A wrapper that holds `null` cannot be unboxed. Doing so throws
   `NullPointerException`.
8. `==` between two wrappers compares references, so `equals()` must be used when
   the values are what matter.
9. This feature is what allows generics and collections to work with numbers.

### Syntax

```java
Integer iOb = 5;
Double dOb = 2.5;
double total = iOb + dOb;   // both unboxed, result is double
Double boxed = iOb + dOb;   // result boxed into Double
```

### Program (programs/Q19/AutoboxExpressionsDemo.java)

```java
public class AutoboxExpressionsDemo {
    public static void main(String[] args) {
        Integer iOb = 5;
        Double dOb = 2.5;

        double total = iOb + dOb;
        System.out.println("iOb + dOb   : " + total);

        Double boxed = iOb + dOb;
        System.out.println("boxed result: " + boxed);

        Integer half = iOb / 2;
        System.out.println("iOb / 2     : " + half);

        System.out.println("iOb * dOb   : " + (iOb * dOb));
        System.out.println("dOb > iOb   : " + (dOb > iOb));
    }
}
```

**Output:**
```
iOb + dOb   : 7.5
boxed result: 7.5
iOb / 2     : 2
iOb * dOb   : 12.5
dOb > iOb   : false
```

Two lines give 7.5 and two give something else, which is the point of the example.
`iOb + dOb` is 7.5 because both wrappers are unboxed and the `int` is promoted to
`double`. `iOb / 2` gives 2 because both operands are integers, so the division
drops the fraction before any boxing happens.

### Conclusion

In expressions the wrapper objects are unboxed first, the arithmetic follows the
normal primitive rules, and the result is boxed only if it is stored in a wrapper.

---

## Q20. Write a program to demonstrate the following: (i) A type wrapper (ii) Autoboxing/Unboxing

*BCS306A11, Q.10(c) - 8 marks*

### Definition

A type wrapper is a class that stores one primitive value inside an object, such
as `Integer` for `int`. Boxing puts a primitive into a wrapper, unboxing takes it
out again, and since JDK 5 both are done automatically by the compiler.

### Points

1. `Integer.valueOf(75)` creates a wrapper object that holds 75.
2. `getClass().getName()` shows that the object really belongs to
   `java.lang.Integer`, which proves it is an object and not a primitive.
3. `intValue()` is the manual way to take the value out.
4. `Integer auto = 75` is auto-boxing. The compiler adds `valueOf()` for you.
5. `int plain = auto` is auto-unboxing. The compiler adds `intValue()` for you.
6. A wrapper object can be used directly in arithmetic, as `auto + 25` shows.
7. Wrapper objects are immutable, so `auto + 25` makes a new value and leaves
   `auto` unchanged.
8. The two features together are what allow primitives to be stored in generics
   and collections.

### Syntax

```java
Integer iOb = Integer.valueOf(75);   // type wrapper, manual boxing
Integer auto = 75;                   // auto-boxing
int plain = auto;                    // auto-unboxing
```

### Program (programs/Q20/TypeWrapperAndBoxing.java)

```java
public class TypeWrapperAndBoxing {
    public static void main(String[] args) {
        // (i) a type wrapper
        Integer iOb = Integer.valueOf(75);
        System.out.println("(i) wrapper object : " + iOb);
        System.out.println("    class name     : " + iOb.getClass().getName());
        System.out.println("    intValue()     : " + iOb.intValue());

        // (ii) autoboxing and unboxing
        Integer auto = 75;
        int plain = auto;
        System.out.println("(ii) autoboxed     : " + auto);
        System.out.println("     auto-unboxed  : " + plain);
        System.out.println("     auto + 25     : " + (auto + 25));
    }
}
```

**Output:**
```
(i) wrapper object : 75
    class name     : java.lang.Integer
    intValue()     : 75
(ii) autoboxed     : 75
     auto-unboxed  : 75
     auto + 25     : 100
```

Part (i) builds the wrapper with `valueOf()` and reads it back with `intValue()`.
Part (ii) does the same two steps with no method calls at all, which is exactly
what auto-boxing and auto-unboxing mean.

### Conclusion

A type wrapper holds a primitive as an object, and autoboxing plus unboxing move
values between the primitive form and the wrapper form without any manual calls.

---

## Q21. Autoboxing and unboxing of Boolean and Character values

*Syllabus sub topic, not printed as a separate question in these eight papers*

The papers ask about autoboxing in general terms, and this sub topic is listed in
the syllabus, so it is worth a short separate answer. The idea is the same as for
numbers, but the wrapper classes are `Boolean` and `Character`, and neither one
extends `Number`.

### Definition

Auto-boxing a `boolean` means converting it into a `Boolean` object automatically.
Auto-boxing a `char` means converting it into a `Character` object automatically.
Auto-unboxing does the reverse for each of them.

### Points

1. `Boolean` and `Character` are wrappers but not `Number` subclasses, so they have
   no `intValue()` or `doubleValue()`.
2. Their value methods are `booleanValue()` and `charValue()`.
3. Auto-boxing works the same way. `Boolean b = true` and `Character c = 'x'` need
   no method call.
4. Auto-unboxing works in conditions and in arithmetic. `if (b)` unboxes the
   `Boolean` before the test.
5. A `Character` can be unboxed and used in arithmetic, because a `char` is a
   numeric type. `ch + 1` gives the next character code.
6. `Character` has useful static helpers: `isDigit()`, `isLetter()`,
   `isUpperCase()`, `isWhitespace()`, `toUpperCase()` and `toLowerCase()`.
7. `Boolean.valueOf("false")` builds a `Boolean` from text. Any string other than
   `"true"`, in any case, gives `false`.
8. `Boolean` also has the constants `Boolean.TRUE` and `Boolean.FALSE`, and both are
   cached objects, so `Boolean.valueOf(true) == Boolean.TRUE` is true.
9. Unboxing a `null` `Boolean` or `Character` throws `NullPointerException`, just
   like the numeric wrappers.

### Syntax

```java
Boolean flag = true;      // auto-boxing
Character ch = 'x';       // auto-boxing
boolean b = flag;         // auto-unboxing
char c = ch;              // auto-unboxing
```

### Program (programs/Q21/BooleanCharacterBoxing.java)

```java
public class BooleanCharacterBoxing {
    public static void main(String[] args) {
        Boolean flag = true;
        Character ch = 'x';

        boolean plainFlag = flag;
        char plainCh = ch;

        System.out.println("flag      : " + flag);
        System.out.println("plainFlag : " + plainFlag);
        System.out.println("ch        : " + ch);
        System.out.println("plainCh   : " + plainCh);

        Boolean fromText = Boolean.valueOf("false");
        System.out.println("valueOf(\"false\") : " + fromText);

        Character upper = Character.valueOf((char) (ch - 32));
        System.out.println("uppercase : " + upper);
        System.out.println("isLetter  : " + Character.isLetter(ch));
        System.out.println("flag && !fromText : " + (flag && !fromText));
    }
}
```

**Output:**
```
flag      : true
plainFlag : true
ch        : x
plainCh   : x
valueOf("false") : false
uppercase : X
isLetter  : true
flag && !fromText : true
```

The `uppercase` line is the interesting one. `ch` is a `Character` object, so it is
unboxed to a `char`, 32 is subtracted from the character code, the result is cast
back to `char`, and then boxed into a new `Character` for the variable `upper`.
That single line uses unboxing, arithmetic and boxing together.

### Conclusion

`Boolean` and `Character` follow the same autoboxing rules as the numeric
wrappers, but they expose `booleanValue()` and `charValue()` instead of the
`Number` conversion methods.

---

## Q22. Explain a simple generics example (generic class with one type parameter)

*Syllabus topic, not printed in these eight papers*

### Definition

Generics means writing a class, interface or method in terms of a type parameter
instead of a fixed type. The type is supplied later, when the class is used. A
generic class is declared with a type parameter list in angle brackets, as in
`class Gen<T>`, and the actual type is given at the object creation, as in
`Gen<Integer>`.

Generics came in with JDK 5. Before that, a general purpose class had to store
`Object` references and every read needed a cast.

### Points

1. `T` is a type parameter, a placeholder for a real type. The real type is called
   the type argument.
2. The same class can be used with `Integer`, `String`, `Double` and so on, and
   each use is checked at compile time.
3. Type safety is the biggest gain. `Gen<String>` cannot be assigned to
   `Gen<Integer>`, so a wrong type is caught while compiling, not at run time.
4. No cast is needed on the way out, because `getOb()` already returns the right
   type.
5. A type argument must be a reference type. `Gen<int>` is illegal, which is
   exactly why autoboxing matters.
6. The diamond operator `<>` lets the compiler work out the type argument from the
   left side, as in `new Gen<>(88)`.
7. Generic type information is removed at compile time. This is called type
   erasure, and it is the reason the old non generic code still runs.
8. Inside the class, the type parameter behaves like a normal type: it can be a
   field type, a parameter type and a return type.
9. Common type parameter letters are `T` for type, `E` for element, `K` for key and
   `V` for value.

### Syntax

```java
class Gen<T> {
    T ob;                 // field of type T
    Gen(T o) { ob = o; }  // constructor takes T
    T getOb() { return ob; }
}

Gen<Integer> iOb = new Gen<>(88);
Gen<String> strOb = new Gen<>("Generics Test");
```

### Program (programs/Q22/SimpleGenericsDemo.java)

```java
class Gen<T> {
    T ob;

    Gen(T o) {
        ob = o;
    }

    T getOb() {
        return ob;
    }

    void showType() {
        System.out.println("Type of T is " + ob.getClass().getName());
    }
}

public class SimpleGenericsDemo {
    public static void main(String[] args) {
        Gen<Integer> iOb = new Gen<>(88);
        iOb.showType();
        int v = iOb.getOb();
        System.out.println("value : " + v);

        Gen<String> strOb = new Gen<>("Generics Test");
        strOb.showType();
        String s = strOb.getOb();
        System.out.println("value : " + s);
    }
}
```

**Output:**
```
Type of T is java.lang.Integer
value : 88
Type of T is java.lang.String
value : Generics Test
```

The two `showType()` calls print different class names from the same class. That is
the whole idea of generics: one class body, many type arguments, and the type is
known at compile time. The `int v = iOb.getOb();` line needs no cast, while the old
`Object` version would have needed `(Integer) iOb.getOb()`.

### Conclusion

A simple generic class puts a type parameter in angle brackets, and the same class
then works with any reference type while the compiler checks every use.

---

## Q23. Explain a generic class with two type parameters

*Syllabus topic, not printed in these eight papers*

### Definition

A generic class can declare more than one type parameter. The list goes inside one
pair of angle brackets and the parameters are separated by commas, as in
`class TwoGen<T, V>`. Each parameter is independent, and each gets its own type
argument when an object is created.

### Points

1. The declaration is `class TwoGen<T, V>`, and the use is
   `TwoGen<Integer, String>`.
2. The order of the type arguments must match the order of the type parameters.
3. Each parameter can be used as a field type, a parameter type or a return type.
4. The parameters are independent, so `TwoGen<Integer, String>` and
   `TwoGen<String, Double>` are both fine.
5. The diamond operator works here too. `new TwoGen<>(88, "Generics")` infers both
   types from the arguments.
6. Two parameters are useful for a pair, a key and value, a result with a status,
   or a coordinate with two different types.
7. `getOb1()` returns `T` and `getOb2()` returns `V`, so the caller gets the exact
   types back with no cast.
8. The two parameters may be bounded separately, for example
   `<T extends Number, V extends Comparable<V>>`.
9. Erasure removes both parameters at compile time, so the runtime sees plain
   `Object` fields.

### Syntax

```java
class TwoGen<T, V> {
    T ob1;
    V ob2;
    TwoGen(T o1, V o2) { ob1 = o1; ob2 = o2; }
    T getOb1() { return ob1; }
    V getOb2() { return ob2; }
}

TwoGen<Integer, String> tg = new TwoGen<>(88, "Generics");
```

### Program (programs/Q23/TwoTypeParams.java)

```java
class TwoGen<T, V> {
    T ob1;
    V ob2;

    TwoGen(T o1, V o2) {
        ob1 = o1;
        ob2 = o2;
    }

    void showTypes() {
        System.out.println("Type of T is " + ob1.getClass().getName());
        System.out.println("Type of V is " + ob2.getClass().getName());
    }

    T getOb1() {
        return ob1;
    }

    V getOb2() {
        return ob2;
    }
}

public class TwoTypeParams {
    public static void main(String[] args) {
        TwoGen<Integer, String> tg = new TwoGen<>(88, "Generics");
        tg.showTypes();
        System.out.println("value of T : " + tg.getOb1());
        System.out.println("value of V : " + tg.getOb2());

        TwoGen<String, Double> tg2 = new TwoGen<>("Price", 45.5);
        tg2.showTypes();
        System.out.println("value of T : " + tg2.getOb1());
        System.out.println("value of V : " + tg2.getOb2());
    }
}
```

**Output:**
```
Type of T is java.lang.Integer
Type of V is java.lang.String
value of T : 88
value of V : Generics
Type of T is java.lang.String
Type of V is java.lang.Double
value of T : Price
value of V : 45.5
```

Two objects are created from the same class. The first holds an `Integer` and a
`String`, the second holds a `String` and a `Double`. `showTypes()` prints the real
class name of each field, so the output proves that each object got its own pair of
types.

### Conclusion

A generic class with two type parameters declares both in one angle bracket list,
and each object supplies its own pair of type arguments in the same order.

---

## Q24. Explain the general form of a generic class

*Syllabus topic, not printed in these eight papers*

### Definition

The general form of a generic class is a class declaration followed by a type
parameter list in angle brackets. The type parameters are placeholders that are
replaced by real reference types when the class is used.

### General form

```java
class class-name<type-param-list> {
    // body, which may use the type parameters
}

class class-name<type-param-list> extends superclass<type-arg-list> {
    // generic class that extends another generic class
}

interface interface-name<type-param-list> {
    // generic interface
}
```

A bounded type parameter restricts which types are allowed:

```java
class Stats<T extends Number> { ... }        // T must be a Number
class Pair<T extends Comparable<T>> { ... }  // T must be comparable to itself
```

A generic method has its own type parameter list before the return type:

```java
static <T> T pick(T a, T b) { return a; }
```

### Points

1. `type-param-list` is one or more identifiers separated by commas, and each one
   may have a bound written with `extends`.
2. The bound `extends` is used for classes and for interfaces. For an interface it
   still says `extends`, not `implements`.
3. A type argument must be a reference type. Primitives are not allowed, so
   `Stats<int>` fails and `Stats<Integer>` is correct.
4. A type parameter cannot be used with `new`, as in `new T()`, because the real
   type is unknown at compile time.
5. A type parameter cannot be used in a static member, because static members
   belong to the class and not to a particular type argument.
6. You cannot create an array of a type parameter, as in `new T[10]`, and you
   cannot use `instanceof T`.
7. Type erasure replaces the type parameter with its bound, or with `Object` when
   there is no bound, so the compiled class holds no type information.
8. A subclass can pass the type parameter on, as in
   `class MyStats<T extends Number> extends Stats<T>`, or fix it, as in
   `class IntStats extends Stats<Integer>`.
9. Wildcards make generic code more flexible. `?` means any type,
   `? extends Number` means a Number or a subclass, and `? super Integer` means
   Integer or a superclass.
10. Generic code removes casts and moves type errors from run time to compile time,
    which is the main reason to use it.

### Syntax

```java
class Stats<T extends Number> {
    T[] nums;
    Stats(T[] o) { nums = o; }
    double average() { ... }
}

Stats<Integer> s1 = new Stats<>(ints);
Stats<Double> s2 = new Stats<>(dbls);
```

### Program (programs/Q24/GenericClassGeneralForm.java)

```java
class Stats<T extends Number> {
    T[] nums;

    Stats(T[] o) {
        nums = o;
    }

    double average() {
        double sum = 0.0;
        for (T n : nums) {
            sum += n.doubleValue();
        }
        return sum / nums.length;
    }
}

public class GenericClassGeneralForm {
    public static void main(String[] args) {
        Integer[] ints = {1, 2, 3, 4, 5};
        Stats<Integer> s1 = new Stats<>(ints);
        System.out.println("Integer average = " + s1.average());

        Double[] dbls = {1.5, 2.5, 3.5};
        Stats<Double> s2 = new Stats<>(dbls);
        System.out.println("Double average  = " + s2.average());
    }
}
```

**Output:**
```
Integer average = 3.0
Double average  = 2.5
```

The bound `T extends Number` is what allows the call `n.doubleValue()` inside
`average()`. Without the bound, `T` would be treated as `Object` and that call
would not compile. The same class works for `Integer` and `Double` arrays, and
`Stats<String>` would be rejected at compile time.

### Conclusion

The general form is `class name<T1, T2, ...>`, with optional bounds written using
`extends`, and the type arguments supplied at object creation decide the real types.

---

## Last minute revision

| Term | One line answer |
|---|---|
| Enumeration | A class type holding a fixed list of named constant objects, declared with `enum` |
| `values()` | `public static enum-type[] values()`, returns all constants in declaration order |
| `valueOf()` | `public static enum-type valueOf(String)`, returns the constant for a name |
| `ordinal()` | Position of the constant, starting at 0 |
| `compareTo()` | Compares two constants by ordinal, negative, zero or positive |
| `equals()` | Identity check for enum constants, same as `==` |
| Type wrapper | A class that holds one primitive as an object, eight of them in `java.lang` |
| `Number` | Parent of the six numeric wrappers, declares the six `xxxValue()` methods |
| Boxing | Primitive into wrapper, `Integer.valueOf(100)` |
| Unboxing | Wrapper into primitive, `iOb.intValue()` |
| Auto-boxing | The compiler does the boxing, `Integer iOb = 100;` |
| Auto-unboxing | The compiler does the unboxing, `int i = iOb;` |
| Generic class | `class Gen<T> { }`, type decided at use time |
| Two type parameters | `class TwoGen<T, V> { }`, arguments given in the same order |
| Type erasure | Generic type information is removed at compile time |

Three sentences that cover most of the module. An enum is a class with a fixed set
of constant objects and two free methods, `values()` and `valueOf()`. A type
wrapper is the object form of a primitive, and autoboxing plus unboxing move values
between the two forms automatically. A generic class takes its type as a parameter,
which gives compile time type safety and removes casts.
