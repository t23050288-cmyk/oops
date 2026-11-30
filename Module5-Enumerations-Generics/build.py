import json, re

d = json.load(open('/tmp/parts.json'))
orig = open('Module5-Answers.md').read().split('\n')

# exact table block from the original
t0 = next(i for i, l in enumerate(orig) if l.startswith('### Where each question comes from'))
t1 = t0
while t1 + 1 < len(orig) and (orig[t1 + 1].startswith('|') or orig[t1 + 1].strip() == ''):
    t1 += 1
while orig[t1].strip() == '':
    t1 -= 1
TABLE = '\n'.join(orig[t0:t1 + 1])

HEADER = '''# JAVA Module 5 Answers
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

''' + TABLE + '''

Generics is the one gap. None of the eight papers prints a generics question. The
syllabus still lists three generics sub topics, and they are easy marks. So Q.22
to Q.24 cover them from the textbook. If a generics question comes in your paper,
those three answers are ready.

---
'''

B = {}

B[1] = ['''*Dec2024-Jan2025, Q.10(a) - 10 marks*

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

### Example

```java
enum Apple { A, B, C, D, E }     // five constants

Apple[] all = Apple.values();    // all five constants
Apple ap = Apple.valueOf("C");   // the constant C
int pos = ap.ordinal();          // pos is 2
```

### Syntax

```java
public static enum-type[] values()            // all constants
public static enum-type valueOf(String str)   // one constant
```''', '''### Conclusion

An enum is a fixed list of constants. `values()` walks the list, and
`valueOf()` turns a name into a constant.

---''']

B[2] = ['''*JuneJuly2025, Q.9(b) - 10 marks*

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

#### Example

```java
enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

Day d = Day.WED;                 // one constant
System.out.println(d.ordinal()); // 2
Day[] all = Day.values();        // all seven constants
```

#### Syntax

```java
enum Day { MON, TUE, WED }        // declaration form
Day d = Day.valueOf("TUE");       // use form
```''', '''The output shows three useful facts. `name()` returns the same text as printing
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

#### Example

```java
Integer iOb = Integer.valueOf(75);   // wrapper object
int n = iOb.intValue();              // value back out
int m = Integer.parseInt("123");     // text to int
```

#### Syntax

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);
primitiveType value = objectName.xxxValue();
```''', '''### Conclusion

An enum gives a fixed list of constants. A type wrapper gives a primitive value an
object form, so generics can use it.

---''']

B[3] = ['''*JuneJuly2025-Makeup, Q.10(a) - 5 marks*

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

### Example

```java
enum Color { RED, GREEN, BLUE }        // enumeration
Integer old = Integer.valueOf(25);     // manual boxing
Integer auto = 99;                     // auto-boxing
int plain = auto;                      // auto-unboxing
```

### Syntax

```java
enum EnumName { C1, C2, C3 }              // enumeration form
WrapperType objectName = primitiveValue;  // auto-boxing form
```''', '''### Conclusion

An enum is a named constant object. A type wrapper is an object with a primitive
inside. Auto-boxing and auto-unboxing move values between the two forms.

---''']

B[4] = ['''*JuneJuly2025-Makeup, Q.10(b) - 5 marks*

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

### Example

```java
Apple[] all = Apple.values();     // array of constants
Apple ap = Apple.valueOf("D");    // one constant from its name
boolean same = (ap == Apple.D);   // true, same object
```

### Syntax

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
```''', '''### Conclusion

`values()` gives the whole list in order. `valueOf()` turns a
constant name back into the constant object.

---''']

B[5] = ['''*Dec2025-Jan2026, Q.9(c) - 6 marks*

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

### Example

```java
enum Season { SUMMER, RAINY, WINTER }

Season s = Season.valueOf("RAINY");   // s is RAINY
for (Season x : Season.values()) {    // walks all three
    System.out.println(x);
}
```

### Syntax

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
```''', '''### Conclusion

`values()` walks the whole enum in declaration order. `valueOf()` turns a name
string into the constant object.

---''']

