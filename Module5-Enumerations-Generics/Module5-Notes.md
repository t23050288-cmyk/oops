# Module 5: Enumerations, Type Wrappers, Autoboxing and Generics

Covers: enumerations, `values()` and `valueOf()`, `ordinal()` and `compareTo()`,
enum with constructor and methods, enum in `switch`, type wrappers, the eight
wrapper classes, wrapper methods, autoboxing, unboxing, autoboxing in expressions
and methods, generics, generic class, generic method, bounded types, wildcards,
generic interfaces, type erasure.

Source: 3rd semester lecture notes (Chapter 12, Enumerations) plus the verified
Module 5 answer file for the generics part.

---

## 1. Enumerations

An enumeration is a list of named constants written with the `enum` keyword. Java
treats that list as a class type, and each name in the list is an object of that
class. It is used when a variable must hold one value from a small fixed set.

**Points:**
1. Declared with the keyword `enum`, which came in JDK 5.
2. Each constant is implicitly `public`, `static` and `final`.
3. The constants are self typed, so `A` in `enum Apple` has the type `Apple`.
4. Every enum automatically extends `java.lang.Enum`, so it cannot extend another class.
5. An enum is implicitly `final`, so no class can extend it.
6. You cannot create an enum object with `new`. The constants are the only objects.
7. An enum can have fields, a constructor, methods and interfaces.
8. Two methods, `values()` and `valueOf()`, are added to every enum automatically.

**Syntax:**
```java
enum Apple { A, B, C, D, E }
```

**Example:**
```java
enum Apple { A, B, C }
Apple ap = Apple.B;              // B is an object of type Apple
```

---

## 2. values() and valueOf()

`values()` gives you all the constants of an enum as an array, in declaration
order. `valueOf()` does the opposite job: you give a name as a string and it gives
back that constant object. Together they let a program walk the list or look up
one constant by name.

**Points:**
1. General form of `values()` is `public static enum-type[] values()`.
2. General form of `valueOf()` is `public static enum-type valueOf(String str)`.
3. Both are static, so they are called on the enum name, not on a constant.
4. `values()` returns a new array each call, so changing it does not harm the enum.
5. The array length gives the number of constants, as in `Apple.values().length`.
6. `valueOf()` is strict about spelling and capital letters.
7. A wrong name throws `IllegalArgumentException`, and `null` throws `NullPointerException`.
8. `values()` is used with the for each loop to visit every constant.

**Syntax:**
```java
Apple[] all = Apple.values();          // all constants
Apple ap = Apple.valueOf("C");         // name string to constant
```

**Example:**
```java
for (Apple a : Apple.values())
    System.out.println(a + " " + a.ordinal());   // A 0, B 1, C 2
```

---

## 3. ordinal() and compareTo()

Every constant knows its position in the declaration list. `ordinal()` returns
that position as an int, counting from 0. `compareTo()` uses the same positions to
tell you which of two constants comes first.

**Points:**
1. `ordinal()` returns 0 for the first constant, 1 for the second, and so on.
2. `name()` returns the constant name as a string, which is not the same as `ordinal()`.
3. An enum implements `Comparable`, so `compareTo()` is ready without extra code.
4. `a.compareTo(b)` returns a negative number if `a` comes before `b`, zero if they are the same, and a positive number if `a` comes after `b`.
5. The number is the difference of the two ordinals, so `B.compareTo(D)` gives -2.
6. `equals()` works like `==` for enums and is `final`, so it cannot be broken.
7. `compareTo()` throws `NullPointerException` for a `null` argument and `ClassCastException` for a constant of another enum.
8. Because enums are comparable, they sort in their declaration order in `TreeSet` and `Arrays.sort()`.

**Syntax:**
```java
int pos = ap.ordinal();            // 0, 1, 2 ...
int r = a.compareTo(b);            // negative, zero or positive
```

**Example:**
```java
System.out.println(Apple.B.compareTo(Apple.D));   // -2
```

---

## 4. enum with Constructor and Methods

An enum can carry data. Each constant can pass values to a private constructor,
and the enum can have methods that use those values. This turns a plain list of
names into a small class with real behaviour.

