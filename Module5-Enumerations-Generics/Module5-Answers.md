# JAVA Module 5 Answers
## Enumerations, Type Wrappers, Autoboxing and Generics

Simple words only. This file covers every Module 5 part in the eight BCS306A
papers. I picked the parts by topic, not by the printed module number. Some papers print
these topics under Q.9 and some under Q.10. A few papers mix them with thread
questions, so I left those parts out.

Every answer has the same shape. It gives a definition, then points, then a small
example, then the syntax. A full program with its real output follows. A short
conclusion ends each answer.

All programs sit in [programs/](programs/), one folder per question. Each one was
compiled with `javac` and run with `java` on JDK 17. Nothing in the output blocks
is typed by hand.

A small warning about the question text. The papers are partly typed and partly
OCR (text read by a machine). So a few words come out strange. You may see
`valueof` for `valueOf`, or `values of ( )` for `valueOf( )`. I kept every
question exactly as printed. Each answer uses the correct Java name `valueOf()`.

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

Generics is the one gap. None of the eight papers prints a generics question. The
syllabus still lists three generics sub topics, and they are easy marks. So Q.22
to Q.24 cover them from the textbook. If a generics question comes in your paper,
those three answers are ready.

---

## Q1. What is enumeration? Explain the methods values( ) and valueof( ).

### Definition

An enumeration is a fixed list of named constants. Java builds it with the `enum`
keyword. The whole list then becomes a class type. Each name in the list is a
constant, and each constant is an object.

### Points

1. `enum` is a data type of its own.
2. Every constant is public, static and final.
3. Each constant has the enum type, so `A` is an `Apple`.
4. Every enum extends `java.lang.Enum` in the background.
5. An enum is final, so no class can extend it.
6. You cannot make enum objects with `new`.
7. An enum can have fields, a constructor and methods.
8. The constructor is private and runs once for each constant.
9. The compiler adds `values()` and `valueOf()` to every enum.
10. Enums work well in `switch` and in `EnumSet`.

**Example:**

```java
enum Apple { A, B, C, D, E }     // five constants

Apple[] all = Apple.values();    // all five constants
Apple ap = Apple.valueOf("C");   // the constant C
int pos = ap.ordinal();          // pos is 2
```

**Syntax:**

```java
public static enum-type[] values()            // all constants
public static enum-type valueOf(String str)   // one constant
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

**Conclusion:**

An enum is a fixed list of constants. `values()` walks the list, and
`valueOf()` turns a name into a constant.

Source: *Dec2024-Jan2025, Q.10(a) - 10 marks*.

---

## Q2. Explain the followings: (i) Enumeration (ii) Type wrappers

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

## Q3. Define inter-thread communication, enumeration, type wrappers, auto-boxing and auto-unboxing in Java.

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

## Q4. Explain with syntax values( ) and values of ( ) methods in Java.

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

## Q5. With suitable example, explain values( ) and valueOf( ) method in enumeration.

### Definition

`values()` and `valueOf()` are two methods that every enum gets free. `values()`
returns an array of all constants of the enum. `valueOf(String)` returns the one
constant whose name matches the text.

Both are public and static, so we call them on the enum name.

### Points

1. The compiler adds both methods when it compiles the enum.
2. `values()` is the normal way to loop over an enum.
3. The array is in declaration order, so index 0 comes first.
4. `values()` gives a new array each time.
5. `valueOf()` is used when the constant name arrives as text.
6. Text can come from a menu, a file or user input.
7. The match is case sensitive, so "rainy" does not match `RAINY`.
8. A wrong name throws `IllegalArgumentException`, so keep the call in `try`.
9. The returned object is the same constant that already exists.
10. An enum can carry data, and `valueOf()` returns that data intact.

**Example:**

```java
enum Season { SUMMER, RAINY, WINTER }

