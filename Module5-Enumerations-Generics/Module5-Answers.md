# JAVA Module 5 Memo Notes
## Enumerations, Type Wrappers, Autoboxing and Generics

Learn these lines by heart and write them as they are.
Every answer has the same six parts.
Definition, Remember, Points, Syntax, Example, Exam tip.
The Remember line is a first letter hook.
Say the letters, then say the words behind them.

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

Generics is the one gap. None of the eight papers prints a generics question.
The syllabus still lists it, so Q22 to Q24 are ready.

---

## Q1. What is enumeration? Explain the methods values( ) and valueof( ).

### Definition
An enumeration (a fixed list of names) is a data type of its own.
Java writes it with the `enum` keyword, and the list becomes a class.
Like a printed menu card: the dishes are fixed and no waiter adds one.

### Remember
**E-C-V-O** = Enum, Constant, values(), valueOf().

### Points
1. **Enum** = a data type with a fixed name list.
2. **Keyword** = `enum` arrived in JDK 5.
3. **Constant** = public, static and final by default.
4. **Self typed** = `A` inside `enum Apple` is an `Apple`.
5. **Parent** = every enum extends `java.lang.Enum` in the background.
6. **Final** = no class can extend an enum.
7. **No new** = enum objects are never built with `new`.
8. **Members** = enum fields, a constructor and methods.
9. **values()** = all constants as one array (a fixed list).
10. **valueOf()** = turns a name string into its constant.

### Syntax
```java
Name[] all = Name.values();  Name one = Name.valueOf("C1");
```

### Example
```java
enum Apple { A, B, C, D, E }
Apple[] all = Apple.values();
Apple ap = Apple.valueOf("C");
System.out.println(all.length + " constants, picked " + ap);
```

### Exam tip
Write the definition and four keywords first, then the example. 8 minutes for 10 marks.

---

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

An enum is a fixed list of constants. `values()` walks the whole list.
`valueOf()` turns a name into a constant.

Source: *Dec2024-Jan2025, Q.10(a) - 10 marks*.

---
## Q2. Explain the followings: (i) Enumeration (ii) Type wrappers

### Definition
Part (i): an enumeration is a fixed list of named constants.
Part (ii): a type wrapper (a box with one value) is the object form.
Like the seven days of a week, and a labelled box for each day.

### Remember
**E-W-N-B-U** = Enum, Wrapper, Number, Boxing, Unboxing.

### Points
1. **Enum** = a class with a fixed constant list.
2. **Safety** = `Day.WED` can only be a `Day`.
3. **Old style** = `static final int` constants were not type safe.
4. **values()** = walks every constant in declaration order.
5. **valueOf()** = turns a name string into a constant.
6. **Wrapper** = an object holding one value (like int).
7. **Eight** = one wrapper for each simple type.
8. **Number** = parent of the six numeric wrappers.
9. **Boxing** = a simple value goes into a wrapper.
10. **Unboxing** = the simple value comes back out.

### Syntax
```java
enum Day { MON, TUE }   Integer box = 5;   int plain = box;
```

### Example
```java
enum Day { MON, TUE, WED }
Day d = Day.WED;
Integer box = 25;
int plain = box;
System.out.println(d + " " + plain);
```

### Exam tip
Write part (i) definition and two keywords, then part (ii). 10 minutes for 10 marks.

---

### Program (programs/Q2/EnumBasicDemo.java)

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

The output shows three useful facts. `name()` gives the same text as the
constant. The ordinal of `WED` is 2, so counting starts at 0.
The parent of `Day` is `java.lang.Enum`, so an enum is a real class.

### Program (programs/Q2/WrapperBasicsDemo.java)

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

An enum gives a fixed list of constants.
A type wrapper gives a simple value an object form, so generics can use it.

Source: *JuneJuly2025, Q.9(b) - 10 marks*.

---
## Q3. Define inter-thread communication, enumeration, type wrappers, auto-boxing and auto-unboxing in Java.

### Definition
An enumeration is a fixed list of named constants.
A type wrapper is an object with one simple value inside.
Auto-boxing packs a value into a wrapper, and auto-unboxing takes it out.
Inter-thread communication means one thread tells another that work is ready.
Like a courier box: pack the item, send it, then unpack it.

### Remember
**E-W-B-U-T** = Enum, Wrapper, Boxing, Unboxing, Thread.

### Points
1. **Enum** = fixed constant list, type safe, from JDK 5.
2. **Old code** = `static final int` constants, with no type check.
3. **Wrapper** = needed because generics take objects only.
4. **Manual boxing** = `new Integer(100)` before JDK 5.
5. **Manual unboxing** = `iOb.intValue()` before JDK 5.
6. **Pairs** = `Integer` wraps `int`, and `Character` wraps `char`.
7. **Places** = boxing works in assignments, calls and returns.
8. **Null risk** = unboxing a `null` wrapper throws `NullPointerException`.
9. **Thread** = one thread signals another that data is ready.

