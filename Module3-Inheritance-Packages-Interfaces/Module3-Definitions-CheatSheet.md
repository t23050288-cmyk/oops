# Module 3 — All Definitions Cheat Sheet (Easy to Understand & Tell to Ma'am)

> Each concept: **simple definition → key points to remember → syntax (if applicable)**

---

## 1. Inheritance

**What it is:** Inheritance is the mechanism by which one class acquires the fields and methods of another class.

**Points to remember:**
- The class being used is the superclass or parent, the one that acquires is the subclass or child.
- Written with the `extends` keyword.
- It gives code reuse, so common code is written once in the parent.
- It also gives method overriding and dynamic method dispatch.
- Java allows only single inheritance with classes, multiple inheritance is done with interfaces.

**Syntax:**
```java
class Child extends Parent { }
```

---

## 2. Types of Inheritance

**What it is:** The ways classes can be connected: single, multilevel, hierarchical and multiple.

**Points to remember:**
- Single: one parent, one child.
- Multilevel: grandparent, parent, child, each level extending the one above.
- Hierarchical: one parent, many children.
- Multiple: one child, many parents. Not allowed with classes in Java, allowed with interfaces.
- Hybrid is a mix, and in Java it is achieved with interfaces.

**Syntax:**
```java
class A { } class B extends A { }            // single
class C extends B { }                        // multilevel
interface X { } interface Y { } interface Z extends X, Y { }   // multiple
```

---

## 3. `super` Keyword

**What it is:** `super` refers to the immediate parent class of the current object.

**Points to remember:**
- `super()` calls the parent no-argument constructor and must be the first statement.
- `super(args)` calls the matching parameterised parent constructor.
- `super.field` reads a parent field when the child declares a field with the same name.
- `super.method()` calls the parent version of an overridden method.
- If you write no `super()`, Java inserts a call to the parent's no-argument constructor.

**Syntax:**
```java
class B extends A { B() { super(); } void show() { super.show(); } }
```

---

## 4. Order of Constructor Execution

**What it is:** In a multilevel hierarchy, constructors run from the topmost parent down to the child.

**Points to remember:**
- The parent constructor finishes completely before the child constructor body starts.
- So the order is grandparent, parent, child.
- The first line of any child constructor is `super()` unless you write something else.

**Syntax:**
```java
class A { A() { } } class B extends A { B() { super(); } }
```

---

## 5. Method Overriding

**What it is:** Overriding means a subclass provides its own version of a method that it inherited from the parent.

**Points to remember:**
- The method name, parameter list and return type must be the same.
- The child version cannot have a weaker access modifier.
- `final` and `static` methods cannot be overridden.
- It is run time polymorphism, because the version is chosen by the actual object.
- It needs inheritance, unlike overloading.

**Syntax:**
```java
class A { void show() { } } class B extends A { void show() { } }
```

---

## 6. Dynamic Method Dispatch

**What it is:** Dynamic method dispatch is the process where a call to an overridden method is resolved at run time using the actual object, not the reference type.

**Points to remember:**
- A parent reference can point to a child object.
- The version that runs is always the child's version, if the child overrides it.
- It is how Java implements run time polymorphism.
- The choice cannot be changed after compilation, only by changing the object at run time.

**Syntax:**
```java
A ref = new B(); ref.show();   // runs B's show()
```

---

## 7. Abstract Class and Abstract Method

**What it is:** An abstract class is a class that cannot be instantiated, and an abstract method is a method with no body that a subclass must fill in.

**Points to remember:**
- Declared with the `abstract` keyword.
- An abstract class may have both abstract and normal methods.
- A class with even one abstract method must be declared abstract.
- A subclass must implement all abstract methods, or it also becomes abstract.
- Abstract classes are used to fix a common shape of behaviour for a family of classes.

**Syntax:**
```java
abstract class Shape { abstract double area(); }
```

---

## 8. `final` with Inheritance

**What it is:** `final` stops inheritance and overriding.

**Points to remember:**
- `final class` cannot be extended, so inheritance is prevented.
- `final method` cannot be overridden but can be inherited and called.
- `final variable` cannot be reassigned.
- Making a class final is used for safety, for example the `String` class.

**Syntax:**
```java
final class Constants { }  final void rules() { }
```

---

## 9. The Object Class

**What it is:** `Object` is the root class of every class in Java, and every class inherits it automatically.

**Points to remember:**
- Methods available to every object: `toString()`, `equals()`, `hashCode()`, `getClass()`, `clone()`, `finalize()`.
- Overriding `toString()` gives a readable print of an object.
- Overriding `equals()` and `hashCode()` together is needed for correct comparison.

**Syntax:**
```java
public String toString() { return "Student " + roll; }
```

---

## 10. Local Variable Type Inference

**What it is:** `var` lets the compiler work out the type of a local variable from the value it is given.

**Points to remember:**
- Works only for local variables, not for fields, parameters or return types.
- The variable must be initialised at the point of declaration.
- It is still statically typed, the type is fixed once the compiler decides.

**Syntax:**
```java
var list = new java.util.ArrayList<String>();
```

---

## 11. Package

**What it is:** A package is a folder-like group of related classes and interfaces that gives a namespace and access boundary.

**Points to remember:**
- Declared as the first statement of a file with `package name;`.
- It avoids name clashes, because two classes with the same name can sit in different packages.
- `import pack.Class;` brings in one class, `import pack.*;` brings in the package.
- The default package is used when no package is declared.

**Syntax:**
```java
package mypack;  import mypack.Student;
```

---

## 12. Access Protection with Packages

**What it is:** The four access levels decide visibility across packages and through inheritance.

**Points to remember:**
- `private`: only the same class, not visible anywhere else.
- default: same package only, not visible to subclasses in other packages.
- `protected`: same package plus subclasses in other packages.
- `public`: visible everywhere.
- Order from most restricted: private, default, protected, public.

**Syntax:**
```java
protected int x;   // package plus subclasses
```

---

## 13. Interface

**What it is:** An interface is a fully abstract contract that lists what a class must do, without saying how.

**Points to remember:**
- Declared with `interface`, implemented with `implements`.
- Methods are `public abstract` by default, fields are `public static final`.
- A class can implement many interfaces, which is how Java does multiple inheritance.
- An interface reference can point to an implementing object, giving polymorphism.
- One interface can extend another with `extends`.

**Syntax:**
```java
interface Resizable { void resize(int r); }  class Circle implements Resizable { public void resize(int r) { } }
```

---

## 14. Default, Static and Private Interface Methods

**What it is:** Modern Java allows interfaces to carry methods with a body.

**Points to remember:**
- `default` method: has a body, inherited by implementing classes, can be overridden. Used to add a method without breaking old classes.
- `static` method: belongs to the interface, called as `InterfaceName.method()`, not inherited.
- `private` method: helper inside the interface, used by its own default methods, not visible outside.
- An implementing class must still implement all abstract methods.

**Syntax:**
```java
interface A { default void show() { }  static void info() { }  private void helper() { } }
```

---

## 15. Nested Interface

**What it is:** An interface declared inside a class or another interface.

**Points to remember:**
- Accessed as `Outer.Inner`.
- It is implicitly static.
- Used to keep a contract close to the class that owns it.
- A class can implement the nested interface while extending the outer class.

**Syntax:**
```java
class Outer { interface Inner { void show(); } }  class Impl extends Outer implements Outer.Inner { public void show() { } }
```
