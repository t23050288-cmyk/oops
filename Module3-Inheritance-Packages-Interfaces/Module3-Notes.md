# Module 3 Notes: Inheritance, Packages and Interfaces

Covers: inheritance basics, using `super`, multilevel hierarchy, when constructors
execute, method overriding, dynamic method dispatch, abstract classes, `final` with
inheritance, local variable type inference, the `Object` class, packages, packages and
member access, importing packages, interfaces, default interface methods, static
methods in an interface, private interface methods.

Source: 3rd semester lecture notes, Module 3 (pages 1 to 23).

---

## 1. Inheritance Basics

Inheritance lets one class take the fields and methods of another class. The class that
gives is the parent, and the class that takes is the child. In Java this is done with the
`extends` keyword, and it creates an IS-A relationship.

1. The child class is also called subclass, derived class, or extended class.
2. The parent class is also called superclass or base class.
3. Common code is written once in the parent, so the child reuses it. This is code
   reusability.
4. The child can add its own extra fields and methods on top of what it inherits.
5. The child inherits all non private members. Private members are present in the child
   object but cannot be used directly there.
6. Constructors are not inherited. They still run, and the parent constructor runs first.
7. One class extends exactly one class. Java does not allow multiple inheritance of
   classes.
8. Every child object contains a parent part, so parent methods work correctly on it.

**Syntax:** `class Sub extends Super { }`

**Example:**
```java
class Animal { void eat() { System.out.println("eating"); } }
class Dog extends Animal { void bark() { System.out.println("barking"); } }
// new Dog().eat() prints eating, because eat() is inherited
```

---

## 2. Types of Inheritance

Java allows a few shapes of inheritance between classes. The shape decides how many
parents or how many levels are involved. Only multiple inheritance of classes is missing,
and interfaces cover that gap.

1. **Single inheritance:** one parent and one child. Example: `class B extends A`.
2. **Multilevel inheritance:** a child is derived from a derived class, so you get a
   chain like A to B to C.
3. **Hierarchical inheritance:** one parent has many children. Example: `Cat` and `Dog`
   both extend `Animal`.
4. **Multiple inheritance:** one child with many parents. Java does not allow this for
   classes, because of the diamond ambiguity problem.
5. **Hybrid inheritance:** a mix of the above. In Java it is built from classes plus
   interfaces.
6. Multiple inheritance of type is still possible, because a class can implement many
   interfaces.

**Syntax:** `class C extends B { }` (B already extends A)

**Example:**
```java
class Animal { }
class Dog extends Animal { }      // single
class Puppy extends Dog { }       // now it is multilevel
class Cat extends Animal { }      // hierarchical with Dog
```

---

## 3. The super Keyword with Variables and Methods

`super` is a keyword that points to the immediate parent class. It is used when the child
hides a parent field or overrides a parent method, and you still need the parent version.
Without a name clash you do not need `super` at all.

1. `super.field` reads the parent field when the child declares a field with the same
   name. The child field is the hidden one, the parent field is shadowed.
2. `super.method()` calls the parent version of an overridden method.
3. It always means the immediate parent, not the topmost class. In a long chain each
   `super` moves up only one level.
4. `super` cannot be used inside a static method, because there is no object there.
5. It is not needed when the child does not redeclare the same name. Plain `field` or
   `method()` already reaches the parent member.
6. Calling `super.method()` does not skip the child. It just runs the parent body at that
   point, and then the child body continues.

**Syntax:** `super.variableName;` and `super.methodName(args);`

**Example:**
```java
class Vehicle { int maxSpeed = 200; }
class Car extends Vehicle {
    int maxSpeed = 150;
    void show() { System.out.println(maxSpeed + " " + super.maxSpeed); } // 150 200
}
```

---

## 4. Using super with Constructors

`super()` calls the parent class constructor. `super(args)` calls the matching
parameterised parent constructor. This is how values are passed up the chain when the
child is created.

1. `super()` must be the first statement in the child constructor.
2. If you write no `super(...)` and no `this(...)`, the compiler inserts `super()`
   automatically.
3. `this(...)` and `super(...)` cannot both appear in one constructor, because both must
   be the first line.
4. If the parent has no no-arg constructor, the child must call `super(args)` explicitly,
   or it will not compile.