### Syntax
```java
enum Name { C1, C2 }   Wrapper w = value;   int p = w;
```

### Example
```java
enum Color { RED, GREEN }
Integer box = 99;
int plain = box;
System.out.println(Color.GREEN + " " + plain);
```

### Exam tip
Write five names with one line each, then the four line example. 6 minutes for 5 marks.

---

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

An enum is a named constant object. A type wrapper is an object with a value inside.
Auto-boxing and auto-unboxing move values between the two forms.

Source: *JuneJuly2025-Makeup, Q.10(a) - 5 marks*.

---
## Q4. Explain with syntax values( ) and values of ( ) methods in Java.

### Definition
`values()` is the full roll call of an enum.
`valueOf("D")` is the opposite: one name goes in, one constant comes out.
Like a class register: read every name, or find one name.

### Remember
**C-O-A-S** = Compiler, Order, Array, String.

### Points
1. **Compiler** = writes both methods for you.
2. **Own method** = you cannot declare `values()` yourself.
3. **Order** = the array keeps declaration order, index 0 first.
4. **New array** = each `values()` call builds a fresh array.
5. **Safe copy** = a caller may sort that array freely.
6. **Length** = `values().length` gives the constant count.
7. **String** = must match the name and capitals.
8. **Wrong name** = throws `IllegalArgumentException`.
9. **Null** = a `null` argument throws `NullPointerException`.
10. **Same object** = `valueOf()` returns the constant that exists.

### Syntax
```java
public static Name[] values()   public static Name valueOf(String s)
```

### Example
```java
enum Apple { A, B, C }
Apple[] all = Apple.values();
Apple ap = Apple.valueOf("C");
System.out.println(all[0] + " " + ap);
```

### Exam tip
Write the two signatures first, then the three line example. 5 minutes for 5 marks.

---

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

`values()` gives the whole list in order.
`valueOf()` turns a constant name back into the constant object.

Source: *JuneJuly2025-Makeup, Q.10(b) - 5 marks*.

---
## Q5. With suitable example, explain values( ) and valueOf( ) method in enumeration.

### Definition
`values()` gives a tray with all the season cards.
`valueOf("RAINY")` picks one card by its name.
Like a card tray: take all cards, or pick one by label.

### Remember
**S-O-T-C** = Static, Order, Text, Case.

### Points
1. **Both static** = called on the enum name.
2. **Loop** = `values()` is the normal way to visit all.
3. **Order** = declaration order, so output repeats every run.
4. **Fresh copy** = a new array on each call.
5. **Text source** = the name arrives as text.
6. **Sources** = a menu, a file or user input.
7. **Case** = the name match is case sensitive.
8. **Failure** = a wrong name throws `IllegalArgumentException`.
9. **Same constant** = the returned object already exists.
10. **Data kept** = a constant with fields keeps its data.

### Syntax
```java
Name[] all = Name.values();  Name one = Name.valueOf("C1");
```

### Example
```java
enum Season { SUMMER(45), RAINY(28), WINTER(18);
    int t; Season(int t) { this.t = t; } }
Season s = Season.valueOf("RAINY");
for (Season x : Season.values()) System.out.println(x + " " + x.t);
```

### Exam tip
Write the loop first, then `valueOf` with one output line. 5 minutes for 6 marks.

---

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

`values()` walks the whole enum in declaration order.
`valueOf()` turns a name string into the constant object.

Source: *Dec2025-Jan2026, Q.9(c) - 6 marks*.

---
## Q6. Demonstrates the usage of compareTo( ) and equals( ) method with enumeration constants.

### Definition
`compareTo()` says which constant comes first in the list.
`equals()` asks a smaller question: are these the same constant?
Like a queue by roll number, plus a name check at the gate.

### Remember
**C-O-N-Z-P** = Comparable, Ordinal, Negative, Zero, Positive.

### Points
1. **Comparable** = an enum implements it, so `compareTo()` is ready.
2. **Ordinal** = the comparison uses the position.
3. **Negative** = the first constant comes before the second.
4. **Zero** = both references point to the same constant.
5. **Positive** = the first constant comes after the second.
6. **Number** = the difference of the two positions.
7. **Sample** = `B.compareTo(D)` gives -2.
8. **equals final** = nobody can override it in an enum.
9. **Identity** = `equals()` acts like `==`, not text.
10. **Null** = `compareTo(null)` throws `NullPointerException`.

### Syntax
```java
int r = one.compareTo(two);   boolean same = one.equals(two);
```

