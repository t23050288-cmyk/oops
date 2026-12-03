# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2025

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Define inheritance. List and explain different types of inheritance in Java

**Inheritance**.

### Definition
Think of inheritance as a family tree. The son gets the father's house and name for free. In Java the child class (the taker) gets the parent fields and methods. The parent is the superclass (giver) and the child is the subclass (taker). The `extends` word makes that link.

### Points
1. `extends` sits in the child class line.
2. Shared code is written once, inside the parent class.
3. The child gets every parent member that is not private.
4. Private parent members stay hidden inside the child.
5. Constructors (setup methods) are not inherited, but run first.
6. Single: one parent and one child, one straight link.
7. Multilevel: A to B to C, a chain of three.
8. Hierarchical: one parent with many children below it.
9. Many parents: only interfaces (job lists) allow that.
10. Hybrid: a mix of the types written above.

### Syntax
```java
class SubClassName extends SuperClassName { }
```

**Example**.
```java
class Animal { void eat() { } }
class Dog extends Animal { void bark() { } }     // one parent
class Puppy extends Dog { void weep() { } }      // a chain
class Cat extends Animal { void meow() { } }     // many children
```

### Program
Program: `programs/Q1/InheritanceTypes.java`

### Output
```
-- single level --
Animal eats food
Dog barks
-- multilevel --
Animal eats food
Dog barks
Puppy weeps
-- hierarchical --
Animal eats food
Cat meows
-- hybrid (classes + interfaces) --
Duck swims
Duck flies
```

### Conclusion
The child reuses the parent code.

---

---

## Q.5b SHAPE / CIRCLE / TRIANGLE / SQUARE program using inheritance and polymorphism

**SHAPE**.

### Definition
Think of a drawing book with one page for each shape. Each page says draw me, and each shape does it its own way. In Java `SHAPE` is the parent class, and three children write its methods again.

### Points
1. `SHAPE` holds the common method names for all shapes.
2. The three children extend `SHAPE`, so one parent has many children.
3. Each child overrides `DRAW()`, `ERASE()` and `AREA()`.
4. `AREA()` returns `double`, because areas have decimals.
5. A `SHAPE[]` array holds objects of three different classes.
6. The loop uses one reference type and one set of calls.
7. The real object picks the version at run time.
8. Circle uses `3.14*r*r` and Triangle uses `0.5*b*h`.
9. Square uses `side*side`, so its area is a whole number.
10. A new shape needs one new class only.

### Syntax
```java
class ChildClassName extends SHAPE { @Override void DRAW() { } }
```

**Example**.
```java
class SHAPE { void DRAW() { } double AREA() { return 0; } }
class CIRCLE extends SHAPE {
    void DRAW() { System.out.println("circle"); }
    double AREA() { return 3.14 * 7 * 7; }
}
SHAPE s = new CIRCLE(); s.DRAW();
```

### Program
Program: `programs/Q14/ShapePolymorphism.java`

### Output
```
CIRCLE  : DRAW, radius 7.0
CIRCLE  : ERASE, radius 7.0
AREA    = 153.86

TRIANGLE: DRAW, base 4.0 height 6.0
TRIANGLE: ERASE, base 4.0 height 6.0
AREA    = 12.0

SQUARE  : DRAW, side 5.0
SQUARE  : ERASE, side 5.0
AREA    = 25.0

```

### Conclusion
One parent type, many shapes.

---

---

## Q.6a Explain method overriding and how to prevent it

**final**.

### Definition
Think of a fixed recipe on a hotel wall. Any cook may read it, but nobody may change it. In Java a `final` method can be inherited and called. But the child cannot write it again.

### Points
1. Overriding needs the same name and the same parameters.
2. It also needs a parent child link between the classes.
3. The real object decides at run time, not the reference.
4. `@Override` lets the compiler check the signature for you.
5. To block it, mark the parent method as `final`.
6. A child that tries anyway gets a compile error.
7. A `final` method is inherited, but it cannot be replaced.
8. `private` methods are hidden, so they cannot be overridden.
9. `static` methods are hidden too, not overridden.
10. A `final` class cannot be extended at all.

### Syntax
```java
class ParentClassName { final void methodName() { } }
```

**Example**.
```java
class Parent { final void show() { System.out.println("Parent"); } }
class Child extends Parent {
    void display() { System.out.println("Child"); }
    // void show() { }    // ERROR: show is final
}
new Child().show();
```

### Program
Program: `programs/Q8/OverridingAndFinal.java`

### Output
```
display() of Child, overridden
final show() of Parent
```

### Conclusion
`final` blocks the override.

---

---