5. `super()` runs the parent body only. It does not create a separate parent object.
6. Use it to pass child data up, for example `super(name)` so the parent can store the
   common field.

**Syntax:** `super();` or `super(arg1, arg2);`

**Example:**
```java
class A { A() { System.out.println("parent"); } }
class B extends A { B() { super(); System.out.println("child"); } }
// new B() prints parent then child
```

---

## 5. Multilevel Hierarchy

A multilevel hierarchy is a chain of classes, where each class extends the one above it.
The bottom class gets the members of every class above it. This models levels of
specialisation, like Vehicle to Car to SportsCar.

1. The chain can be any depth. Two or three levels is normal, very long chains get hard
   to read.
2. The lowest class inherits from its parent and, through it, from the grandparent.
3. Constructors run top down. Grandparent first, then parent, then child.
4. A reference of the top class can refer to an object of the bottom class.
5. A middle class plays two roles. It is a child of the class above and a parent of the
   class below.
6. Each level should add something. If a level adds nothing, the design is probably
   wrong.
7. `super` inside the bottom class reaches only the middle class, not the top one.

**Syntax:** `class C extends B { }` where `class B extends A { }`

**Example:**
```java
class A { void get1() { System.out.println("A"); } }
class B extends A { void get2() { System.out.println("B"); } }
class C extends B { void get3() { System.out.println("C"); } }
// new C() can call get1(), get2() and get3()
```

---

## 6. When Constructors Execute

When you create a child object, the parent constructor runs before the child constructor.
The reason is that the child constructor starts with `super()`. So the whole chain runs
from the top class down to the class you instantiated.

1. Order is always superclass first, subclass last.
2. In a three level chain A to B to C, `new C()` runs `A()`, then `B()`, then `C()`.
3. The parent constructor is needed first, because the child may use inherited fields that
   the parent sets up.
4. If `super()` is omitted, the compiler adds it, so the order still holds.
5. Parent instance variable initialisers run after the parent's own `super()` call and
   before the parent constructor body.
6. You cannot change this order. Writing child work before `super()` is a compile error.

**Syntax:** `new Child();` runs `super()` chain automatically

**Example:**
```java
class A { A() { System.out.println("A"); } }
class B extends A { B() { System.out.println("B"); } }
class C extends B { C() { System.out.println("C"); } }
// new C() prints A, B, C in that order
```

---

## 7. Method Overriding

Overriding means a child class writes its own version of a parent method with the same
name and the same parameter list. The child version is used for child objects. This is
how one method name gives different behaviour for different classes.

1. The method name must be the same as in the parent.
2. The parameter list must be the same. Different parameters would be overloading, not
   overriding.
3. There must be an IS-A relationship, so the classes must be related by inheritance.
4. The return type must be the same, or a subtype of the parent return type (covariant
   return).
5. The child cannot reduce visibility. A `public` parent method cannot become `protected`
   in the child.
6. You cannot override a `final` method, a `static` method, or a `private` method.
7. Use `@Override` above the method. The compiler then catches spelling and signature
   mistakes.
8. The parent version is still reachable with `super.methodName()`.

**Syntax:** `@Override returnType methodName(sameParams) { }`

**Example:**
```java
class A { void display() { System.out.println("hello"); } }
class B extends A {
    @Override void display() { System.out.println("welcome"); }
}
// new B().display() prints welcome
```

---

## 8. Dynamic Method Dispatch

Dynamic method dispatch means the call to an overridden method is decided at run time, not
at compile time. Java looks at the actual object, not at the reference type, and runs that
object's version of the method. This is runtime polymorphism.

1. A superclass reference can point to a subclass object, for example
   `Mobile ref = new Samsung();`.
2. The reference type decides what you are allowed to call.
3. The object type decides which version actually runs.
4. The same line `ref.display()` can run different code on different runs, depending on
   what `ref` currently points to.
5. This only works for overridden methods. Fields are not polymorphic, a field is picked
   by the reference type.
6. `static`, `final` and `private` methods are not dispatched at run time, because they
   cannot be overridden.
7. This is what lets one loop or one method work on many subclasses without `if` checks.

**Syntax:** `Super ref = new Sub(); ref.overriddenMethod();`