Season s = Season.valueOf("RAINY");   // s is RAINY
for (Season x : Season.values()) {    // walks all three
    System.out.println(x);
}
```

**Syntax:**

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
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

**Conclusion:**

`values()` walks the whole enum in declaration order. `valueOf()` turns a name
string into the constant object.

Source: *Dec2025-Jan2026, Q.9(c) - 6 marks*.

---

## Q6. Demonstrates the usage of compareTo( ) and equals( ) method with enumeration constants.

### Definition

Every enum inherits `java.lang.Enum`, and that class gives `compareTo()` and
`equals()`. `compareTo(E other)` compares two constants by their position. It
returns a negative, zero or positive number. `equals(Object obj)` tells whether two
references point to the same constant.

### Points

1. An enum implements `Comparable<E>`, so `compareTo()` is ready to use.
2. The comparison uses `ordinal()`, so declaration order decides the result.
3. A negative result means the first constant comes before the second.
4. Zero means both references point to the same constant.
5. A positive result means the first constant comes after the second.
6. The exact number is the difference of the two ordinals.
7. So `B.compareTo(D)` gives -2, and the reverse gives +2.
8. `equals()` is final in `Enum`, so nobody can override it.
9. `equals()` checks identity, not text, so it acts like `==`.
10. `compareTo()` with `null` throws `NullPointerException`.

**Example:**

```java
int r = B.compareTo(D);        // -2
int s = D.compareTo(B);        // +2
boolean e = (B.equals(D));     // false
```

**Syntax:**

```java
int result = constantA.compareTo(constantB);   // negative, zero or positive
boolean same = constantA.equals(constantB);    // true for the same constant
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

**Conclusion:**

`compareTo()` orders constants by their declaration position. `equals()` checks
identity, so enums are safe to sort and search.

Source: *Dec2025-Jan2026, Q.10(b) - 7 marks*.

---

## Q7. Discuss values() and value Of() methods in Enumerations with suitable examples.

The printed text "value Of()" is the OCR form of `valueOf()`.

### Definition

`values()` is a static method that returns an array of all constants. `valueOf()` is
a static method that returns one constant for a given name. The compiler adds both
methods to every enum type.

### Points

1. Both methods are public and static.
2. `values()` is the usual way to print all choices.
3. It is also used to fill a combo box.
4. The array follows declaration order, so output repeats.
5. `values().length` gives the count without hard coding it.
6. `valueOf()` is the reverse of `toString()`.
7. Printing a constant gives its name, and `valueOf()` turns it back.
8. `valueOf()` is case sensitive and throws `IllegalArgumentException`.
9. A safe pattern is to check input against `values()`.
10. Enums also work in `switch`, which is often shorter.

**Example:**

```java
Month[] months = Month.values();   // 12 constants
Month m = Month.valueOf("AUG");    // m is AUG
System.out.println(m.ordinal());   // 7
```

**Syntax:**

```java
enum-type[] array = enum-type.values();
enum-type constant = enum-type.valueOf(String str);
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

**Conclusion:**

`values()` shows the full constant list in declaration order. `valueOf()` turns a
name string back into its constant, which menu programs need.

Source: *ModelSet1, Q.9(c) - 6 marks*.

---

## Q8. With Syntax, explain values () and value of( ) methods.

### Definition

`values()` and `valueOf()` are two ready methods of every enumeration. `values()`
returns an array of all constants. `valueOf()` returns one constant for a given
name. The compiler declares both inside the enum class.

### Points

1. `enum-type` in the signature is the enum name itself.
2. So `values()` on `Direction` returns a `Direction[]` array.
3. The return type is an array, not a list.
4. `length` and the index operator work on it directly.
5. `values()` fits an improved `for` loop with no index variable.
6. `valueOf()` takes one `String` and returns one constant.
7. The string must be the exact name, with the same capitals.
8. A wrong name throws `IllegalArgumentException`, and `null` throws
   `NullPointerException`.
9. You cannot declare these methods yourself, because the compiler owns them.
10. A two argument form `Enum.valueOf(Class, String)` exists for library code.

**Example:**

```java
enum Direction { NORTH, EAST, SOUTH, WEST }