**Points:**
1. Arguments are written after each constant name, as in `A(10), B(9)`.
2. The constant list ends with a semicolon when the enum has more members.
3. The constructor is implicitly `private`. You cannot write `public` on it.
4. The constructor runs once for each constant, when the enum class is loaded.
5. Each constant gets its own copy of the instance variables.
6. You cannot call the constructor yourself, because `new` is not allowed.
7. A method such as `getPrice()` is called on a constant, as in `Apple.B.getPrice()`.
8. All constants must supply arguments if the only constructor needs them.

**Syntax:**
```java
enum Apple { A(10), B(9), C(12); private int price;
             Apple(int p) { price = p; } int getPrice() { return price; } }
```

**Example:**
```java
System.out.println(Apple.B.getPrice());   // 9
```

---

## 5. enum in switch

An enum works very well inside a `switch`. The switch expression is a constant of
the enum type, and each `case` label is written with the bare constant name. This
is often cleaner than a chain of `if` and `equals()` tests.

**Points:**
1. The switch expression must be of the enum type, as in `switch (d)`.
2. `case` labels are written without the enum name, so `case WED:` is correct and `case Day.WED:` is an error.
3. Only constants of that same enum may appear as labels.
4. `break` is still needed, or control falls through to the next case.
5. Several labels may share one block, as in `case SAT: case SUN:`.
6. `default` is allowed and catches any constant you did not list.
7. The compiler checks the labels, so a spelling mistake is caught at compile time.
8. `switch` on an enum is type safe, because no other value can enter the switch.

**Syntax:**
```java
switch (d) { case SAT: case SUN: System.out.println("Weekend"); break;
             default: System.out.println("Working day"); }
```

**Example:**
```java
Day d = Day.SUN;
switch (d) { case SUN: System.out.println("Holiday"); break; default: System.out.println("Work"); }
```

---

## 6. Type Wrappers

A type wrapper is a class that holds one primitive value inside an object. Java
needs such classes because some features, like generics and collections, accept
only objects and refuse primitives. The wrapper gives the primitive an object form.

**Points:**
1. Each of the eight primitive types has one matching wrapper class.
2. All eight wrappers are in `java.lang`, so no import is needed.
3. The six numeric wrappers extend `java.lang.Number`. `Character` and `Boolean` do not.
4. `Number` declares `byteValue()`, `shortValue()`, `intValue()`, `longValue()`, `floatValue()` and `doubleValue()`.
5. Wrapper classes are `final` and their objects are immutable.
6. Wrapping a value in an object is called boxing, and taking it out is called unboxing.
7. A wrapper reference can be `null`, which a primitive cannot be.
8. Wrappers are required by generics and by the collections framework.

**Syntax:**
```java
Integer iOb = Integer.valueOf(100);   // primitive into an object
int i = iOb.intValue();               // value taken back out
```

**Example:**
```java
Double dOb = Double.valueOf(2.5);
System.out.println(dOb.doubleValue());   // 2.5
```

---

## 7. The Eight Wrapper Classes

There is exactly one wrapper for each primitive type. The names are easy to
remember, because most of them are just the primitive name with a capital letter.
`int` and `char` are the two exceptions.

**Points:**
1. `byte` goes with `Byte` and `short` with `Short`.
2. `int` goes with `Integer`, not `Int`.
3. `long` goes with `Long` and `float` with `Float`.
4. `double` goes with `Double`.
5. `char` goes with `Character`, not `Char`.
6. `boolean` goes with `Boolean`.
7. The numeric wrappers carry `MAX_VALUE` and `MIN_VALUE`, for example `Integer.MAX_VALUE` is 2147483647.
8. `Character` gives helpers like `isDigit()` and `toUpperCase()`, and `Boolean` gives `parseBoolean()` plus the constants `TRUE` and `FALSE`.

**Syntax:**
```java
Integer i = 10; Character c = 'x'; Boolean b = true; Double d = 1.5;
```

**Example:**
```java
System.out.println(Integer.MAX_VALUE);   // 2147483647
```

---

## 8. Wrapper Methods

Each wrapper offers methods to take the value out in another numeric form, to
parse text into a number, and to read the limits of the type. These methods are
mostly static, so they are called on the class name.

