# Module 2: Classes, Objects and Methods (Topic Notes)

Covers: class fundamentals, declaring objects, reference assignment, methods, constructors,
`this`, garbage collection, overloading, objects as parameters, argument passing, returning
objects, recursion, access control, `static`, `final`, nested and inner classes.

Read one section at a time. Each section has the idea in plain words, the points you must
remember, the syntax line, and one tiny example.

---

## 1. Class Fundamentals

**What it is:** A class is a blueprint or template. It decides what data an object will hold
and what it can do. Writing a class does not create any object, it only describes one.

**Points to remember:**
1. A class is a user-defined data type that binds data and methods into one unit.
2. A class body can contain fields, methods, constructors, blocks and nested classes.
3. Fields are the data (state). Methods are the behaviour (actions).
4. The class is only a template. Real memory is used only when an object is created.
5. A `Student` class can hold `name`, `usn`, `marks` and methods like `display()`.
6. Class name normally starts with a capital letter. If the class is `public`, the file name must match it.
7. Only one `public` class is allowed per file, but any number of non-public classes can sit in the same file.

**Syntax:** `class ClassName { dataType field; returnType method() { } }`

**Tiny example:** `class Student { String name; void display() { } }`

---

## 2. Declaring Objects

**What it is:** An object is a real instance of a class. It has its own state and behaviour and
occupies memory. You create it with the `new` operator.

**Points to remember:**
1. `new` allocates memory for the object on the heap and returns a reference to it.
2. `Student s1 = new Student();` does three jobs: declares the reference, creates the object, and assigns the reference.
3. `Student` is the type, `s1` is the reference variable, `new Student()` builds the object.
4. Members are reached with the dot operator: `s1.name`, `s1.display()`.
5. You can create many objects from one class. Each object gets its own copy of the instance variables.
6. Changing `s1.name` does not touch `s2.name` when they are two different objects.
7. A field you never set keeps its default value (`0`, `false`, `null`), so no error there.

**Syntax:** `ClassName objectName = new ClassName();`

**Tiny example:** `Student s1 = new Student(); s1.marks = 85;`

---

## 3. Assigning Object Reference Variables

**What it is:** A reference variable does not hold the whole object. It holds the address of the
object. So assigning one reference to another copies the address, not the object.

**Points to remember:**
1. `Student s1;` only makes a reference. No object exists yet, and using it gives `NullPointerException`.
2. `Student s2 = s1;` makes both names point to the same single object.
3. After that, `s1.name = "Rahul"` is visible through `s2.name` also, because there is one object.
4. Assigning a new object to `s1` later breaks the link, and `s2` still points to the old object.
5. The old object becomes garbage when no reference points to it any more.
6. `null` is a valid value for a reference and means "points to nothing".
7. You can assign a subclass reference to a superclass variable, but not the other way without a cast.

**Syntax:** `ReferenceType var2 = var1;`

**Tiny example:** `Student s2 = s1; s2.name = "Rahul"; // s1.name also Rahul`

---

## 4. Introducing Methods

**What it is:** A method is a named block of code inside a class that does one task. It runs only
when it is called. Methods are how an object exposes its behaviour.

**Points to remember:**
1. General form: return type, name, parameter list in brackets, then the body in braces.
2. `void` means the method returns nothing. Any other type means it must return a value with `return`.
3. Parameters are the inputs. Arguments are the actual values you pass at the call.
4. `return` sends a value back and also ends the method immediately.
5. A method can take no parameters, or many, and can return a value or nothing.
6. Variables declared inside a method are local. They die when the method ends.
7. Call an instance method through an object: `c.add(10, 20)`.

**Syntax:** `returnType methodName(parameterList) { statements }`

**Tiny example:** `int add(int a, int b) { return a + b; }`

---

## 5. Constructors

**What it is:** A constructor is a special member that runs automatically when an object is made
with `new`. Its job is to initialize the new object.

**Points to remember:**
1. The constructor name must be exactly the class name.
2. It has no return type, not even `void`.
3. It is called automatically by `new`, never by hand.
4. A class can have several constructors with different parameter lists (constructor overloading).
5. If you write no constructor at all, Java supplies a default no-argument constructor.
6. Once you write any constructor, Java stops supplying the default one.
7. A constructor can call another constructor of the same class using `this(...)`.

**Syntax:** `ClassName(parameters) { initialization }`

**Tiny example:** `Student(String n) { name = n; }`

---

## 6. The this Keyword

**What it is:** `this` is a reference to the current object, the one whose method or constructor is
running. It lets an object talk about itself.

