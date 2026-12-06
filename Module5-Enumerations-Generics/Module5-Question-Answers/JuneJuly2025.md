# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2025

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(b) Explain the followings: (i) Enumeration (ii) Type wrappers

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

---

## Q.10(b) What is Autoboxing? Write a Java Program that demonstrates autoboxing/unboxing occurs inside expressions.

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

---