**Points:**
1. `intValue()`, `doubleValue()` and the other `xxxValue()` methods take the value out as a primitive.
2. A conversion to a smaller type can lose data, so `Double.valueOf(45.67).intValue()` gives 45.
3. `parseInt("250")` and `parseDouble("2.5")` are static and turn text into a number.
4. `parseInt()` throws `NumberFormatException` when the text is not a number.
5. `valueOf()` is the modern way to build a wrapper, because the constructors are deprecated since Java 9.
6. `toString()` returns the same text that printing the object gives.
7. `toBinaryString()` and `toHexString()` give the binary and hex form of an int.
8. `equals()` compares the stored values, while `==` compares references, so `equals()` is the right choice for wrappers.

**Syntax:**
```java
int n = Integer.parseInt("250");        // text to int
String s = Integer.toBinaryString(5);   // "101"
```

**Example:**
```java
System.out.println(Integer.parseInt("250") + 1);   // 251
```

---

## 9. Autoboxing

Autoboxing is the automatic wrapping of a primitive into its wrapper object. The
compiler inserts the boxing code for you, so you never call `valueOf()` or the
constructor yourself. This feature came in JDK 5.

**Points:**
1. `Integer iOb = 100;` boxes the int 100 into an `Integer` object.
2. It works in assignments, method arguments, return statements and array initialisers.
3. The compiler adds the boxing call at compile time, so the bytecode still contains it.
4. Autoboxing removes a lot of boring code and prevents small typing errors.
5. It is essential for generics, because `Gen<int>` is illegal and `Gen<Integer>` is correct.
6. It also makes the collections framework easy to use, as in `list.add(5)`.
7. `Integer.valueOf()` may reuse a cached object for values from -128 to 127.
8. Because of that cache, `==` between two boxed small numbers can be true while `equals()` is the safe test.

**Syntax:**
```java
Integer iOb = 100;                 // primitive boxed automatically
list.add(25);                      // int boxed for the collection
```

**Example:**
```java
Integer iOb = 50;
System.out.println(iOb);           // 50
```

---

## 10. Unboxing

Unboxing is the automatic taking out of the primitive value from a wrapper
object. It is the reverse of autoboxing and happens whenever a wrapper is used
where a primitive is needed.

**Points:**
1. `int i = iOb;` unboxes the `Integer` back into an int.
2. It works in assignments, arithmetic, comparisons, method arguments and `switch`.
3. The compiler inserts a call such as `intValue()` for you.
4. Mixed types are unboxed first and then promoted by the normal numeric rules.
5. Unboxing a `null` wrapper throws `NullPointerException`, so check for null first.
6. A method that takes an int can be called with an `Integer`, because the argument is unboxed.
7. Repeated unboxing inside a long loop costs a little speed, so use primitives in hot code.
8. Boxing and unboxing together let you mix primitives and wrappers freely.

**Syntax:**
```java
int i = iOb;                       // wrapper unboxed automatically
int v = iOb.intValue();            // manual unboxing, same result
```

**Example:**
```java
Integer iOb = 25;
int i = iOb;                       // 25
```

---

## 11. Autoboxing in Expressions and Methods

Inside an expression the compiler unboxes the wrapper operands, applies the
operator on primitives, and boxes the result again only if it is stored in a
wrapper. The same automatic conversion works at method calls and returns.

**Points:**
1. Arithmetic operators work on primitives, so both wrapper operands are unboxed first.
2. `++iOb` means unbox, add one, and box the new value.
3. Compound assignment works the same way, so `iOb += 5` is unbox, add, box.
4. Comparison operators unbox both sides, so `iOb > 150` is legal for an `Integer`.
5. A method can take a wrapper parameter and receive a plain primitive, because the argument is boxed at the call.
6. A method can declare a wrapper return type and return a primitive, because the value is boxed on return.
7. A method with a primitive parameter can accept a wrapper argument, because the argument is unboxed.
8. With overloaded methods Java tries widening before boxing, so `f(long)` is picked before `f(Integer)` for an int argument.

**Syntax:**
```java
static int square(Integer v) { return v * v; }   // unboxed inside
Integer r = iOb * 2;                             // unbox, multiply, box
```