### Example
```java
enum Apple { A, B, C, D, E }
Apple b = Apple.B, d = Apple.D;
System.out.println(b.compareTo(d));
System.out.println(b.equals(d));
```

### Exam tip
Write negative, zero and positive first, then the -2 line. 6 minutes for 7 marks.

---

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

`compareTo()` orders constants by their declaration position.
`equals()` checks identity, so enums are safe to sort and search.

Source: *Dec2025-Jan2026, Q.10(b) - 7 marks*.

---
## Q7. Discuss values() and value Of() methods in Enumerations with suitable examples.

### Definition
`values()` is a printed list on the wall.
`valueOf()` is the finger that finds one name on it.
Like a price list: read every row, or point at one row.

### Remember
**P-C-R-S** = Public, Count, Reverse, Switch.

### Points
1. **Both public** = and static, so no object is needed.
2. **Printing** = `values()` prints every choice in order.
3. **Combo box** = the array fills a menu list.
4. **Count** = `values().length` avoids hard coded numbers.
5. **Reverse** = `valueOf()` undoes the printing of a constant.
6. **Text back** = `valueOf()` turns the printed name back.
7. **Strict** = case sensitive, and a wrong name throws.
8. **Safe pattern** = check the input against `values()` first.
9. **switch** = enums work in `switch`, which is often shorter.
10. **Order** = the array order is the declaration order.

### Syntax
```java
Name[] a = Name.values();  Name c = Name.valueOf(text);
```

### Example
```java
enum Month { JAN, FEB, MAR }
for (Month m : Month.values()) System.out.print(m + " ");
Month m = Month.valueOf("FEB");
System.out.println("picked " + m);
```

### Exam tip
Write the loop and the lookup, then one output line. 5 minutes for 6 marks.

---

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

`values()` shows the full constant list in declaration order.
`valueOf()` turns a name string back into its constant, which menus need.

Source: *ModelSet1, Q.9(c) - 6 marks*.

---
## Q8. With Syntax, explain values () and value of( ) methods.

### Definition
The syntax is two short lines with placeholders.
Line one collects all constants, and line two picks one.
Like a form with two blanks to fill.

### Remember
**T-R-A-S** = Type, Return array, Argument, String.

### Points
1. **Type** = `enum-type` means the enum name itself.
2. **Return** = `values()` gives an array of that type.
3. **Not a list** = an array, not a `List`.
4. **Array use** = `length` and `[i]` work directly.
5. **For each** = a for each loop needs no index.
6. **Argument** = `valueOf()` takes one `String`.
7. **String** = must match the name and capitals.
8. **Errors** = a wrong name or `null` throws.
9. **No override** = you cannot write these methods yourself.
10. **Library form** = `Enum.valueOf(Class, String)` serves library code.

### Syntax
```java
Name[] a = Name.values();   Name c = Name.valueOf("C1");
```

### Example
```java
enum Direction { NORTH, EAST, SOUTH, WEST }
Direction[] dirs = Direction.values();
Direction d = Direction.valueOf("SOUTH");
System.out.println(dirs.length + " " + d);
```

### Exam tip
Write both signatures with placeholders first, then the example. 4 minutes for 6 marks.

---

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
A type wrapper is a class that holds one simple value.
Java has eight of them, one for each simple type.
Like a courier box with eight sizes, one for each item.

### Remember
**E-N-C-F** = Eight, Number, Character, Final.

### Points
1. **Eight** = one wrapper for each simple type.
2. **Numeric names** = `Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`.
3. **Others** = `Character` and `Boolean` complete the eight.
4. **Number** = parent of the six numeric wrappers.
5. **Not numbers** = `Character` and `Boolean` skip `Number`.
6. **Value methods** = `byteValue()` to `doubleValue()` come from `Number`.
7. **Character helpers** = `isDigit()` and `toUpperCase()`.
8. **Boolean helpers** = `parseBoolean()`, plus `TRUE` and `FALSE`.
9. **Final** = wrapper classes are final and objects cannot change.
10. **Modern build** = use `valueOf()`, not the old constructor.

### Syntax
```java
Wrapper w = Wrapper.valueOf(value);   int n = w.intValue();
```

### Example
```java
Integer i = Integer.valueOf(10);
Character c = Character.valueOf('J');
Boolean b = Boolean.valueOf(true);
System.out.println(i + " " + c + " " + b);
```

### Exam tip
Write the eight names in a row first, then two methods. 5 minutes for 6 marks.

---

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

Java has eight type wrappers, one for each simple type.
Each one stores a value as an object and gives conversion methods.

Source: *Dec2023-Jan2024, Q.10(a) - 6 marks*.

---
## Q10. Explain the use of Type wrappers in Java with example.

### Definition
A wrapper gives a simple value an object form.
It also gives ready helpers for text and numbers.
Like a toolbox that turns text into numbers.

