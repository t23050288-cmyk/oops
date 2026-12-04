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
