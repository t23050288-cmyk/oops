# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2025

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Define inheritance. List and explain different types of inheritance in Java

**Inheritance**.

### Definition
Inheritance means a child class takes the fields and methods of a parent class. The parent is the superclass (giver) and the child is the subclass (receiver). Java uses the `extends` keyword for this link.

### Points
1. `extends` is written in the child class line.
2. Common code stays once in the parent class.
3. The child gets every non private member of the parent.
4. Private members sit inside the child but are not visible there.
5. Constructors are not inherited, and the parent runs first.
6. Single: one parent and one child class.
7. Multilevel: A to B to C, in a chain.
8. Hierarchical: one parent with many children.
9. Multiple: many parents, allowed only by interfaces.
10. Hybrid: a mix of the above, using classes and interfaces.

### Syntax
```java
class SubClassName extends SuperClassName { }
```

**Example**.
```java
class Animal { void eat() { } }
class Dog extends Animal { void bark() { } }     // single level
class Puppy extends Dog { void weep() { } }      // multilevel
class Cat extends Animal { void meow() { } }     // hierarchical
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
Inheritance reuses parent code.

---

---

## Q.5b SHAPE / CIRCLE / TRIANGLE / SQUARE program using inheritance and polymorphism

**SHAPE**.

### Definition
`SHAPE` is the parent class with `DRAW()`, `ERASE()` and `AREA()`. `CIRCLE`, `TRIANGLE` and `SQUARE` extend it and override these methods. One parent array then calls them, and each object answers its own way.

### Points
1. `SHAPE` holds the common method names for all shapes.
2. The three children extend `SHAPE`, so this is hierarchical inheritance.
3. Each child overrides `DRAW()`, `ERASE()` and `AREA()`.
4. `AREA()` returns `double`, because areas have decimals.
5. A `SHAPE[]` array holds objects of three different classes.
6. The loop uses one reference type and one set of calls.
7. The real object picks the version at run time.
8. Circle uses `3.14*r*r` and Triangle uses `0.5*b*h`.
9. Square uses `side*side`, so the area is a whole number.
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
Overriding means a subclass redefines a parent method with the same signature. To stop it, mark the parent method as `final`. A final method can be called but not replaced.

### Points
1. Overriding needs the same name, parameters and a compatible return type.
2. It needs an inheritance relation between the two classes.
3. The object decides at run time, not the reference type.
4. `@Override` lets the compiler check the signature.
5. To block overriding, mark the parent method `final`.
6. A child that tries anyway gets a compile error.
7. A final method is inherited but cannot be replaced.
8. `private` methods cannot be overridden, because they are hidden.
9. `static` methods are hidden, not overridden.
10. A final class cannot be extended at all.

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
An interface is a named set of abstract methods and constants. It is a contract that a class agrees to follow. An interface cannot be created with `new`, but its reference works.

### Points
1. It is declared with the `interface` keyword, not `class`.
2. Methods are `public abstract` by default, so bodies are missing.
3. Variables are `public static final` and need a value.
4. It has no instance fields and no constructors.
5. A class uses `implements` to accept the contract.
6. The implementing methods must be `public`.
7. All abstract methods must be written, or the class is abstract.
8. An interface reference can hold any implementing object.
9. One class can implement several interfaces, separated by commas.
10. Since Java 8 it can also have `default` and `static` methods.

The general form is `interface Name { ... }`, then `class X implements Name`.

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
A contract with public bodies.

---

---

## Q.7a Explain mechanism to create and import a package with code

**Packages**.

### Definition
A package is a named group of related classes. The `package` line comes first in the file. Another program uses `import`, or the full class name.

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
Java has four access levels for class members. They are `private`, default, `protected` and `public`. The package decides the middle two levels.

### Points
1. `private` works only inside the same class.
2. Default, with no keyword, works inside the same package only.
3. `protected` adds subclasses, even in other packages.
4. `public` works everywhere, in every package and class.
5. A protected member of another package comes only through inheritance.
6. `private` is the tightest and `public` the widest.
7. The order is private, default, protected, public.
8. A top level class can be `public` or default only.
9. The compiler checks access, so a wrong use fails.
10. Good practice keeps fields private and exposes little.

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
