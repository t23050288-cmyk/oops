# Module 5 — All Definitions Cheat Sheet (Easy to Understand & Tell to Ma'am)

> Each concept: **simple definition → key points to remember → syntax (if applicable)**

---

## 1. Enumeration (enum)

**What it is:** An enumeration is a special class that holds a fixed list of named constants.

**Points to remember:**
- Declared with the `enum` keyword instead of `class`.
- Each name in the list is a public static final object of that enum type.
- Type safe, so you cannot assign a value outside the list.
- Can have fields, constructors and methods, and can implement an interface.
- Used for fixed sets such as days, directions, states.

**Syntax:**
```java
enum Day { MON, TUE, WED }
Day d = Day.MON;
```

---

## 2. values() and valueOf()

**What it is:** `values()` returns all constants as an array, and `valueOf()` returns the constant whose name matches the string given.

**Points to remember:**
- Both are added by the compiler automatically, you do not write them.
- `values()` returns the constants in declaration order.
- `valueOf("MON")` returns `Day.MON`, and throws `IllegalArgumentException` if the name is wrong.
- The string must match exactly, including capital letters.

**Syntax:**
```java
for (Day d : Day.values()) System.out.println(d);
Day d = Day.valueOf("MON");
```

---

## 3. ordinal() and compareTo()

**What it is:** `ordinal()` gives the position of a constant in the list, starting from zero, and `compareTo()` compares two constants by that position.

**Points to remember:**
- `ordinal()` of the first constant is 0.
- `compareTo()` returns a negative number, zero, or a positive number, like comparing integers.
- `equals()` and `==` both work for enum constants because each constant is a single object.

**Syntax:**
```java
Day.MON.ordinal();          // 0
Day.MON.compareTo(Day.WED); // negative
```

---

## 4. Enum with Constructor, Fields and Methods

**What it is:** An enum can store extra data with each constant and can have its own methods.

**Points to remember:**
- Constants can carry values, for example `MON(1)`.
- The constructor runs once for each constant, at class load time.
- Enum constructors are implicitly private.
- Each constant can also override a method separately.

**Syntax:**
```java
enum Day { MON(1), TUE(2); private int n; Day(int n) { this.n = n; } int get() { return n; } }
```

---

## 5. Type Wrapper (Wrapper Class)

**What it is:** A wrapper class is a class that holds a primitive value inside an object.

**Points to remember:**
- Eight wrappers: `Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`, `Character`, `Boolean`.
- Needed because collections and generics store objects, not primitives.
- They also give useful methods such as parsing and converting.
- Two ways to create: constructor (now deprecated) and `valueOf()`.

**Syntax:**
```java
Integer i = Integer.valueOf(10);
```

---

## 6. Common Wrapper Methods

**What it is:** The ready-made methods on wrapper classes for conversion and inspection.

**Points to remember:**
- `parseInt(String)`, `parseDouble(String)` convert a string into a primitive.
- `valueOf()` returns a wrapper object.
- `intValue()`, `doubleValue()` take the primitive back out.
- `toString()` gives the text form, `compareTo()` compares two wrappers.
- `MAX_VALUE` and `MIN_VALUE` give the range of the type.

**Syntax:**
```java
int n = Integer.parseInt("123");
String s = Integer.toString(n);
```

---

## 7. Autoboxing

**What it is:** Autoboxing is the automatic conversion of a primitive into its wrapper object by the compiler.

**Points to remember:**
- You write `Integer i = 10;` and the compiler inserts `Integer.valueOf(10)`.
- Happens when passing a primitive to a method that needs an object.
- Removes the need to call constructors or `valueOf()` by hand.

**Syntax:**
```java
Integer i = 100;          // primitive to object
```

---

## 8. Unboxing

**What it is:** Unboxing is the automatic conversion of a wrapper object back into its primitive.

**Points to remember:**
- You write `int n = i;` and the compiler inserts `i.intValue()`.
- Happens in arithmetic, comparison and assignment.
- Unboxing a `null` wrapper throws `NullPointerException`, so null needs a check.

**Syntax:**
```java
Integer i = 100; int n = i;   // object to primitive
```

---

## 9. Autoboxing in Expressions and Methods

**What it is:** The compiler boxes and unboxes automatically inside arithmetic, comparisons and method calls.

**Points to remember:**
- In `i + 1`, `i` is unboxed, the sum is computed as a primitive, then boxed again if stored in a wrapper.
- A method that takes `Integer` can be called with an `int` directly.
- Wrapper caching: `Integer.valueOf()` returns cached objects from -128 to 127, so `==` can be true there but false outside that range. Use `equals()` for value comparison.

**Syntax:**
```java
Integer i = 10; i++;            // unbox, add, box
void show(Integer x) { }  show(5);
```

---

## 10. Generics

**What it is:** Generics let a class, interface or method work with a type given later, while keeping type safety at compile time.

**Points to remember:**
- Written with angle brackets, for example `Box<T>`.
- Gives compile time type checking, so wrong types are caught early.
- Removes the need for casting.
- Works only with objects, not primitives, so wrappers are used.
- Type erasure removes the type information at run time, so generics do not exist at run time.

**Syntax:**
```java
class Box<T> { T value; void set(T v) { value = v; } T get() { return value; } }
Box<Integer> b = new Box<>();
```

---

## 11. Generic Method

**What it is:** A method that declares its own type parameter, written before the return type.

**Points to remember:**
- The type parameter is declared inside angle brackets before the return type.
- The compiler works out the type from the arguments.
- Static methods can be generic, and must declare their own type parameter.

**Syntax:**
```java
static <T> void print(T item) { System.out.println(item); }
```

---

## 12. Bounded Types

**What it is:** A bound restricts which types are allowed, using `extends` in the type parameter.

**Points to remember:**
- `<T extends Number>` accepts only `Number` and its subclasses.
- `extends` is used for classes and interfaces in a bound.
- A class bound must come first, then interfaces, separated by `&`.
- It allows calling the bound's methods inside the generic code.

**Syntax:**
```java
class Stats<T extends Number> { }
```

---

## 13. Wildcard

**What it is:** A wildcard `?` stands for an unknown type in a generic argument.

**Points to remember:**
- `<?>` means any type, read only in practice.
- `<? extends Number>` means `Number` or a subclass, used for reading.
- `<? super Integer>` means `Integer` or a superclass, used for writing.
- Wildcards are used in method parameters, not in class declarations.

**Syntax:**
```java
void show(java.util.List<? extends Number> list) { }
```

---

## 14. Generic Interface and Generic Class Hierarchy

**What it is:** An interface can also take a type parameter, and a generic class can extend another generic class.

**Points to remember:**
- `interface Pair<K, V> { }` declares two type parameters.
- An implementing class can fix the types or stay generic.
- A subclass must repeat or fix the parent's type parameter.

**Syntax:**
```java
interface Pair<K, V> { K getKey(); V getValue(); }
class OrderedPair<K, V> implements Pair<K, V> { public K getKey() { return null; } public V getValue() { return null; } }
```