Direction[] dirs = Direction.values();      // four constants
Direction d = Direction.valueOf("SOUTH");   // one constant
```

**Syntax:**

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
```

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

**Conclusion:**

The syntax is short. `enum-type[] a = enum-type.values()` gives the whole list.
`enum-type c = enum-type.valueOf("NAME")` gives one constant.

Source: *BCS306A11, Q.10(a) - 6 marks*.

---

## Q9. Summarize the type wrappers supported in Java.

### Definition

A type wrapper is a class that holds one primitive value inside an object. Java
gives eight wrapper classes, one for each primitive type. All of them live in
`java.lang`, so no import is needed.

### Points

1. There are eight wrappers, one for each primitive type.
2. Four are `Byte`, `Short`, `Integer` and `Long`.
3. The others are `Float`, `Double`, `Character` and `Boolean`.
4. Six of them extend `java.lang.Number`.
5. `Character` and `Boolean` are not numbers, so they do not.
6. `Number` declares `byteValue()`, `intValue()` and four more value methods.
7. `Character` gives helpers like `isDigit()` and `toUpperCase()`.
8. `Boolean` gives `parseBoolean()` and the constants `TRUE` and `FALSE`.
9. Wrapper classes are final, and their objects are immutable.
10. The old constructors are deprecated, so use `valueOf()` instead.

**Example:**

```java
Integer iOb = Integer.valueOf(100);   // int inside an object
int i = iOb.intValue();               // value back out
char c = Character.toUpperCase('a');  // character helper
```

**Syntax:**

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);
primitiveType value = objectName.xxxValue();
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

**Conclusion:**

Java has eight type wrappers, one for each primitive. Each one stores a primitive as
an object and offers conversion methods and useful limits.

Source: *Dec2023-Jan2024, Q.10(a) - 6 marks*.

---

## Q10. Explain the use of Type wrappers in Java with example.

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

## Q11. Explain about type wrappers and auto boxing.

### Definition

A type wrapper is a class that holds a primitive value inside an object. Java has
eight of them, from `Byte` to `Boolean`. Boxing puts a primitive into a wrapper
object, and unboxing takes the value back out. Since JDK 5 both steps happen
automatically, so we call them auto-boxing and auto-unboxing.

### Points

1. All eight wrappers sit in `java.lang` and are final.
2. Wrapper objects are immutable, so the value inside never changes.
3. The six numeric wrappers extend `Number` and share its value methods.
4. `Character` and `Boolean` are separate, because they are not numbers.
5. `Integer.valueOf(100)` is the correct way to build a wrapper today.
6. The old constructors are deprecated since Java 9.
7. Generics and collections need objects, so they need wrappers.
8. Wrappers give parsing methods, formatting methods and limit constants.
9. A wrapper can be `null`, but a primitive cannot.
10. Auto-boxing is the compiler's job, so the bytecode is the same.

**Example:**

```java
Integer iOb = Integer.valueOf(100);   // manual boxing
Integer auto = 100;                   // auto-boxing
int plain = auto;                     // auto-unboxing
auto++;                               // unbox, add one, box again
```

**Syntax:**

```java
Integer objectName = primitiveValue;   // auto-boxing form
primitiveType value = objectName;      // auto-unboxing form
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

**Conclusion:**

Type wrappers give a primitive an object form. Auto-boxing and auto-unboxing move
values between the two forms without manual method calls.

Source: *Dec2024-Jan2025, Q.10(b) - 10 marks*.

---

## Q12. List and Discuss the Numeric type wrappers methods.

### Definition

The numeric type wrappers are `Byte`, `Short`, `Integer`, `Long`, `Float` and
`Double`. All six extend `java.lang.Number`. Each one gives methods to take the
value out in any numeric form. They can also parse text and read the limits.

### Points

1. The six `xxxValue()` methods come from `Number`.
2. `byteValue()`, `shortValue()`, `intValue()` and `longValue()` return small types.
3. `floatValue()` and `doubleValue()` return decimal values.
4. A conversion to a smaller type can lose data.
5. `Double.valueOf(45.67).intValue()` gives 45, because the fraction is dropped.
6. `parseInt()` and `parseDouble()` are static methods.
7. They throw `NumberFormatException` when the text is not a number.
8. `toString()` gives the text that printing the object gives.
9. `toBinaryString()` and `toHexString()` help in digital logic work.
10. `MAX_VALUE` and `MIN_VALUE` are static final constants of each wrapper.

**Example:**

```java
Integer iOb = Integer.valueOf(100);
int i = iOb.intValue();            // 100
int n = Integer.parseInt("250");   // 250
System.out.println(Integer.MAX_VALUE);
```

**Syntax:**

```java
int number = Integer.parseInt(String text);
int big = Integer.MAX_VALUE;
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

