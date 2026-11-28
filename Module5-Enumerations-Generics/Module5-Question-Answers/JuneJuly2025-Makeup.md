# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Implement Java code to demonstrate auto-boxing and auto-unboxing of type wrappers.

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

---

## Q.10(a) Define inter-thread communication, enumeration, type wrappers, auto-boxing and auto-unboxing in Java.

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

---

## Q.10(b) Explain with syntax values( ) and values of ( ) methods in Java.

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

---