**Points to remember:**
1. Main use: separate an instance variable from a parameter of the same name.
2. `this.name = name` puts the parameter value into the field. Without `this`, `name = name` does nothing useful.
3. `this.display()` calls another method of the same object.
4. `this()` or `this(value)` calls another constructor of the same class, and must be the first statement in the constructor.
5. `this` can be passed as an argument or returned from a method.
6. `this` cannot be used inside a `static` method, because no object exists there.
7. Every instance method gets a hidden `this` pointing to the calling object.

**Syntax:** `this.fieldName = parameterName;`

**Tiny example:** `Student(String name) { this.name = name; }`

---

## 7. Garbage Collection

**What it is:** Garbage collection is Java's automatic cleanup. The JVM finds objects that no
reference can reach any more and frees their memory. You do not delete objects yourself.

**Points to remember:**
1. An object becomes eligible when no reachable reference points to it.
2. Setting a reference to `null` can make its object eligible.
3. Reassigning a reference (`s1 = s2`) can leave the old object with no owner, so it becomes eligible.
4. An object also becomes eligible when its reference goes out of scope.
5. `System.gc()` only requests collection. The JVM decides when to actually run it.
6. `finalize()` was meant to run cleanup just before memory is reclaimed. It is deprecated in modern Java and should not be relied on.
7. You cannot force garbage collection, and you cannot predict exactly when it happens.

**Syntax:** `System.gc();`

**Tiny example:** `Student s = new Student(); s = null; // object now eligible`

---

## 8. Overloading Methods

**What it is:** Overloading means one class has several methods with the same name but different
parameter lists. Java picks the right one from the arguments at the call.

**Points to remember:**
1. The name stays the same. The parameter list must differ in number, type, or order of types.
2. Return type alone cannot separate two overloads. Same parameters with a different return type is a compile error.
3. Overloads may have different access modifiers and different `throws` clauses.
4. It is compile-time polymorphism, also called static binding, because the compiler fixes the call.
5. If no exact match exists, Java widens the argument (`int` to `double`) to find a match.
6. Constructors can be overloaded the same way.
7. Benefit: one clear name for related work, less memorizing, faster than runtime polymorphism.

**Syntax:** `void test() { }` and `void test(int a) { }` in the same class.

**Tiny example:** `void show(int a) { } void show(String s) { }`

---

## 9. Using Objects as Parameters

**What it is:** A method can take an object as a parameter, just like an `int` or `String`. What is
passed is the reference, so the method works on the same object you gave it.

**Points to remember:**
1. Declare the parameter with the class name: `boolean equalTo(Test o)`.
2. Pass an existing object at the call: `ob1.equalTo(ob2)`.
3. Inside the method, `o` is another name for the caller's object.
4. The calling object's own fields are used directly, or through `this`.
5. Changes made to the passed object's fields stay after the method returns.
6. Useful for comparing two objects field by field, or for copying data from one object to another.
7. The parameter type can be the same class, a superclass, or an interface the object implements.

**Syntax:** `returnType method(ClassName obj) { }`

**Tiny example:** `boolean equalTo(Test o) { return a == o.a && b == o.b; }`

---

## 10. Argument Passing

**What it is:** Argument passing is how values move from the call into the method's parameters.
Java always uses call by value. The copy is a value for primitives and a reference for objects.

**Points to remember:**
1. For primitives, the method gets an independent copy. Changes inside the method do not reach the caller.
2. So `addBonusMarks(marks)` cannot change the caller's `marks`, it only changes the local copy.
3. For objects, the copy is the reference. Both names point to one object in memory.
4. So `addBonusMarks(student)` can change `student.marks`, and the caller sees it.
5. But reassigning the parameter inside the method (`s = new Student()`) does not affect the caller's variable.
6. Java has no true call by reference, so a method cannot swap two caller variables.
7. Remember the one line: Java passes the value of the variable, and for objects that value is an address.

**Syntax:** `void method(int x)` versus `void method(Student s)`

**Tiny example:** `s.marks = s.marks + 5; // caller sees 75 instead of 70`

---

## 11. Returning Objects

**What it is:** A method can return an object. The return type is the class name, and the method
returns a reference to an object of that class.

**Points to remember:**
1. Set the return type to the class name: `Student compare(Student s)`.
2. Return an existing object or a new one: `return s;` or `return new Student(90);`.
3. An object created with `new` inside a method survives after the method ends, as long as the returned reference is kept.
4. The caller stores the result in a reference variable of the same type or a supertype.
5. Returning `this` hands back the current object.
6. This pattern is used for comparisons, factory methods, and building modified copies.
7. Only the reference travels back. The object stays in one place on the heap.

**Syntax:** `ClassName methodName(ClassName param) { return object; }`

**Tiny example:** `Student compare(Student s) { return this.marks > s.marks ? this : s; }`