**Example:**
```java
class Mobile { void display() { System.out.println("9 inch"); } }
class Samsung extends Mobile { void display() { System.out.println("7 inch"); } }
class Demo {
    public static void main(String[] a) {
        Mobile ref = new Samsung();   // reference Mobile, object Samsung
        ref.display();                // prints 7 inch
    }
}
```

---

## 9. Abstract Classes

An abstract class is declared with the `abstract` keyword and cannot be instantiated. It
can hold abstract methods, which have no body, along with normal methods that do have a
body. It is a half finished class that children complete.

1. `abstract class A { }` is the declaration. `new A()` is a compile error.
2. An abstract method has no body and ends with a semicolon, for example
   `abstract void display();`.
3. A concrete child must implement every abstract method it inherits.
4. If the child does not implement all of them, the child must also be declared abstract.
5. An abstract class can have fields, constructors, and normal methods. Children call the
   constructor through `super()`.
6. It cannot be both `final` and `abstract`, because final blocks the subclass that is
   needed.
7. An abstract method cannot be `static` or `private`, because those cannot be overridden.
8. Use it when classes share code but each one must supply some method its own way.

**Syntax:** `abstract class Name { abstract void m(); void n() { } }`

**Example:**
```java
abstract class A { abstract void display(); void show() { System.out.println("hi"); } }
class B extends A { void display() { System.out.println("welcome"); } }
// new B().display(); new B().show(); both work, new A() does not
```

---

## 10. Using final with Inheritance

`final` means "cannot be changed any further". With inheritance it has two jobs: stop a
method from being overridden, and stop a class from being extended.

1. A `final` method cannot be overridden by any subclass. Trying it is a compile error.
2. A `final` class cannot be extended at all, so it can have no subclasses. `String` is
   the standard example.
3. A `final` variable is a constant. It is assigned once and cannot be reassigned.
4. `final` and `abstract` cannot be used together on the same class or method.
5. A final class protects its behaviour, because no subclass can come along and change
   it.
6. Marking a method `final` can help the compiler and protects a security or correctness
   critical method.

**Syntax:** `final void method() { }` and `final class Name { }`

**Example:**
```java
class A { final void display() { System.out.println("A"); } }
// class B extends A { void display() { } }  // error, cannot override final method
final class C { }   // class D extends C is an error
```

---

## 11. Local Variable Type Inference (var)

Java 10 added `var`. It lets the compiler work out the type of a local variable from the
value you assign. You write less, but the type is still fixed at compile time.

1. Type inference means the compiler detects the data type of a variable, mostly at
   compile time.
2. `var` works only for local variables: inside methods, blocks, `for` loops and
   `if-else` blocks.
3. The variable must be initialised in the same statement, because the compiler needs a
   value to infer from.
4. It cannot be used for fields, method parameters, or return types.
5. It cannot be initialised with `null` alone, since the type cannot be inferred.
6. The type is decided once and never changes. `var` is still static typing, not dynamic
   typing.
7. `var` is a reserved type name, not a keyword, so it is still legal as a variable name.
8. It is handy in enhanced `for` loops, for example `for (var x : arr)`.

**Syntax:** `var name = value;`

**Example:**
```java
class Demo {
    public static void main(String[] a) {
        var msg = "Hi there";      // inferred as String
        var n = 10;                // inferred as int
        for (var x : new int[]{1, 2, 3}) System.out.println(x + msg + n);
    }
}
```

---

## 12. The Object Class

`Object` is a special class in `java.lang`, and it is the superclass of every other class.
Every class you write is a subclass of `Object`, even if you never say `extends`. So an
`Object` reference can point to any object, and also to any array.

1. `Object` sits at the top of the class hierarchy. There is no class above it.
2. An `Object` variable can refer to an object of any class, and to any array.
3. Because arrays are implemented as objects, `Object` covers them too.
4. Every object inherits these methods: `toString()`, `equals()`, `hashCode()`,
   `getClass()`, `clone()`, `finalize()`, `wait()`, `notify()`, `notifyAll()`.
5. `toString()` gives the text form of an object. Override it so printing shows something
   useful.
6. `equals()` compares contents. The default version only compares references, so
   override it when your class has value equality.
7. `hashCode()` must stay consistent with `equals()`. Override both together.
8. `getClass()` is final and tells you the runtime class of the object.

**Syntax:** `Object o = new AnyClass();`

