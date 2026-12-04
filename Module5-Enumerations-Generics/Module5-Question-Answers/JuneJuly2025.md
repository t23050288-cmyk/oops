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

---