**Example:**
```java
Integer iOb = 100;
++iOb;                              // 101
Integer iOb2 = iOb + (iOb / 3);      // 101 + 33 = 134
```

---

## 12. Generics

Generics means writing a class, interface or method in terms of a type parameter
instead of one fixed type. The real type is supplied later, when the code is used.
This gives type safety at compile time and removes the need for casts.

**Points:**
1. Generics came in JDK 5. Before that, general purpose classes stored `Object` and every read needed a cast.
2. A type parameter is a placeholder such as `T`. The real type used is called the type argument.
3. The same class can work with `Integer`, `String` or `Double`, and each use is checked while compiling.
4. `Gen<String>` cannot be assigned to `Gen<Integer>`, so a wrong type is caught early.
5. No cast is needed on the way out, because the getter already returns the right type.
6. A type argument must be a reference type, so `Gen<int>` is illegal. Autoboxing solves that.
7. The diamond operator `<>` lets the compiler infer the type argument, as in `new Gen<>(88)`.
8. Type information is erased at compile time, which is why old non generic code still runs.

**Syntax:**
```java
class Gen<T> { T ob; Gen(T o) { ob = o; } T getOb() { return ob; } }
```

**Example:**
```java
Gen<String> s = new Gen<>("hi");
System.out.println(s.getOb());       // hi, with no cast
```

---

## 13. Generic Class

A generic class declares one or more type parameters in angle brackets after the
class name. The body then uses those parameters as field types, parameter types
and return types. Each object created fixes the real types.

**Points:**
1. The declaration is `class Gen<T>`, and the use is `Gen<Integer> iOb`.
2. The type parameter can be used as a field type, a parameter type and a return type.
3. Two parameters are written as `class TwoGen<T, V>`, and the arguments must be given in the same order.
4. Common letters are `T` for type, `E` for element, `K` for key and `V` for value.
5. The type argument is checked at compile time, so a mismatch is a compile error.
6. A type parameter cannot be used with `new`, as in `new T()`, or in a static member.
7. A subclass can pass the parameter on, as in `class MyGen<T> extends Gen<T>`, or fix it, as in `class IntGen extends Gen<Integer>`.
8. Erasure removes the parameter at compile time, so the running code sees `Object` or the bound.

**Syntax:**
```java
class TwoGen<T, V> { T ob1; V ob2; TwoGen(T a, V b) { ob1 = a; ob2 = b; } }
```

**Example:**
```java
TwoGen<Integer, String> tg = new TwoGen<>(88, "Generics");
System.out.println(tg.ob1 + " " + tg.ob2);   // 88 Generics
```

---

## 14. Generic Method

A generic method declares its own type parameter list just before the return type.
The type is worked out from the arguments at the call, so one method can work with
many types. The method may sit in a normal class or in a generic class.

**Points:**
1. The type parameter list goes before the return type, as in `static <T> T pick(T a, T b)`.
2. The type parameter belongs to that method only, not to the whole class.
3. The compiler infers the type argument from the actual arguments.
4. You may also write the type argument yourself, as in `Util.<String>pick("a", "b")`.
5. A generic method can be static, because its type parameter does not belong to any object.
6. The same method can be called with different types in the same program.
7. A method can have a bound, as in `<T extends Comparable<T>> T max(T a, T b)`.
8. Generic methods remove casts and keep the type checks at compile time.

**Syntax:**
```java
static <T> void show(T[] arr) { for (T x : arr) System.out.print(x + " "); }
```

**Example:**
```java
static <T> T first(T a, T b) { return a; }
System.out.println(first(10, 20));     // 10, type inferred as Integer
```

---

## 15. Bounded Types

A bound puts a limit on which types may be used as a type argument. You write it
with `extends` after the type parameter, and the compiler then allows only that
type or its subclasses. Bounds let generic code call methods of the bound type.

**Points:**
1. The form is `<T extends Number>`, so `Integer` and `Double` are allowed but `String` is not.
2. `extends` is used for a class bound and also for an interface bound, never `implements`.
3. Only one class bound is allowed, because Java has single inheritance of classes.
4. Several interface bounds are allowed, separated by `&`, as in `<T extends Comparable<T> & Serializable>`.
5. Inside the class the type parameter can call the methods of its bound, such as `doubleValue()`.
6. A bad type argument is a compile error, as in `Stats<String>`.
7. A bound also decides what erasure replaces the parameter with. `T extends Number` becomes `Number`.
8. Bounds are useful for maths classes that must work on any numeric wrapper.