**Example:**
```java
class Point {
    int x = 1;
    public String toString() { return "Point " + x; }
}
class Demo {
    public static void main(String[] a) {
        Object o = new Point();
        System.out.println(o);   // prints Point 1, using overridden toString()
    }
}
```

---

## 13. Packages

A package is a group of related classes and interfaces. In the file system a package is
just a directory. Packages keep names organised, stop name clashes, and add a layer of
access control.

1. A package is a grouping of related types, mainly classes and interfaces.
2. It also maps to a directory that holds those related classes.
3. It prevents naming conflicts. Two classes can share a name if they are in different
   packages.
4. It gives access protection, because package level members are visible only inside the
   package.
5. There are two kinds: predefined packages such as `java.lang`, `java.util`, `java.io`,
   and user defined packages.
6. The `package` statement must be the first statement in the source file.
7. If you omit it, the class goes into the unnamed default package, which cannot be
   imported by other packages.
8. Use dots for a hierarchy, for example `package java.awt.image;` needs the folders
   `java/awt/image`.

**Syntax:** `package pkgName;` or `package pkg1.pkg2;`

**Example:**
```java
package pack;
public class Addition {
    public int sum(int a, int b) { return a + b; }
}
// save as Addition.java inside a folder named pack
```

---

## 14. Packages and Member Access

Access protection decides how far a member can be seen. Java has four levels: private,
default, protected, and public. The package boundary matters for three of them.

1. `private` is visible only inside the same class.
2. Default (no modifier) is visible only inside the same package. It is also called
   package private.
3. `protected` is visible inside the same package, and also in subclasses in other
   packages.
4. `public` is visible everywhere.
5. A top level class can be only `public` or default. It cannot be `private` or
   `protected`.
6. `protected` in another package works through inheritance, not through a plain object
   of the parent class.
7. Use `private` for fields, `public` for the methods you want to expose, and default for
   helpers that only the package needs.

**Syntax:** `private int a;` `int b;` `protected int c;` `public int d;`

**Access table:**

| Modifier | Same class | Same package | Subclass in other package | Other package |
|---|---|---|---|---|
| `private` | Yes | No | No | No |
| default | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes | No |
| `public` | Yes | Yes | Yes | Yes |

**Example:**
```java
package pkg1;
public class Protection {
    int n = 1;              // package
    private int n_priv = 2; // class only
    protected int n_prot = 3;
    public int n_publ = 4;
}
// in pkg2, a subclass can read n_prot and n_publ, but not n or n_priv
```

---

## 15. Importing Packages

The `import` statement brings a class, or a whole package, into view. After importing you
can use the short class name instead of the full name. Importing is only a convenience
for the compiler, it does not copy any code.

1. `import pkg.ClassName;` imports one class.
2. `import pkg.*;` imports all classes of that package, but not its subpackages.
3. `java.lang` is imported automatically, so `String` and `System` need no import.
4. A fully qualified name works without any import, for example
   `pack.Addition a = new pack.Addition();`.
5. `import static pkg.Class.member;` imports a static member so you can use it without the
   class name.
6. Importing does not slow the program down, the bytecode always uses full names.
7. There are three ways to use another package: full name, import of the class, import of
   the whole package.

**Syntax:** `import pkg1.pkg2.ClassName;` or `import pkg1.pkg2.*;`

**Example:**
```java
import pack.Addition;
class UsePack {
    public static void main(String[] a) { System.out.println(new Addition().sum(2, 3)); }
}
```

---

## 16. Interfaces

An interface is a blueprint of what a class must do, without saying how. It is Java's way
to get full abstraction and to get multiple inheritance of type. A class signs the
contract with `implements`.

1. Declare it with the `interface` keyword.
2. Methods in an interface are `public` and `abstract` by default, so the keywords can be
   left out.
3. Fields are `public`, `static` and `final` by default, so every field is a constant and
   must be initialised.
4. A class implements an interface with the `implements` keyword.
5. The class must implement every abstract method, otherwise it must be declared
   abstract.
6. The implementing method must be `public`, because the interface method is public.
7. An interface cannot be instantiated, but an interface reference can hold an
   implementing object.
8. A class can implement many interfaces, for example `class A implements X, Y`.

**Syntax:** `interface Name { void m(); }` and `class C implements Name { }`

