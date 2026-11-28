# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: ModelSet1

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Discuss values() and value Of() methods in Enumerations with suitable examples.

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

---

## Q.10(c) Explain auto-boxing/unboxing in expressions.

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

---