---

## 12. Recursion

**What it is:** Recursion is a method calling itself to solve a smaller version of the same problem.
Each call must move closer to a stopping condition.

**Points to remember:**
1. Every recursive method needs a base case that returns without calling itself again.
2. Without a base case the calls never stop, the call stack fills up, and you get `StackOverflowError`.
3. Direct recursion: the method calls itself. Indirect recursion: A calls B and B calls A.
4. Each pending call waits for the one below it, so results come back in reverse order.
5. `fact(n)` uses `fact(n - 1) * n`, with `if (n == 1) return 1;` as the base case.
6. Advantage: short, clean code for naturally recursive problems like factorial, Fibonacci, tree walks.
7. Disadvantage: more memory and time than a loop, because every call adds a stack frame.

**Syntax:** `int fact(int n) { return (n == 1) ? 1 : n * fact(n - 1); }`

**Tiny example:** `fact(4) = 4 * 3 * 2 * 1 = 24`

---

## 13. Access Control

**What it is:** Access control decides who can see a class member. Java does this with four levels:
`private`, default (no modifier), `protected`, and `public`. It is the tool that makes encapsulation real.

**Points to remember:**
1. `private`: same class only. This is the strongest hiding and the usual choice for fields.
2. default, meaning no modifier written: same package only, even subclasses in other packages cannot see it.
3. `protected`: same package plus subclasses in other packages.
4. `public`: visible everywhere, in every package, related or not.
5. Order from tightest to loosest: `private`, default, `protected`, `public`.
6. Fields are normally `private`, and `public` getter and setter methods give controlled access.
7. Access control protects internal state and lets you change internals later without breaking outside code.

**Syntax:** `private int balance; public int getBalance() { return balance; }`

**Tiny example:** `private int b; void setB(int v) { b = v; } // legal inside the class`

---

## 14. Understanding static

**What it is:** `static` makes a member belong to the class itself instead of to each object. One
copy exists, shared by every object, and it can be used before any object is made.

**Points to remember:**
1. A static variable (class variable) is created once, when the class loads. All objects share it.
2. A static variable is reached through the class name: `Counter.count`.
3. A static method is called through the class name and needs no object, which is why `main` is static.
4. A static method can call only static methods and touch only static variables directly.
5. A static method cannot use `this` or `super`, because no object is attached to it.
6. A static block runs once at class initialization, before `main`, and static blocks run in source order.
7. A class can have many static blocks. They cannot take parameters, return values, or use `this`.

**Syntax:** `static int count = 0; static { /* runs once */ }`

**Tiny example:** `class Counter { static int count; Counter() { count++; } }`

---

## 15. Introducing final

**What it is:** `final` is a non-access modifier that locks something down. On a variable it stops
reassignment, on a method it stops overriding, on a class it stops inheritance.

**Points to remember:**
1. A final variable is a constant. It gets a value once and cannot change after that.
2. A final variable must be initialized, either at declaration or in the constructor.
3. Constants are named in capitals with underscores: `MAX_USERS`, `PI`.
4. A final method cannot be overridden by any subclass.
5. A final class cannot be extended. Java's own `String` class is final for this reason.
6. A final reference cannot point to another object, but the object's fields can still be changed.
7. Purpose: protect important design decisions from accidental or deliberate change.

**Syntax:** `final int MAX = 100;` / `final void show() { }` / `final class A { }`

**Tiny example:** `final int MAX_USERS = 100; // MAX_USERS = 200; is a compile error`

---

## 16. Nested and Inner Classes

**What it is:** A class written inside another class is a nested class. The container is the outer
class. Nesting groups classes that belong together and can hide them from outside code.

**Points to remember:**
1. Two kinds: static nested classes and non-static nested classes, the second kind is called an inner class.
2. A nested class can use all members of the outer class, including private ones.
3. The outer class does not automatically get access to the nested class's members.
4. A static nested class needs no outer object, so it is created with `new Outer.NestedStatic()`.
5. A static nested class cannot directly touch the outer instance members, only static ones.
6. An inner class always belongs to one outer object. Create it with `outer.new Inner()`.
7. An inner class can read the outer object's fields directly, private ones included.
8. Benefits: logical grouping, extra encapsulation, and code that is easier to read and maintain.

**Syntax:** `class Outer { static class N { } class Inner { } }`

**Tiny example:** `Outer.Inner in = outer.new Inner();`

---

**Quick recall chain:** class is the template, object is the real thing, reference is the address,
methods give behaviour, constructors set it up, `this` means me, `new` gives memory, GC takes it back,
overloading picks by arguments, objects pass by reference value, `static` is one for all, `final` is
locked, nested classes live inside.