B[6] = ['''*Dec2025-Jan2026, Q.10(b) - 7 marks*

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

### Example

```java
int r = B.compareTo(D);        // -2
int s = D.compareTo(B);        // +2
boolean e = (B.equals(D));     // false
```

### Syntax

```java
int result = constantA.compareTo(constantB);   // negative, zero or positive
boolean same = constantA.equals(constantB);    // true for the same constant
```''', '''### Conclusion

`compareTo()` orders constants by their declaration position. `equals()` checks
identity, so enums are safe to sort and search.

---''']

B[7] = ['''*ModelSet1, Q.9(c) - 6 marks*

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

### Example

```java
Month[] months = Month.values();   // 12 constants
Month m = Month.valueOf("AUG");    // m is AUG
System.out.println(m.ordinal());   // 7
```

### Syntax

```java
enum-type[] array = enum-type.values();
enum-type constant = enum-type.valueOf(String str);
```''', '''### Conclusion

`values()` shows the full constant list in declaration order. `valueOf()` turns a
name string back into its constant, which menu programs need.

---''']

B[8] = ['''*BCS306A11, Q.10(a) - 6 marks*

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

### Example

```java
enum Direction { NORTH, EAST, SOUTH, WEST }

Direction[] dirs = Direction.values();      // four constants
Direction d = Direction.valueOf("SOUTH");   // one constant
```

### Syntax

```java
public static enum-type[] values()
public static enum-type valueOf(String str)
```''', '''### Conclusion

The syntax is short. `enum-type[] a = enum-type.values()` gives the whole list.
`enum-type c = enum-type.valueOf("NAME")` gives one constant.

---''']

B[9] = ['''*Dec2023-Jan2024, Q.10(a) - 6 marks*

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

### Example

```java
Integer iOb = Integer.valueOf(100);   // int inside an object
int i = iOb.intValue();               // value back out
char c = Character.toUpperCase('a');  // character helper
```

### Syntax

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);
primitiveType value = objectName.xxxValue();
```''', '''### Conclusion

Java has eight type wrappers, one for each primitive. Each one stores a primitive as
an object and offers conversion methods and useful limits.

---''']

B[10] = ['''*JuneJuly2024, Q.9(c) - 6 marks*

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

### Example

```java
Integer iOb = Integer.valueOf(100);    // object form of an int
int n = Integer.parseInt("123");       // text to int
String s = Integer.toBinaryString(10); // int to binary text
```

### Syntax

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);
int number = Integer.parseInt(String text);
```''', '''### Conclusion

Type wrappers turn primitives into objects. They also
give ready made conversion and testing methods.

---''']

B[11] = ['''*Dec2024-Jan2025, Q.10(b) - 10 marks*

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

### Example

```java
Integer iOb = Integer.valueOf(100);   // manual boxing
Integer auto = 100;                   // auto-boxing
int plain = auto;                     // auto-unboxing
auto++;                               // unbox, add one, box again
```

### Syntax

```java
Integer objectName = primitiveValue;   // auto-boxing form
primitiveType value = objectName;      // auto-unboxing form
```''', '''### Conclusion

Type wrappers give a primitive an object form. Auto-boxing and auto-unboxing move
values between the two forms without manual method calls.

---''']

B[12] = ['''*BCS306A11, Q.10(b) - 6 marks*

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

### Example

```java
Integer iOb = Integer.valueOf(100);
int i = iOb.intValue();            // 100
int n = Integer.parseInt("250");   // 250
System.out.println(Integer.MAX_VALUE);
```

### Syntax

```java
int number = Integer.parseInt(String text);
int big = Integer.MAX_VALUE;
```''', '''### Conclusion

The numeric wrappers share the `xxxValue()` methods. They add
parsing, formatting, comparison and limit constants of their own.

---''']

B[13] = ['''*Dec2023-Jan2024, Q.9(c) - 8 marks*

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

### Example

```java
Integer iOb = Integer.valueOf(500);
int i = iOb;              // auto-unboxing, i is 500
int j = iOb.intValue();   // manual unboxing
Double dOb = 9.75;
double d = dOb;           // d is 9.75
```

### Syntax

```java
primitiveType value = wrapperObject;              // auto-unboxing form
primitiveType value = wrapperObject.intValue();   // manual form
```''', '''### Conclusion

Unboxing takes the primitive out of a wrapper. Since JDK 5 the compiler
does it wherever a primitive is needed.

---''']

