# Module 5 — Enumerations, Type Wrappers, Autoboxing and Generics
## Paper: JuneJuly2024

Questions from this paper that belong to Module 5, with full answers.

---

## Q.9(c) Explain the use of Type wrappers in Java with example.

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

---

## Q.10(c) Explain the concept of autoboxing/unboxing in expressions and methods.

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

---
