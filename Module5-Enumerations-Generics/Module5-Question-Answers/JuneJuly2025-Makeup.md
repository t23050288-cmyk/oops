# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Implement Java code to demonstrate auto-boxing and auto-unboxing of type wrappers.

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

---

## Q.10(a) Define inter-thread communication, enumeration, type wrappers, auto-boxing and auto-unboxing in Java.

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

---

## Q.10(b) Explain with syntax values( ) and values of ( ) methods in Java.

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

---
