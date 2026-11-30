# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: ModelSet1

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Discuss values() and value Of() methods in Enumerations with suitable examples.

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

---

## Q.10(c) Explain auto-boxing/unboxing in expressions.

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

---