## Q.6b What is an interface? Give general form and implementation example

**Interface**.

### Definition
Think of a courier slip. It lists the address, and the courier does the rest. In Java an interface lists the method names, and the class writes the bodies. You cannot create an interface with `new`.

### Points
1. It is declared with `interface`, not with `class`.
2. Methods are `public abstract` by default, so they have no body.
3. Variables are `public static final` and need a value.
4. It has no object fields and no constructors.
5. A class uses `implements` to accept the promise.
6. The methods written in the class must be `public`.
7. All abstract methods must be written, or the class stays abstract.
8. An interface reference can hold any object that implements it.
9. One class can implement many interfaces, separated by commas.
10. Since Java 8 it can also hold `default` and `static` methods.

The general form is `interface Name { ... }`. Then `class X implements Name`.

### Syntax
```java
class ClassName implements InterfaceName { public returnType methodName(parameters) { } }
```

**Example**.
```java
interface Vehicle { int WHEELS = 4; void start(); }
class Car implements Vehicle {
    public void start() { System.out.println("Car starts"); }
}
Vehicle v = new Car(); v.start();
System.out.println(Vehicle.WHEELS);
```

### Program
Program: `programs/Q16/InterfaceBasic.java`

### Output
```
Car starts
Car stops
Bike starts with kick
Bike stops
WHEELS = 4
```

### Conclusion
A promise with public bodies.

---

---

## Q.7a Explain mechanism to create and import a package with code

**Packages**.

### Definition
Think of a courier parcel with a full address on it. The address tells the system where the parcel lives. In Java the `package` line (a folder name) sits first. Then `import` brings a class from that folder.

### Points
1. Write `package pack;` as the first statement of the file.
2. Keep the file in a folder named `pack`.
3. Compile from the parent folder with `javac -d . pack/Addition.java`.
4. The `-d` option builds the folder structure for you.
5. `import pack.*;` brings in all public classes.
6. `import pack.Addition;` brings in one class only.
7. `pack.Addition` works with no import at all.
8. Set the class path so the JVM finds the package.
9. Only `public` classes can be used from another package.
10. Package names are lowercase, and sub packages use dots.

### Syntax
```java
package packName;
import packName.ClassName;
```

**Example**.
```java
// file pack/Addition.java
package pack;
public class Addition { public void sum() { } }
// file UsePack.java
import pack.*;
class UsePack { void use() { new Addition().sum(); } }
```

### Program
Program: `programs/Q23/pack` with `programs/Q23/UsePack.java` and `programs/Q23/UseQualified.java`

### Output
```
Sum : 25
Difference : 5
Sum : 12
Difference : 5
```

### Conclusion
Folder plus package line.

---

---

## Q.8b(ii) Explain four categories of visibility for class members based on packages

**Four levels**.

### Definition
Think of a house with four doors. One opens only for you, one for the family, one for relatives, one for all. In Java the four levels are `private`, default, `protected` and `public`. The package (a folder of related classes) decides the two middle levels.

### Points
1. `private` works only inside the same class.
2. Default, with no keyword, works inside the same package only.
3. `protected` adds child classes, even in other packages.
4. `public` works everywhere, in every package and class.
5. A protected member of another package comes only through inheritance.
6. `private` is the tightest and `public` the widest.
7. The order is private, default, protected, public.
8. A top level class can be `public` or default only.
9. The compiler checks access, so a wrong use fails.
10. Good practice keeps fields private and shows little.

### Syntax
```java
package pkgName; public class ClassName { protected int variableName; }
```

**Example**.
```java
package pkg1;
public class Protection {
    private int a = 2;                      // class only
    protected int b = 3; public int c = 4;  // package, then everywhere
    int n = 1;                              // default: package only
}
```

### Program
Program: `programs/Q22/pkg1` and `programs/Q22/pkg2`

### Output
Run of `pkg1`:
```
base constructor of pkg1.Protection
n      = 1
n_priv = 2
n_prot = 3
n_publ = 4
same package, derived class
n      = 1
n_prot = 3
n_publ = 4
base constructor of pkg1.Protection
n      = 1
n_priv = 2
n_prot = 3
n_publ = 4
same package, non subclass
n      = 1
n_prot = 3
n_publ = 4
```

Run of `pkg2`:
```
base constructor of pkg1.Protection
n      = 1
n_priv = 2
n_prot = 3
n_publ = 4
other package, derived class
n_prot = 3
n_publ = 4
base constructor of pkg1.Protection
n      = 1
n_priv = 2
n_prot = 3
n_publ = 4
other package, non subclass
n_publ = 4
```

### Conclusion
Packages decide visibility.

---

---
