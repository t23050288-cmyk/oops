# Module 2 — All Definitions Cheat Sheet (Easy to Understand & Tell to Ma'am)

> Each concept: **simple definition → key points to remember → syntax (if applicable)**
> Read this before the exam and you can explain any term to ma'am confidently.

---

## 1. Class

**What it is:** A class is a template that holds data and the methods that work on that data in one place.

**Points to remember:**
- A class is a blueprint. No memory is given when a class is written.
- It contains fields (variables) and methods.
- Class name starts with a capital letter and the file name must match it if the class is public.
- General form: `modifier class Name { type field; type method(parameters) { body } }`

**Syntax:**
```java
class Student { int roll; void show() { System.out.println(roll); } }
```

---

## 2. Object

**What it is:** An object is a real instance of a class that occupies memory and has its own copy of the fields.

**Points to remember:**
- Created with the `new` keyword, which allocates memory on the heap.
- Every object gets its own values, so two objects of the same class can differ.
- `new` returns the address of the new object, and that address is stored in a reference variable.

**Syntax:**
```java
Student s = new Student();
```

---

## 3. Reference Variable

**What it is:** A reference variable is a variable that stores the address of an object, not the object itself.

**Points to remember:**
- Assigning one reference to another copies the address, so both names point to the same object.
- If two references point to the same object, a change through one is visible through the other.
- Setting a reference to `null` removes the name, not the object immediately.

**Syntax:**
```java
Student s1 = new Student(); Student s2 = s1;   // one object, two names
```

---

## 4. Method

**What it is:** A method is a named block of statements that performs one task and can take inputs and return a value.

**Points to remember:**
- General form: `returnType name(type p1, type p2) { body return value; }`
- `void` means the method returns nothing.
- A method can take parameters and can return at most one value.
- Methods make a program short and readable because one block can be called many times.

**Syntax:**
```java
int add(int a, int b) { return a + b; }
```

---

## 5. Constructor

**What it is:** A constructor is a special method that runs automatically when an object is created, used to initialise the object.

**Points to remember:**
- Same name as the class and no return type, not even `void`.
- Called once per object, at the time of `new`.
- If you write no constructor, Java gives a default one with no arguments.
- Types: default (no argument) and parameterised (takes arguments). A copy constructor is written manually.

**Syntax:**
```java
Student() { roll = 0; }                 // no-argument
Student(int r) { roll = r; }            // parameterised
```

---

## 6. `this` Keyword

**What it is:** `this` is a reference that points to the current object, the one whose method or constructor is running.

**Points to remember:**
- Used to remove the clash between a field and a parameter of the same name.
- `this()` calls another constructor of the same class, and must be the first line.
- Used to pass the current object to another method and to return the current object.

**Syntax:**
```java
Student(int roll) { this.roll = roll; }
```

---

## 7. Garbage Collection

**What it is:** Garbage collection is the automatic removal of objects that no program reference points to any more, done by the JVM.

**Points to remember:**
- Java does it automatically, so there is no `free()` like in C.
- An object becomes garbage when its last reference is set to `null` or goes out of scope.
- Three generations of the heap: young (new objects), old/tenured (long lived objects), and permanent/metaspace (class data).
- You may only request it with `System.gc()`, the JVM decides when to actually run.
- `finalize()` is the old hook called before an object is destroyed, and it is deprecated since Java 9.

**Syntax:**
```java
System.gc();
```

---

## 8. Method Overloading

**What it is:** Method overloading means writing more than one method with the same name but a different parameter list, in the same class.

**Points to remember:**
- The difference must be in the number, type or order of parameters.
- Return type alone cannot make an overload.
- It is compile time polymorphism, because the compiler picks the method from the arguments.
- Constructors can be overloaded in the same way.

**Syntax:**
```java
int area(int r) { return 3 * r * r; }
int area(int l, int b) { return l * b; }
```

---

## 9. Object as Parameter and Returning Object

**What it is:** A method can take an object as an argument and can also return an object, because objects are handled through references.

**Points to remember:**
- Passing an object passes the address, so the method works on the original object.
- A method can create a new object and return it, which is useful for building results.

**Syntax:**
```java
Box bigger(Box a, Box b) { return a.vol() > b.vol() ? a : b; }
```

---

## 10. Argument Passing (Call by Value and Call by Reference)

**What it is:** Java always passes arguments by value. For objects, the value being copied is the reference, which looks like call by reference.

**Points to remember:**
- For primitives, the method gets a copy, so the original variable does not change.
- For objects, the copy points to the same object, so changes made inside the object are visible outside.
- Reassigning the reference inside the method does not affect the caller's reference.

**Syntax:**
```java
void change(int x) { x = 110; }          // caller unaffected
void change(Box b) { b.w = 110; }        // caller's object changes
```

---

## 11. Recursion

**What it is:** Recursion is when a method calls itself with a smaller input until a base condition stops it.

**Points to remember:**
- Every recursive method needs a base case, otherwise it runs until stack overflow.
- Each call uses stack memory, so deep recursion costs memory.
- Classic examples: factorial, Fibonacci, tower of Hanoi.

**Syntax:**
```java
int fact(int n) { return (n <= 1) ? 1 : n * fact(n - 1); }
```

---

## 12. Access Control (Access Specifiers)

**What it is:** Access control decides which classes can see a member, using `private`, default (no keyword), `protected` and `public`.

**Points to remember:**
- `private`: only inside the same class.
- default: inside the same package only.
- `protected`: same package plus subclasses in any package.
- `public`: everywhere.
- Narrow to wide order: private, default, protected, public.

**Syntax:**
```java
private int a; protected int b; public int c; int d;   // d is default
```

---

## 13. `static`

**What it is:** `static` makes a member belong to the class rather than to any object, so only one copy exists.

**Points to remember:**
- A static variable is shared by all objects and is used for counters and constants.
- A static method can be called using the class name and cannot use `this` or instance fields directly.
- `main` is static so the JVM can call it without creating an object.
- A static block runs once, when the class is loaded.

**Syntax:**
```java
static int count = 0;  static int getCount() { return count; }
```

---

## 14. `final`

**What it is:** `final` is a modifier that stops change: a final variable cannot be reassigned, a final method cannot be overridden, a final class cannot be extended.

**Points to remember:**
- A final variable becomes a constant, and the name is written in capitals by convention.
- `static final` is used for true constants such as `PI`.
- A final method can still be inherited and called, it just cannot be replaced.

**Syntax:**
```java
final int MAX = 100;  final void rules() { }  final class Constants { }
```

---

## 15. Nested and Inner Classes

**What it is:** A nested class is a class written inside another class. If it is not static it is called an inner class.

**Points to remember:**
- A static nested class is accessed as `Outer.Inner` and needs no outer object.
- A non-static inner class needs an outer object and can use its fields directly.
- Inner classes are used to group a helper class that only one class needs.
- An interface can also be nested inside a class.

**Syntax:**
```java
class Outer { static class Nested { }  class Inner { } }
```
