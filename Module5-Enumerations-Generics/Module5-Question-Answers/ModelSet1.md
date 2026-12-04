# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: ModelSet1

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Discuss values() and value Of() methods in Enumerations with suitable examples.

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

---

## Q.10(c) Explain auto-boxing/unboxing in expressions.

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

---