### Remember
**G-C-P-T-N** = Generics, Collections, Parse, Text, Null.

### Points
1. **Generics** = need objects, so `ArrayList<Integer>` is legal.
2. **Not allowed** = `ArrayList<int>` does not compile.
3. **Collections** = store objects only, so every value is boxed.
4. **Parse** = `Integer.parseInt("123")` turns text into a number.
5. **Same family** = `Double.parseDouble()` and `Boolean.parseBoolean()`.
6. **Number to text** = `Integer.toBinaryString(10)`.
7. **Hex** = `Integer.toHexString(255)` gives "ff".
8. **Character tests** = `isDigit()` and `isLetter()`.
9. **Limits** = `Integer.MAX_VALUE` gives the int limit.
10. **Null** = a wrapper can be `null`, meaning missing.

### Syntax
```java
int n = Integer.parseInt(text);   Wrapper w = Wrapper.valueOf(value);
```

### Example
```java
int n = Integer.parseInt("123");
String bin = Integer.toBinaryString(10);
Integer big = Integer.MAX_VALUE;
System.out.println(n + " " + bin + " " + big);
```

### Exam tip
Write the generics reason first, then three helper methods. 5 minutes for 6 marks.

---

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

Type wrappers turn simple values into objects.
They also give ready made conversion and testing methods.

Source: *JuneJuly2024, Q.9(c) - 6 marks*.

---
## Q11. Explain about type wrappers and auto boxing.

### Definition
A type wrapper is a parcel around one value.
Boxing puts the value in, and unboxing takes it out.
Like a courier parcel: pack it, then unpack it.

### Remember
**B-U-C-C-R** = Boxing, Unboxing, Compiler, Cache, Risk.

### Points
1. **Wrapper** = an object with one simple value inside.
2. **Boxing** = putting the value into the wrapper.
3. **Unboxing** = taking the value back out.
4. **JDK 5** = Java does both steps for us.
5. **Compiler** = adds `valueOf()` and `xxxValue()` calls.
6. **Before** = manual `new Integer(100)` and `intValue()`.
7. **Places** = assignment, method call, return and expression.
8. **Cache** = values from -128 to 127 reuse one object.
9. **So** = `==` is unreliable, so use `equals()`.
10. **Risk** = unboxing `null` throws `NullPointerException`.

### Syntax
```java
Wrapper w = value;   int p = w;
```

### Example
```java
Integer w = 100;
int p = w;
Integer sum = w + 25;
System.out.println(p + " " + sum);
```

### Exam tip
Write wrapper, boxing, unboxing in three lines, then the cache point. 8 minutes for 10 marks.

---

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

Type wrappers give a simple value an object form.
Auto-boxing and auto-unboxing move values between the two forms.

Source: *Dec2024-Jan2025, Q.10(b) - 10 marks*.

---
## Q12. List and Discuss the Numeric type wrappers methods.

### Definition
The numeric wrappers share six value methods.
Each one pours the value out in another numeric form.
Like measuring cups that pour the same milk in different units.

### Remember
**S-D-L-P-T** = Small, Decimal, Loss, Parse, Text.

### Points
1. **xxxValue()** = six methods, all from `Number`.
2. **Small types** = `byteValue()`, `shortValue()`, `intValue()`, `longValue()`.
3. **Decimals** = `floatValue()` and `doubleValue()`.
4. **Loss** = a smaller type can lose data.
5. **Truncation** = `Double.valueOf(45.67).intValue()` gives 45.
6. **parseInt()** = static, turns text into an `int`.
7. **parseDouble()** = static, turns text into a `double`.
8. **Bad text** = a parse method throws `NumberFormatException`.
9. **Text out** = `toString()`, `toBinaryString()` and `toHexString()`.
10. **Limits** = `MAX_VALUE` and `MIN_VALUE` are static final.

### Syntax
```java
int n = Integer.parseInt(text);   int big = Integer.MAX_VALUE;
```

### Example
```java
Integer i = Integer.valueOf(100);
System.out.println(i.intValue() + " " + i.doubleValue());
System.out.println(Integer.parseInt("250"));
System.out.println(Double.valueOf(45.67).intValue());
```

### Exam tip
Write the six value methods in one line, then parse and limits. 5 minutes for 6 marks.

---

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

The numeric wrappers share the `xxxValue()` methods.
They add parsing, formatting, comparison and limit constants of their own.

Source: *BCS306A11, Q.10(b) - 6 marks*.

---
## Q13. Develop a Java program for automatic conversion of wrapper class type into corresponding primitive type that demonstrates unboxing.

### Definition
Unboxing opens the wrapper and takes the value out.
Java does it for us since JDK 5.
Like an envelope: open it and take the note out.

### Remember
**R-C-P-O-N** = Reverse, Compiler, Places, Operators, Null.