**Conclusion:**

The numeric wrappers share the `xxxValue()` methods. They add
parsing, formatting, comparison and limit constants of their own.

Source: *BCS306A11, Q.10(b) - 6 marks*.

---

## Q13. Develop a Java program for automatic conversion of wrapper class type into corresponding primitive type that demonstrates unboxing.

### Definition

Unboxing takes the primitive value out of a type wrapper object. When the compiler
does it for you, we call it auto-unboxing. It came in with JDK 5. Before that, every
value needed a call like `iOb.intValue()`.

### Points

1. Auto-unboxing is the reverse of auto-boxing.
2. Boxing goes from primitive to object, and unboxing goes back.
3. The compiler adds the matching `xxxValue()` call for you.
4. For `Integer` the call is `intValue()`.
5. Unboxing happens in assignments, arithmetic, comparisons and method calls.
6. Operators like `+` and `>` work on primitives only.
7. So Java unboxes both sides before it applies the operator.
8. A wrapper can unbox into a wider primitive.
9. Unboxing a `null` wrapper throws `NullPointerException`.
10. The wrapper object does not change, because it is immutable.

**Example:**

```java
Integer iOb = Integer.valueOf(500);
int i = iOb;              // auto-unboxing, i is 500
int j = iOb.intValue();   // manual unboxing
Double dOb = 9.75;
double d = dOb;           // d is 9.75
```

**Syntax:**

```java
primitiveType value = wrapperObject;              // auto-unboxing form
primitiveType value = wrapperObject.intValue();   // manual form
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

**Conclusion:**

Unboxing takes the primitive out of a wrapper. Since JDK 5 the compiler
does it wherever a primitive is needed.

Source: *Dec2023-Jan2024, Q.9(c) - 8 marks*.

---

## Q14. Explain Autoboxing/Unboxing that occurs in expressions and operators.

### Definition

Auto-boxing wraps a primitive into its wrapper class automatically. Auto-unboxing
unwraps a wrapper back into its primitive automatically. Inside an expression the
compiler unboxes the operands and applies the operator. It boxes the result again
only if the result goes into a wrapper.

### Points

1. Arithmetic operators work on primitives, so wrapper operands are unboxed.
2. The result of the arithmetic is a plain primitive value.
3. It is boxed only when it goes into a wrapper.
4. `++iOb` means unbox, add one, and box the new value.
5. `iOb += 5` means unbox, add five, and box the sum.
6. Comparison operators unbox both sides, so `iOb > 150` is legal.
7. A comparison result is a `boolean`, and it can be boxed.
8. Mixed wrapper types are unboxed and then promoted by numeric rules.
9. So `Integer` plus `Double` gives a `double`.
10. `==` between two wrappers compares references, not values.

**Example:**

```java
Integer iOb = 100;
++iOb;                        // iOb is 101
Integer r = iOb * 2;          // unbox, multiply, box
boolean b = iOb > 50;         // unbox, compare
```

**Syntax:**

```java
Integer resultName = wrapperName operator value;   // unbox, operate, box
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

**Conclusion:**

In an expression Java unboxes the operands. It runs the operator on primitives.
Then it boxes the result if it goes into a wrapper.

Source: *Dec2023-Jan2024, Q.10(b) - 6 marks*.

---

## Q15. Explain the concept of autoboxing/unboxing in expressions and methods.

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