B[14] = ['''*Dec2023-Jan2024, Q.10(b) - 6 marks*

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

### Example

```java
Integer iOb = 100;
++iOb;                        // iOb is 101
Integer r = iOb * 2;          // unbox, multiply, box
boolean b = iOb > 50;         // unbox, compare
```

### Syntax

```java
Integer resultName = wrapperName operator value;   // unbox, operate, box
```''', '''### Conclusion

In an expression Java unboxes the operands. It runs the operator on primitives.
Then it boxes the result if it goes into a wrapper.

---''']

B[15] = ['''*JuneJuly2024, Q.10(c) - 6 marks*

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

### Example

```java
static int square(Integer v) { return v * v; }   // unboxed inside
static Integer makeBox(int v) { return v; }      // boxed on return

square(7);              // 7 is boxed at the call
int x = makeBox(25);    // result is unboxed
```

### Syntax

```java
returnType methodName(WrapperType param) { }   // argument boxed at the call
WrapperType methodName(primitiveType param) { return value; }  // boxed on return
```''', '''### Conclusion

Auto-boxing and auto-unboxing let primitives and wrappers mix freely. The compiler
inserts every conversion for you.

---''']

B[16] = ['''*JuneJuly2025, Q.10(b) - 10 marks*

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

### Example

```java
Integer a = 10;        // auto-boxing
int b = a;             // auto-unboxing
Integer c = a + 5;     // unbox, add, box
```

### Syntax

```java
WrapperType objectName = primitiveValue;   // auto-boxing
primitiveType value = objectName;          // auto-unboxing
```''', '''### Conclusion

Autoboxing is the automatic primitive to wrapper conversion. Inside an expression
it lets wrapper objects join ordinary arithmetic like plain values.

---''']

B[17] = ['''*JuneJuly2025-Makeup, Q.9(c) - 10 marks*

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

### Example

```java
Integer[] nums = { 10, 20, 30 };   // auto-boxing in an array
int total = 0;
for (Integer n : nums) total = total + n;   // auto-unboxing
Double price = 99.5;               // auto-boxing
double gst = price * 0.18;         // auto-unboxing
```

### Syntax

```java
Integer[] arrayName = { value1, value2 };   // boxing in an array
int total = total + arrayName[0];           // unboxing in arithmetic
```''', '''### Conclusion

Auto-boxing and auto-unboxing work with every wrapper class. They also work in every
place where a primitive and an object type meet.

---''']

B[18] = ['''*Dec2025-Jan2026, Q.10(c) - 6 marks*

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

### Example

```java
Integer iOb = 10;
iOb++;                 // 11
Integer res = iOb * 2; // 22
boolean b = res > 25;  // false
```

### Syntax

```java
wrapperName++;                                 // unbox, increment, box
WrapperType resultName = wrapperName * value;  // unbox, multiply, box
```''', '''### Conclusion

In an expression Java unboxes the wrapper operands first. It runs the operator on
plain values. Then it boxes the result if it is stored in a wrapper.

---''']

B[19] = ['''*ModelSet1, Q.10(c) - 6 marks*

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

### Example

```java
Integer iOb = 5;
Double dOb = 2.5;
double total = iOb + dOb;   // both unboxed, 7.5
int half = iOb / 2;         // 2, integer division
```

### Syntax

```java
double totalName = wrapperOne + wrapperTwo;         // unbox both, add
WrapperType resultName = wrapperOne + wrapperTwo;   // then box
```''', '''### Conclusion

In expressions the wrapper objects are unboxed first. The arithmetic follows the
normal primitive rules, and the result is boxed only for a wrapper.

---''']

B[20] = ['''*BCS306A11, Q.10(c) - 8 marks*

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

### Example

```java
Integer iOb = Integer.valueOf(75);   // type wrapper, manual boxing
Integer auto = 75;                   // auto-boxing
int plain = auto;                    // auto-unboxing
int sum = auto + 25;                 // unboxing in arithmetic
```

### Syntax

```java
WrapperType objectName = WrapperType.valueOf(primitiveValue);  // wrapper form
primitiveType value = objectName;                              // unboxing form
```''', '''### Conclusion

A type wrapper holds a primitive as an object. Autoboxing and unboxing move values
between the two forms. No manual calls are needed.

---''']