### Points
1. **Unboxing** = a wrapper object back to a simple value.
2. **Reverse** = it is the opposite of boxing.
3. **Compiler** = adds the matching `xxxValue()` call.
4. **Integer** = the call is `intValue()`.
5. **Places** = assignment, arithmetic, comparison and method call.
6. **Operators** = need simple values, so both sides are unboxed.
7. **Widening** = a wrapper may unbox into a wider type.
8. **Null** = unboxing `null` throws `NullPointerException`.
9. **Fixed** = the wrapper object itself never changes.
10. **Manual** = `iOb.intValue()` still works and is the old way.

### Syntax
```java
int p = wrapper;   int q = wrapper.intValue();
```

### Example
```java
Integer i = Integer.valueOf(500);
int a = i;
int b = i.intValue();
System.out.println(a + b);
```

### Exam tip
Write the definition, then the program with two output lines. 7 minutes for 8 marks.

---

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

Unboxing takes the simple value out of a wrapper.
Since JDK 5 the compiler does it wherever a simple value is needed.

Source: *Dec2023-Jan2024, Q.9(c) - 8 marks*.

---
## Q14. Explain Autoboxing/Unboxing that occurs in expressions and operators.

### Definition
In a sum Java opens the wrapper first.
The operator then runs on plain values.
Like unpacking a parcel before you use the item.

### Remember
**A-R-B-C-P** = Arithmetic, Result, Boxing, Comparison, Promotion.

### Points
1. **Arithmetic** = needs simple values, so wrapper operands unbox.
2. **Result** = the arithmetic gives a plain value.
3. **Boxing** = happens only when the result enters a wrapper.
4. **Plus plus** = `++iOb` means unbox, add one, box.
5. **Compound** = `iOb += 5` means unbox, add, box.
6. **Comparison** = unboxes both sides, so `iOb > 150` is legal.
7. **Boolean** = the `boolean` result can be boxed.
8. **Mixed** = an `Integer` plus a `Double` gives a `double`.
9. **Promotion** = the usual number rules apply after unboxing.
10. **Danger** = `==` between two wrappers compares references.

### Syntax
```java
Wrapper r = wrapper op value;
```

### Example
```java
Integer i = 100;
++i;
Integer r = i * 2;
boolean b = i > 50;
System.out.println(r + " " + b);
```

### Exam tip
Write the three steps (unbox, operate, box) first, then the example. 5 minutes for 6 marks.

---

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

In an expression Java unboxes the operands first.
It runs the operator on plain values.
Then it boxes the result if it goes into a wrapper.

Source: *Dec2023-Jan2024, Q.10(b) - 6 marks*.

---
## Q15. Explain the concept of autoboxing/unboxing in expressions and methods.

### Definition
A method is a machine with an inlet and an outlet.
Java boxes at the inlet and unboxes inside.
Like a parcel counter: drop a parcel, get a parcel back.

### Remember
**E-B-R-O-N** = Expression, Box, Return, Overload, Null.

### Points
1. **Expression** = wrapper operands unbox before the operator runs.
2. **Box** = only the wrapper result is boxed.
3. **Mixed types** = unboxed, then promoted by number rules.
4. **Parameter** = a method may take a wrapper.
5. **Call** = the argument is boxed at the call.
6. **Return** = a method may declare a wrapper return type.
7. **Both ways** = a simple parameter can return a wrapper.
8. **Overload** = widening beats boxing when a method is overloaded.
9. **So** = for an `int`, `f(long)` wins over `f(Integer)`.
10. **Null** = a wrapper argument may be `null`.

### Syntax
```java
int m(Wrapper p) { return p; }   Wrapper n(int p) { return p; }
```

### Example
```java
static int square(Integer v) { return v * v; }
static Integer box(int v) { return v; }
System.out.println(square(7));
System.out.println(box(25) + 5);
```

### Exam tip
Write one method that takes a wrapper, one that returns it. 5 minutes for 6 marks.

---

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

Auto-boxing and auto-unboxing let simple values and wrappers mix freely.
The compiler inserts every conversion for you.

Source: *JuneJuly2024, Q.10(c) - 6 marks*.

---
## Q16. What is Autoboxing? Write a Java Program that demonstrates autoboxing/unboxing occurs inside expressions.

### Definition
Autoboxing wraps a simple value into an object for you.
Auto-unboxing unwraps it again.
Like a gift shop that wraps and unwraps for free.

### Remember
**A-U-C-P-G** = Autoboxing, Unboxing, Compiler, Places, Generics.