## Q16. What is Autoboxing? Write a Java Program that demonstrates autoboxing/unboxing occurs inside expressions.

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

## Q17. Implement Java code to demonstrate auto-boxing and auto-unboxing of type wrappers.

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

## Q18. Explain autoboxing / unboxing in expressions.

### Definition

Autoboxing wraps a primitive into a wrapper object automatically. Unboxing unwraps a
wrapper object back into a primitive automatically. In an expression the compiler
unboxes the operands and applies the operator. It boxes the result only if the
result is stored in a wrapper.

### Points

1. Arithmetic operators need primitives, so wrapper operands are unboxed first.
2. The result of the arithmetic is a primitive value.
3. That result is boxed when it is stored in a wrapper.
4. `++` and `--` work on wrappers, with unbox and box steps.
5. Compound operators like `+=` and `*=` work the same way.
6. Comparison and logical operators unbox their operands.
7. They produce a `boolean`, which can be boxed into a `Boolean`.
8. The ternary operator returns a wrapper when both branches fit.
9. Mixed wrapper types are unboxed and promoted by numeric rules.
10. A `null` wrapper in an expression throws `NullPointerException`.

**Example:**

```java
Integer iOb = 10;
iOb++;                 // 11
Integer res = iOb * 2; // 22
boolean b = res > 25;  // false
```

**Syntax:**

```java
wrapperName++;                                 // unbox, increment, box
WrapperType resultName = wrapperName * value;  // unbox, multiply, box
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

**Conclusion:**

In an expression Java unboxes the wrapper operands first. It runs the operator on
plain values. Then it boxes the result if it is stored in a wrapper.

Source: *Dec2025-Jan2026, Q.10(c) - 6 marks*.

---

## Q19. Explain auto-boxing/unboxing in expressions.

### Definition

Auto-boxing turns a primitive into its wrapper class automatically. Auto-unboxing
turns a wrapper object back into its primitive automatically. When wrappers appear
in an expression, Java unboxes them and does the arithmetic with primitives.

### Points

1. The compiler adds the conversion calls, so the source stays clean.
2. Unboxing happens before the operator runs.
3. Operators are defined for primitives, so wrappers cannot use them directly.
4. The result is boxed only for a wrapper variable.
5. A result assigned to a primitive stays primitive.
6. Mixed wrapper types are unboxed, and the usual numeric promotion applies.
7. Division follows the operand types, so `Integer` division drops the fraction.
8. Comparison operators unbox and return a `boolean`.
9. A wrapper that holds `null` cannot be unboxed.
10. `==` between two wrappers compares references, so use `equals()`.

**Example:**

```java
Integer iOb = 5;
Double dOb = 2.5;
double total = iOb + dOb;   // both unboxed, 7.5
int half = iOb / 2;         // 2, integer division
```

**Syntax:**

```java
double totalName = wrapperOne + wrapperTwo;         // unbox both, add
WrapperType resultName = wrapperOne + wrapperTwo;   // then box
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

**Conclusion:**

In expressions the wrapper objects are unboxed first. The arithmetic follows the
normal primitive rules, and the result is boxed only for a wrapper.

Source: *ModelSet1, Q.10(c) - 6 marks*.

---

## Q20. Write a program to demonstrate the following: (i) A type wrapper (ii) Autoboxing/Unboxing

Two parts. I answer each part with its own short program.

### Definition

A type wrapper holds one primitive value inside an object. `Integer` is the wrapper for `int`. Boxing puts a primitive into a wrapper, and unboxing takes it
out again. Since JDK 5 the compiler does both steps for you.

### Points

1. `Integer.valueOf(75)` builds a wrapper object that holds 75.
2. `getClass().getName()` shows the class is `java.lang.Integer`.
3. That proves the value is an object, not a primitive.
4. `intValue()` is the manual way to take the value out.
5. `Integer auto = 75` is auto-boxing, and the compiler adds `valueOf()`.
6. `int plain = auto` is auto-unboxing, and the compiler adds `intValue()`.
7. A wrapper object can be used directly in arithmetic.
8. Wrapper objects are immutable, so arithmetic makes a new value.
9. Auto-boxing lets primitives go into generics and collections.
10. Auto-unboxing lets those stored values come back as primitives.