**Syntax:**
```java
class Stats<T extends Number> { T[] nums; double first() { return nums[0].doubleValue(); } }
```

**Example:**
```java
Stats<Integer> s1 = new Stats<>(new Integer[]{1, 2, 3});
System.out.println(s1.first());     // 1.0
```

---

## 16. Wildcards

A wildcard is a question mark used as a type argument when you do not want to fix
the exact type. It makes a method accept a family of generic types instead of just
one. There are three forms: unbounded, upper bounded and lower bounded.

**Points:**
1. `?` alone means any type, as in `void show(Gen<?> g)`.
2. `? extends Number` means `Number` or any subclass, which is an upper bound.
3. `? super Integer` means `Integer` or any superclass, which is a lower bound.
4. An upper bounded wildcard is good for reading values out, because you know the type is at least the bound.
5. A lower bounded wildcard is good for writing values in, because the container can hold the type.
6. A wildcard cannot be used to create an object, so `new Gen<?>()` is illegal.
7. A wildcard keeps the method flexible while the compiler still checks the type.
8. `Gen<Integer>` is not a subtype of `Gen<Number>`, and the wildcard `Gen<? extends Number>` covers both.

**Syntax:**
```java
static void show(Gen<?> g) { }
static double sum(Gen<? extends Number> g) { }
```

**Example:**
```java
static void show(Gen<?> g) { System.out.println(g.getOb()); }
show(new Gen<Integer>(5));     // 5
```

---

## 17. Generic Interfaces

An interface can also declare type parameters, and the implementing class then
chooses the real type. This is common in the Java library, for example in
`Comparable<T>` and `List<E>`.

**Points:**
1. The declaration is `interface MinMax<T extends Comparable<T>> { T min(); T max(); }`.
2. A class that implements it must give the type, as in `class MyClass implements MinMax<Integer>`.
3. The class may stay generic itself, as in `class MyClass<T extends Comparable<T>> implements MinMax<T>`.
4. The type argument given by the class must satisfy the bound of the interface.
5. A generic interface can be implemented by an enum, because an enum is a class.
6. A class that implements `Comparable<T>` gains the natural ordering used by sorting.
7. The rules of erasure apply to interfaces too, so the bound decides the replaced type.
8. Generic interfaces are the base of the collections framework.

**Syntax:**
```java
interface MinMax<T extends Comparable<T>> { T min(); T max(); }
class MyClass<T extends Comparable<T>> implements MinMax<T> { public T min() { ... } public T max() { ... } }
```

**Example:**
```java
class Box<T extends Comparable<T>> implements MinMax<T> {
    T a, b;
    public T min() { return a.compareTo(b) <= 0 ? a : b; }
    public T max() { return a.compareTo(b) >= 0 ? a : b; }
}
```

---

## 18. Type Erasure

Type erasure is how Java makes generics work without changing the old runtime.
The compiler uses the type parameter for checking, then removes it from the
compiled class. The running program sees plain `Object` or the bound type.

**Points:**
1. Erasure happens at compile time, so generic type information does not exist at run time.
2. A parameter with no bound is replaced by `Object`, and a bounded one by its bound.
3. This is why old non generic code still runs with new generic code.
4. Because of erasure you cannot write `new T()` or `new T[10]`.
5. You cannot use `instanceof T` or compare with `T.class`, because the type is gone.
6. A static member cannot use the class type parameter, since static members belong to the class itself.
7. The compiler may add bridge methods so that overriding still works after erasure.
8. Erasure is the reason `Gen<Integer>` and `Gen<String>` share one class at run time, and why you cannot overload only by type argument.

**Syntax:**
```java
class Gen<T> { T ob; }              // erases to: class Gen { Object ob; }
class Stats<T extends Number> { }   // erases to: class Stats { Number ... }
```

**Example:**
```java
Gen<Integer> a = new Gen<>(1);
Gen<String> b = new Gen<>("x");
System.out.println(a.getClass() == b.getClass());   // true, both are Gen
```