### Points
1. **Autoboxing** = Java wraps a value into an object.
2. **Unboxing** = Java takes the value back out.
3. **JDK 5** = both came with this release.
4. **Compiler** = adds `Integer.valueOf(10)` for boxing.
5. **Compiler** = adds `iOb.intValue()` for unboxing.
6. **Places** = assignment, expression, method call and return.
7. **Also** = array setup, `switch` and conditions.
8. **Expression** = wrapper operands are unboxed first.
9. **Generics** = need it, because `T` needs an object.
10. **Null** = unboxing `null` throws `NullPointerException`.

### Syntax
```java
Wrapper w = value;   int p = w;
```

### Example
```java
Integer a = 10, b = 3;
Integer sum = a + b;
int plain = sum;
Boolean big = (a > b);
System.out.println(sum + " " + plain + " " + big);
```

### Exam tip
Write the definition and the three step rule first. 8 minutes for 10 marks.

---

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

Autoboxing is the automatic value to wrapper conversion.
Inside an expression it lets wrappers join ordinary arithmetic.

Source: *JuneJuly2025, Q.10(b) - 10 marks*.

---
## Q17. Implement Java code to demonstrate auto-boxing and auto-unboxing of type wrappers.

### Definition
An array of wrappers is a shelf of boxes.
Java packs each number as it goes in.
Like a shelf of jars: fill each jar, then empty it to cook.

### Remember
**B-A-R-C-R** = Before, Array, Return, Cache, Risk.

### Points
1. **Before** = boxing needed `new Integer(10)` or `valueOf()`.
2. **Before** = unboxing needed `iOb.intValue()`.
3. **Since JDK 5** = the compiler adds those calls.
4. **Variable** = `Integer a = 10` boxes at once.
5. **Array** = `Integer[] a = {10, 20}` boxes each value.
6. **Argument** = a wrapper parameter accepts a plain value.
7. **Return** = a wrapper return type accepts a plain value.
8. **Arithmetic** = unboxes, so a loop can add wrapper values.
9. **Cache** = -128 to 127 reuse objects, so `==` fails.
10. **Risk** = unboxing `null` throws `NullPointerException`.

### Syntax
```java
Wrapper[] a = { v1, v2 };   int t = a[0];
```

### Example
```java
Integer[] nums = { 10, 20, 30 };
int total = 0;
for (Integer n : nums) total = total + n;
Double price = 99.5;
System.out.println(total + " " + price * 0.18);
```

### Exam tip
Write the array loop first, because it shows both steps. 8 minutes for 10 marks.

---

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

Auto-boxing and auto-unboxing work with every wrapper class.
They also work wherever a simple value and an object type meet.

Source: *JuneJuly2025-Makeup, Q.9(c) - 10 marks*.

---
## Q18. Explain autoboxing / unboxing in expressions.

### Definition
A wrapper is a sealed packet.
Inside an expression Java opens it first.
Like a packet: open it, use the item, seal a new one.

### Remember
**U-P-B-I-T** = Unbox, Plain, Box, Increment, Ternary.

### Points
1. **Unbox first** = wrapper operands open before the operator.
2. **Plain result** = the arithmetic gives a simple value.
3. **Box later** = only for a wrapper variable.
4. **Increment** = `++` and `--` work on wrappers.
5. **Compound** = `+=` and `*=` work the same way.
6. **Logical** = comparison and logical operators unbox too.
7. **Boolean** = the `boolean` result can be boxed.
8. **Ternary** = returns a wrapper when both branches fit.
9. **Mixed** = types are unboxed and then promoted.
10. **Null** = a `null` wrapper throws `NullPointerException`.

### Syntax
```java
Wrapper r = wrapper op value;   boolean b = wrapper > value;
```

### Example
```java
Integer i = 10;
i++;
Integer r = i * 2;
boolean b = r > 25;
System.out.println(r + " " + b);
```

### Exam tip
Write unbox, operate, box in one line, then the example. 5 minutes for 6 marks.

---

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

In an expression Java unboxes the wrapper operands first.
It runs the operator on plain values.
Then it boxes the result if it is stored in a wrapper.

Source: *Dec2025-Jan2026, Q.10(c) - 6 marks*.

---
## Q19. Explain auto-boxing/unboxing in expressions.

### Definition
In a sum Java takes the coat off the value.
The arithmetic runs on the bare value.
Like a coat: take it off to work, put it on to store.

### Remember
**C-B-S-M-E** = Clean, Before, Simple, Mixed, Equals.

### Points
1. **Clean source** = the compiler adds the conversion calls.
2. **Before operator** = unboxing happens first.
3. **Operators** = are written for simple values only.
4. **Wrapper target** = boxed only for a wrapper.
5. **Simple target** = a simple variable keeps the result simple.
6. **Mixed types** = unboxed, then normal promotion applies.
7. **Division** = `Integer` division drops the fraction.
8. **Comparison** = unboxes and returns a `boolean`.
9. **Null** = a `null` wrapper cannot be unboxed.
10. **equals()** = use it for wrappers, because `==` compares references.