**Example:**

```java
Integer iOb = Integer.valueOf(75);   // type wrapper, manual boxing
Integer auto = 75;                   // auto-boxing
int plain = auto;                    // auto-unboxing
int sum = auto + 25;                 // unboxing in arithmetic
```

**Syntax:**

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);  // wrapper form
primitiveType value = objectName;                              // unboxing form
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

**Conclusion:**

A type wrapper holds a primitive as an object. Autoboxing and unboxing move values
between the two forms. No manual calls are needed.

Source: *BCS306A11, Q.10(c) - 8 marks*.

---

## Q21. Autoboxing and unboxing of Boolean and Character values

The papers ask about autoboxing in general terms. The syllabus lists this sub topic,
so it gets a short answer here. The idea is the same as for numbers.

### Definition

Auto-boxing a `boolean` means turning it into a `Boolean` object automatically.
Auto-boxing a `char` means turning it into a `Character` object automatically.
Auto-unboxing does the reverse for each of them.

### Points

1. `Boolean` and `Character` are wrappers but not `Number` subclasses.
2. So they have no `intValue()` or `doubleValue()`.
3. Their value methods are `booleanValue()` and `charValue()`.
4. `Boolean b = true` needs no method call.
5. Auto-unboxing works in conditions, so `if (b)` unboxes the `Boolean`.
6. A `Character` can be unboxed and used in arithmetic.
7. A `char` is numeric, so `ch + 1` gives the next code.
8. `Character` gives helpers like `isDigit()` and `isWhitespace()`.
9. `Boolean.valueOf("false")` builds a `Boolean` from text.
10. `Boolean.TRUE` and `Boolean.FALSE` are cached objects.

**Example:**

```java
Boolean flag = true;      // auto-boxing
Character ch = 'x';       // auto-boxing
boolean b = flag;         // auto-unboxing
char c = ch;              // auto-unboxing
```

**Syntax:**

```java
Boolean flagName = booleanValue;   // auto-boxing of a boolean
char letterName = charWrapper;     // auto-unboxing of a Character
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

**Conclusion:**

`Boolean` and `Character` box like the numeric wrappers.
They give `booleanValue()` and `charValue()` instead of the `Number` methods.

Source: *Syllabus sub topic, not printed as a separate question in these eight papers*.

---

## Q22. Explain a simple generics example (generic class with one type parameter)

One type parameter. This class stores one value of that type.

### Definition

Generics means writing a class, interface or method with a type parameter. The type
parameter is a placeholder for a real type. The real type comes later, when the
class is used. A generic class puts the type parameter in angle brackets, as in
`class Gen<T>`.

### Points

1. `T` stands for the real type given later.
2. The same class works with `Integer`, `String` or `Double`.
3. The compiler checks each use, so type errors appear early.
4. `Gen<String>` cannot be assigned to `Gen<Integer>`.
5. So a wrong type is caught at compile time.
6. No cast is needed, because `getOb()` returns the right type.
7. A type argument must be a reference type.
8. The diamond operator `<>` lets the compiler infer the type.
9. Type erasure removes the type information at compile time.
10. Common letters are `T` for type and `E` for element.

**Example:**

```java
class Gen<T> {
    T ob;                       // field of type T
    Gen(T o) { ob = o; }        // constructor takes T
    T getOb() { return ob; }    // returns T
}
Gen<Integer> iOb = new Gen<>(88);
```

**Syntax:**

```java
class ClassName<T> { T fieldName; T methodName(T param) { } }
ClassName<ActualType> objectName = new ClassName<>(value);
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

**Conclusion:**

A generic class takes a type parameter. The same class then
works with any reference type, and the compiler checks every use.

Source: *Syllabus topic, not printed in these eight papers*.

---

## Q23. Explain a generic class with two type parameters