B[21] = ['''*Syllabus sub topic, not printed as a separate question in these eight papers*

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

### Example

```java
Boolean flag = true;      // auto-boxing
Character ch = 'x';       // auto-boxing
boolean b = flag;         // auto-unboxing
char c = ch;              // auto-unboxing
```

### Syntax

```java
Boolean flagName = booleanValue;   // auto-boxing of a boolean
char letterName = charWrapper;     // auto-unboxing of a Character
```''', '''### Conclusion

`Boolean` and `Character` box like the numeric wrappers.
They give `booleanValue()` and `charValue()` instead of the `Number` methods.

---''']

B[22] = ['''*Syllabus topic, not printed in these eight papers*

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

### Example

```java
class Gen<T> {
    T ob;                       // field of type T
    Gen(T o) { ob = o; }        // constructor takes T
    T getOb() { return ob; }    // returns T
}
Gen<Integer> iOb = new Gen<>(88);
```

### Syntax

```java
class ClassName<T> { T fieldName; T methodName(T param) { } }
ClassName<ActualType> objectName = new ClassName<>(value);
```''', '''### Conclusion

A generic class takes a type parameter. The same class then
works with any reference type, and the compiler checks every use.

---''']

B[23] = ['''*Syllabus topic, not printed in these eight papers*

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

### Example

```java
class TwoGen<T, V> {
    T ob1;
    V ob2;
    TwoGen(T o1, V o2) { ob1 = o1; ob2 = o2; }
}
TwoGen<Integer, String> tg = new TwoGen<>(88, "Generics");
```

### Syntax

```java
class ClassName<T, V> { T fieldOne; V fieldTwo; }
ClassName<ActualType1, ActualType2> objectName = new ClassName<>(value1, value2);
```''', '''### Conclusion

A generic class can take two type parameters.
Each object then supplies its own pair of type arguments in the same order.

---''']

B[24] = ['''*Syllabus topic, not printed in these eight papers*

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

### Example

```java
class Stats<T extends Number> {
    T[] nums;
    Stats(T[] o) { nums = o; }
    double average() { ... }
}
Stats<Integer> s1 = new Stats<>(ints);
```

### Syntax

```java
class ClassName<T1, T2> { }
class ClassName<T extends Bound> extends Parent<T> { }
```''', '''### Conclusion

The general form is `class name<T1, T2>`. The bounds are optional and use
`extends`. The type arguments at object creation decide the real types.

---''']

REV = '''## Last minute revision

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
'''

parts = [HEADER]
for n, q in enumerate(d['qs'], 1):
    bodies = list(B[n])
    _src = bodies[0].split('\n')[0].strip()
    assert _src.startswith('*') and _src.endswith('*'), _src
    bodies[0] = bodies[0].split('\n', 1)[1].lstrip('\n')
    assert bodies[-1].rstrip().endswith('---')
    bodies[-1] = bodies[-1].rstrip()[:-3].rstrip() + '\n\nSource: ' + _src + '.\n\n---'
    segs = q['segs']
    texts = [s for s in segs if s['type'] == 'text']
    assert len(texts) == len(bodies), (n, len(texts), len(bodies))
    parts.append(q['heading'])
    bi = 0
    for s in segs:
        if s['type'] == 'text':
            parts.append(bodies[bi].strip('\n'))
            bi += 1
        else:
            parts.append('\n'.join(s['lines']).strip('\n'))
parts.append(REV)

_txt = '\n\n'.join(p for p in parts if p.strip() != '')
_txt = re.sub(r'^#{3,4} Example$', '**Example:**', _txt, flags=re.M)
_txt = re.sub(r'^#{3,4} Syntax$', '**Syntax:**', _txt, flags=re.M)
_txt = re.sub(r'^#{3,4} Conclusion$', '**Conclusion:**', _txt, flags=re.M)
out = _txt
out = re.sub(r'\n{3,}', '\n\n', out) + '\n'
open('Module5-Answers.md', 'w').write(out)
print('written', len(out))