### Syntax
```java
double t = w1 + w2;   Wrapper r = w1 + w2;
```

### Example
```java
Integer i = 5;
Double d = 2.5;
double total = i + d;
Integer half = i / 2;
System.out.println(total + " " + half);
```

### Exam tip
Write the mixed type line first, because it shows both steps. 5 minutes for 6 marks.

---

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

In expressions the wrapper objects are unboxed first.
The arithmetic follows the normal simple rules.
The result is boxed only for a wrapper.

Source: *ModelSet1, Q.10(c) - 6 marks*.

---
## Q20. Write a program to demonstrate the following: (i) A type wrapper (ii) Autoboxing/Unboxing

### Definition
Part one builds a wrapper object.
Part two moves a value in and out.
Like a jar: fill it, label it, then empty it.

### Remember
**B-C-M-A-F** = Build, Class, Manual, Auto, Fixed.

### Points
1. **Build** = `Integer.valueOf(75)` makes a wrapper object.
2. **Class check** = `getClass().getName()` shows `java.lang.Integer`.
3. **Proof** = it is an object, not a plain value.
4. **Manual out** = `intValue()` takes the value out.
5. **Auto box** = `Integer auto = 75` adds `valueOf()`.
6. **Auto unbox** = `int plain = auto` adds `intValue()`.
7. **Arithmetic** = a wrapper works directly in a sum.
8. **Fixed** = wrapper objects cannot change their value.
9. **Generics** = boxing lets values enter generics and collections.
10. **Return** = unboxing brings them back as simple values.

### Syntax
```java
Wrapper w = Wrapper.valueOf(value);   int p = w;
```

### Example
```java
Integer i = Integer.valueOf(75);
System.out.println(i.getClass().getName());
Integer auto = 75;
int plain = auto;
System.out.println(plain + 25);
```

### Exam tip
Write the object proof line first, then the two auto lines. 7 minutes for 8 marks.

---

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

A type wrapper holds a simple value as an object.
Autoboxing and unboxing move values between the two forms.
No manual calls are needed.

Source: *BCS306A11, Q.10(c) - 8 marks*.

---
## Q21. Autoboxing and unboxing of Boolean and Character values

### Definition
A `Boolean` is a switch, on or off.
A `Character` is a tile with one letter.
Like a light switch and a letter tile.

### Remember
**N-B-C-H-C** = Not Number, Boolean, Character, Helper, Cache.

### Points
1. **Not Number** = `Boolean` and `Character` are wrappers, not numbers.
2. **So** = they have no `intValue()` or `doubleValue()`.
3. **Their methods** = `booleanValue()` and `charValue()`.
4. **Box** = `Boolean b = true` needs no method call.
5. **Condition** = `if (b)` unboxes the `Boolean`.
6. **Character sum** = `char` is a number, so `ch + 1` works.
7. **Helpers** = `isDigit()` and `isWhitespace()`.
8. **Text** = `Boolean.valueOf("false")` builds a `Boolean`.
9. **Cache** = `Boolean.TRUE` and `Boolean.FALSE` are ready objects.
10. **Null** = unboxing `null` throws `NullPointerException`.

### Syntax
```java
Boolean b = flag;   char c = letterWrapper;
```

### Example
```java
Boolean flag = true;
Character ch = 'x';
boolean b = flag;
char c = ch;
System.out.println(b + " " + c);
```

### Exam tip
Write the two wrapper names and their value methods first. 4 minutes.

---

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

### Definition
A generic class (one that takes a type) works with that type later.
`T` is a blank that we fill in at use.
Like a labelled box that holds anything you name.

### Remember
**T-C-E-D-E** = Type, Check, Early error, Diamond, Erasure.

### Points
1. **Type** = `T` stands for the real type given later.
2. **Reuse** = one class works with `Integer`, `String` or `Double`.
3. **Check** = the compiler checks every use.
4. **Mismatch** = `Gen<String>` cannot go into `Gen<Integer>`.
5. **Early error** = a wrong type fails at compile time.
6. **No cast** = `getOb()` already returns the right type.
7. **Object only** = a type argument must be an object.
8. **Diamond** = `<>` lets the compiler guess the type.
9. **Erasure** = type information is removed at compile time.
10. **Letters** = `T` type, `E` element, `K` key, `V` value.

### Syntax
```java
class Name<T> { T f; T m(T p) { return p; } }
```

### Example
```java
class Gen<T> {
    T ob;
    Gen(T o) { ob = o; }
    T getOb() { return ob; }
}
Gen<Integer> g = new Gen<>(88);
```

### Exam tip
Write the class with three T lines first, then one object. 8 minutes.

---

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

A generic class takes a type parameter.
The same class then works with any object type.
The compiler checks every use.