Two type parameters. Each one is independent.

### Definition

A generic class can declare more than one type parameter. The list goes inside one
pair of angle brackets, and commas separate the parameters. Each parameter is
independent and gets its own type argument.

### Points

1. The declaration is `class TwoGen<T, V>`.
2. The use is `TwoGen<Integer, String>`.
3. The order of the type arguments must match the parameter order.
4. Each parameter can be a field or return type.
5. The parameters are independent, so any pair of types works.
6. The diamond operator infers both types from the arguments.
7. Two parameters suit a pair or a key and value.
8. `getOb1()` returns `T` and `getOb2()` returns `V`.
9. So the caller gets the exact types back with no cast.
10. Erasure removes both parameters, so the runtime sees plain `Object` fields.

**Example:**

```java
class TwoGen<T, V> {
    T ob1;
    V ob2;
    TwoGen(T o1, V o2) { ob1 = o1; ob2 = o2; }
}
TwoGen<Integer, String> tg = new TwoGen<>(88, "Generics");
```

**Syntax:**

```java
class ClassName<T, V> { T fieldOne; V fieldTwo; }
ClassName<ActualType1, ActualType2> objectName = new ClassName<>(value1, value2);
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

**Conclusion:**

A generic class can take two type parameters.
Each object then supplies its own pair of type arguments in the same order.

Source: *Syllabus topic, not printed in these eight papers*.

---

## Q24. Explain the general form of a generic class

The full form. It has a name and a type parameter list.

### Definition

A generic class has a name and a type parameter list. The list sits in angle brackets after the name. The type parameters are placeholders. Real reference types
replace them when the class is used.

### Points

1. The general form is `class class-name<type-param-list> { }`.
2. The list holds one or more identifiers, separated by commas.
3. Each parameter may have a bound, written with `extends`.
4. The bound `extends` is used for classes and for interfaces.
5. A generic interface uses the same list, as in `interface Name<T>`.
6. A generic method puts its own list before the return type.
7. A type argument must be a reference type, so `Stats<int>` fails.
8. You cannot write `new T()` or `new T[10]`.
9. A type parameter cannot be used in a static member.
10. Erasure replaces the parameter with its bound, or with `Object`.

**Example:**

```java
class Stats<T extends Number> {
    T[] nums;
    Stats(T[] o) { nums = o; }
    double average() { ... }
}
Stats<Integer> s1 = new Stats<>(ints);
```

**Syntax:**

```java
class ClassName<T1, T2> { }
class ClassName<T extends Bound> extends Parent<T> { }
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

**Conclusion:**

The general form is `class name<T1, T2>`. The bounds are optional and use
`extends`. The type arguments at object creation decide the real types.

Source: *Syllabus topic, not printed in these eight papers*.

---

## Last minute revision

A quick list to recall the key terms.

- An enumeration is a class with a fixed list of constant objects.
- `values()` has the form `public static enum-type[] values()`.
- `valueOf()` has the form `public static enum-type valueOf(String)`.
- `ordinal()` gives the position of a constant, starting at 0.
- `compareTo()` compares two constants by their ordinal.
- `equals()` checks identity, and it acts like `==`.
- A type wrapper is a class that holds one primitive as an object.
- Java has eight wrappers, and all of them live in `java.lang`.
- `Number` is the parent of the six numeric wrappers.
- Boxing turns a primitive into a wrapper object.
- Unboxing turns a wrapper object back into a primitive.
- Auto-boxing means the compiler does the boxing for you.
- Auto-unboxing means the compiler does the unboxing for you.
- A generic class is written as `class Gen<T> { }`.
- Two type parameters are written as `class TwoGen<T, V> { }`.
- Type erasure removes generic type information at compile time.

Three sentences cover most of the module. An enum is a class with a fixed set of
constant objects. It also gives two free methods, `values()` and `valueOf()`. A
type wrapper is the object form of a primitive. Autoboxing and unboxing move values
between the two forms. A generic class takes its type as a parameter. That gives
compile time type safety and removes casts.