**Example:**
```java
interface In { int A = 10; void display(); }
class A implements In {
    public void display() { System.out.println("Geek " + A); }
}
// new A().display() prints Geek 10
```

---

## 17. Interface References and Extending Interfaces

An interface reference can point to any object of a class that implements it. That gives
you the same runtime dispatch you get with a superclass reference. Interfaces can also
extend other interfaces, and one interface can extend several.

1. `In ref = new A();` is legal when `A implements In`.
2. The call `ref.display()` is resolved at run time from the actual object.
3. The reference type controls which methods you can call. Only interface methods are
   visible through an interface reference.
4. One interface extends another with `extends`, the same way classes do.
5. A class that implements the child interface must implement the methods of the whole
   chain, parent interface methods included.
6. An interface can extend more than one interface, for example
   `interface C extends A, B`.
7. A class can extend one class and implement many interfaces at the same time.
8. Interfaces never have constructors, so there is no constructor order to worry about.

**Syntax:** `interface B extends A { }` and `In ref = new Impl();`

**Example:**
```java
interface A { void m1(); }
interface B extends A { void m2(); }
class My implements B {
    public void m1() { System.out.println("m1"); }
    public void m2() { System.out.println("m2"); }
}
class Demo {
    public static void main(String[] a) {
        A ref = new My();   // only m1() is visible through ref
        ref.m1();
    }
}
```

---

## 18. Default Interface Methods

A default method is an interface method with a body, marked with the `default` keyword.
It was added in Java 8 so old interfaces could gain new methods without breaking the
classes that already implement them.

1. Declare it with `default` and give it a body.
2. Implementing classes do not have to override it, they inherit the default body.
3. A class can still override it to give a more specific version.
4. It is not abstract, so it does not force work on every implementing class.
5. If two interfaces give the same default method, the class must override it to remove
   the clash.
6. In that case the class can call a chosen version with `InterfaceName.super.method()`.
7. Default methods are public. You cannot make them private or protected.
8. They are mainly for interface evolution, not for storing state, since interfaces have
   no instance fields.

**Syntax:** `default void show() { }`

**Example:**
```java
interface In {
    void display(String msg);
    default void show() { System.out.println("default method"); }
}
class A implements In {
    public void display(String msg) { System.out.println(msg); }
}
// new A().show() prints default method
```

---

## 19. Static Methods in an Interface

A static method in an interface belongs to the interface itself, not to any object. You
call it with the interface name. No implementing class and no object is needed.

1. Declare it as `static` and give it a body. It cannot be abstract.
2. Call it as `InterfaceName.methodName(args)`. The interface name is required.
3. It is not inherited by implementing classes, so `obj.method()` does not work.
4. It cannot be called through an instance, not even an instance of the interface type.
5. It cannot be overridden, because static methods are not polymorphic.
6. It is useful for utility or helper code that belongs logically with the interface.
7. A static method can call other static members of the same interface directly.

**Syntax:** `static void show(String msg) { }` called as `In.show("hi");`

**Example:**
```java
interface In {
    void display(String msg);
    static void show(String msg) { System.out.println(msg); }
}
class A implements In {
    public void display(String msg) { System.out.println(msg); }
}
// In.show("Hello"); works, new A().show("Hello"); does not
```

---

## 20. Private Interface Methods

Java 9 allows private methods inside an interface. They have a body and are used only
inside that interface. Their job is to share common code between default and static
methods without exposing that code to implementing classes.

1. Declare it as `private` and give it a body. It cannot be abstract.
2. It can be a private instance method, called from default methods.
3. It can also be `private static`, called from static and default methods.
4. Implementing classes cannot see it or call it, so it is not part of the public API.
5. It removes duplicate code when two default methods need the same steps.
6. It cannot be `default`, `abstract`, or `public` at the same time.
7. It keeps the interface clean, only the methods meant for users stay visible.

**Syntax:** `private void helper() { }`

**Example:**
```java
interface In {
    default void say() { saySomething(); }
    private void saySomething() { System.out.println("Hello from private method"); }
}
class A implements In { }
// new A().say() prints Hello from private method
```

---

**Quick summary:** inheritance gives reuse, `super` reaches the parent, overriding plus
dynamic dispatch gives runtime polymorphism, `abstract` and interfaces give abstraction,
and packages give naming control plus access protection.