Source: *Syllabus topic, not printed in these eight papers*.

---
## Q23. Explain a generic class with two type parameters

### Definition
A two parameter class (a generic with two types) has two blanks.
Each blank takes its own type.
Like a form with two labelled boxes.

### Remember
**D-O-F-G-E** = Declaration, Order, Free pair, Getters, Erasure.

### Points
1. **Declaration** = `class TwoGen<T, V>`.
2. **Use** = `TwoGen<Integer, String>`.
3. **Order** = arguments must match the parameter order.
4. **Each one** = a field type or a return type.
5. **Free pair** = any two types may be chosen.
6. **Diamond** = guesses both types from the arguments.
7. **Good fit** = a pair, or key and value.
8. **Getters** = `getOb1()` returns `T`, `getOb2()` returns `V`.
9. **No cast** = the caller gets the exact types back.
10. **Erasure** = both parameters become `Object` at run time.

### Syntax
```java
class Name<T, V> { T a; V b; }
```

### Example
```java
class TwoGen<T, V> {
    T ob1; V ob2;
    TwoGen(T a, V b) { ob1 = a; ob2 = b; }
}
TwoGen<Integer, String> t = new TwoGen<>(88, "Generics");
```

### Exam tip
Write the class line with two parameters first, then the object. 8 minutes.

---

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

### Definition
The general form has a name and a list of type parameters.
A bound limits what may fill a parameter.
Like a form with named blanks and a rule for each.

### Remember
**F-L-B-I-E** = Form, List, Bound, Interface, Erasure.

### Points
1. **Form** = `class class-name<type-param-list> { }`.
2. **List** = one or more names, separated by commas.
3. **Bound** = an optional limit, written with `extends`.
4. **Both** = `extends` works for a class or interface.
5. **Interface** = `interface Name<T>` uses the same list.
6. **Method** = its list goes before the return type.
7. **Object only** = so `Stats<int>` fails to compile.
8. **No new T** = `new T()` and `new T[10]` are illegal.
9. **Static** = no type parameter in a static member.
10. **Erasure** = the parameter becomes its bound, or `Object`.

### Syntax
```java
class Name<T1, T2 extends Bound> { }
```

### Example
```java
class Stats<T extends Number> {
    T[] nums;
    Stats(T[] o) { nums = o; }
    double first() { return nums[0].doubleValue(); }
}
Stats<Integer> s = new Stats<>(new Integer[]{1, 2});
```

### Exam tip
Write the general form line first, then one bound. 8 minutes.

---

## Last minute revision

- An enum is a class with a fixed list of constant objects.
- `values()` returns all constants in declaration order.
- `valueOf()` turns an exact name into its constant.
- `ordinal()` gives the position, and counting starts at 0.
- `compareTo()` compares two constants by that position.
- `equals()` checks identity, so it acts like `==`.
- Java has eight wrappers, all in `java.lang`.
- `Number` is the parent of the six numeric wrappers.
- Boxing turns a value into a wrapper object.
- Unboxing brings the value back out.
- Autoboxing and auto-unboxing are done by the compiler.
- A generic class is written as `class Gen<T> { }`.
- Two type parameters are written as `class TwoGen<T, V> { }`.
- Erasure removes type information at compile time.

Read the Remember letters first, then say the points.
That order works in the exam hall.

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

The general form is `class name<T1, T2>`.
The bounds are optional and use `extends`.
The type arguments at object creation decide the real types.

Source: *Syllabus topic, not printed in these eight papers*.

---

## Last minute revision

A quick list to recall the key terms.

- An enumeration is a class with a fixed list of constants.
- `values()` has the form `public static enum-type[] values()`.
- `valueOf()` has the form `public static enum-type valueOf(String)`.
- `ordinal()` gives the position of a constant, starting at 0.
- `compareTo()` compares two constants by their ordinal.
- `equals()` checks identity, and it acts like `==`.
- A type wrapper is a class that holds one simple value.
- Java has eight wrappers, and all of them live in `java.lang`.
- `Number` is the parent of the six numeric wrappers.
- Boxing turns a simple value into a wrapper object.
- Unboxing turns a wrapper object back into a simple value.
- Auto-boxing means the compiler does the boxing for you.
- Auto-unboxing means the compiler does the unboxing for you.
- A generic class is written as `class Gen<T> { }`.
- Two type parameters are written as `class TwoGen<T, V> { }`.
- Type erasure removes generic type information at compile time.

Three short lines cover most of the module.
An enum is a class with a fixed set of constant objects.
It also gives two free methods, `values()` and `valueOf()`.
A type wrapper is the object form of a simple value.
Autoboxing and unboxing move values between the two forms.
A generic class takes its type as a parameter.
That gives compile time type safety and removes casts.
