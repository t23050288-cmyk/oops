# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2025

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Define inheritance. List and explain different types of inheritance in Java

*Inheritance.*

### Definition
Inheritance lets one class take the fields and methods of another class. The giver is the parent and the taker is the child.
Like a family tree: the son gets the father's house for free.

### Remember
**S-M-H-H-I** = Single, Multilevel, Hierarchical, Hybrid, Interfaces.

### Points
1. **extends** = the word that links child to parent.
2. **Reuse** = common code sits once in the parent.
3. **Child gets** = every parent member that is not private.
4. **Private stays hidden** = the child cannot touch private parent members.
5. **Constructors** = not inherited, but the parent one runs first.
6. **Single** = one parent, one child, one straight link.
7. **Multilevel** = A to B to C, a chain of levels.
8. **Hierarchical** = one parent with many children under it.
9. **Many parents** = only interfaces (pure job lists) allow this.
10. **Hybrid** = a mix of the shapes written above.

### Syntax
```java
class ChildClassName extends ParentClassName { }
```

### Example
```java
class Animal { void eat() { } }
class Dog extends Animal { void bark() { } }      // single
class Puppy extends Dog { void weep() { } }       // multilevel
class Cat extends Animal { void meow() { } }      // hierarchical
```

### Exam tip
Write the word inheritance, then the five shapes as a small tree. 6 marks in 6 minutes.

---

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

*SHAPE.*

### Definition
`SHAPE` is the parent class with the common method names. Three children write those methods their own way.
Like a drawing book with one page for each shape.

### Remember
**O-A-R-L** = Override, Area, Reference array, Loop.

### Points
1. **Parent** = `SHAPE` holds the common method names.
2. **Children** = three classes extend `SHAPE`.
3. **Override** = each child rewrites `DRAW()`, `ERASE()` and `AREA()`.
4. **double** = `AREA()` returns `double`, because areas have decimals.
5. **Array** = a `SHAPE[]` array holds three different classes.
6. **One loop** = one reference type and one set of calls.
7. **Run time** = the real object picks the version.
8. **Formulas** = Circle uses `3.14*r*r` and Triangle uses `0.5*b*h`.
9. **Square** = it uses `side*side`, so its area is a whole number.
10. **Growth** = a new shape needs one new class only.

### Syntax
```java
class ChildClassName extends SHAPE { @Override void DRAW() { } }
```

### Example
```java
class SHAPE { void DRAW() { } double AREA() { return 0; } }
class CIRCLE extends SHAPE {
    void DRAW() { System.out.println("circle"); }
    double AREA() { return 3.14 * 7 * 7; }
}
SHAPE s = new CIRCLE(); s.DRAW();
```

### Exam tip
Write the parent class first, then one child, then the loop. 10 marks in 10 minutes.

---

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

*Overriding and final.*

### Definition
Overriding lets the child replace a parent method body. A `final` method blocks that change.
Like a fixed recipe on a hotel wall: any cook reads it, nobody changes it.

### Remember
**F-S-P-C** = Final method, Static, Private, Class.

### Points
1. **Same signature** = name and parameters must match the parent.
2. **Parent link** = an IS-A relation is needed between the classes.
3. **Run time pick** = the real object decides, not the reference.
4. **@Override** = the compiler checks the signature for you.
5. **final method** = the child cannot rewrite it at all.
6. **Compile error** = a child that tries anyway does not build.
7. **Still inherited** = a final method is passed down.
8. **private methods** = hidden in the class, so no override.
9. **static methods** = hidden, not overridden, because they belong to the class.
10. **final class** = it cannot be extended by any class.

### Syntax
```java
class ParentClassName { final void methodName() { } }
```

### Example
```java
class Parent { final void show() { System.out.println("Parent"); } }
class Child extends Parent {
    void display() { System.out.println("Child"); }
    // void show() { }    // ERROR: show is final
}
new Child().show();
```

### Exam tip
Write the word final and its three targets first. 8 marks in 6 minutes.

---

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

*Interface.*

### Definition
An interface lists method names and constants, and it cannot be created with `new`. A class signs the contract with `implements`.
Like a courier slip: it lists the address, the courier does the rest.

### Remember
**D-P-C-I** = Declare, Public methods, Constants, implements.

### Points
1. **interface** = the keyword used instead of `class`.
2. **Public abstract** = plain methods have no body by default.
3. **Constants** = variables are `public static final` and need a value.
4. **No state** = no object fields and no constructors.
5. **implements** = the class accepts the promise with this word.
6. **public bodies** = the written methods must be `public`.
7. **All or abstract** = write all methods, or stay abstract.
8. **Reference** = an interface reference can hold any class that implements it.
9. **Many** = one class can implement many interfaces, separated by commas.
10. **Java 8** = `default` and `static` methods are allowed since then.

### Syntax
```java
class ClassName implements InterfaceName { public returnType methodName(parameters) { } }
```

### Example
```java
interface Vehicle { int WHEELS = 4; void start(); }
class Car implements Vehicle {
    public void start() { System.out.println("Car starts"); }
}
Vehicle v = new Car(); v.start();
System.out.println(Vehicle.WHEELS);
```

### Exam tip
Write the general form first, then the two line example. 8 marks in 7 minutes.

---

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

*Packages.*

### Definition
A package is a folder of related classes. The `package` line names the folder, and `import` brings a class from it.
Like a courier parcel with a full address on it.

### Remember
**P-F-C-I** = Package line, Folder, Compile, Import.

### Points
1. **First line** = write `package pack;` as the first statement.
2. **Folder** = keep the file in a folder named `pack`.
3. **Compile** = run `javac -d . pack/Addition.java` from the parent folder.
4. **-d option** = it builds the folder structure for you.
5. **Star import** = `import pack.*;` brings all public classes.
6. **Single import** = `import pack.Addition;` brings one class only.
7. **No import** = `pack.Addition` works with no import at all.
8. **Class path** = set it so the JVM finds the package.
9. **public only** = only public classes can be used from another package.
10. **Naming** = package names are lowercase, and sub packages use dots.

### Syntax
```java
package packName; import packName.ClassName;
```

### Example
```java
// file pack/Addition.java
package pack;
public class Addition { public void sum() { } }
// file UsePack.java
import pack.*;
class UsePack { void use() { new Addition().sum(); } }
```

### Exam tip
Write the folder name and the package line first, then the import. 8 marks in 7 minutes.

---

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

*Four levels.*

### Definition
Java has four visibility levels for members: `private`, default, `protected` and `public`. The package (folder of classes) decides the two middle levels.
Like a house with four doors, from one person to everyone.

### Remember
**P-D-P-P** = Private, Default, Protected, Public.

### Points
1. **private** = it works only inside the same class.
2. **default** = no keyword, and it works inside the same package.
3. **protected** = it adds child classes, even in other packages.
4. **public** = it works everywhere, in every package and class.
5. **Other package** = a protected member comes only through inheritance.
6. **Tightest** = private is the narrowest and public the widest.
7. **Order** = private, default, protected, public.
8. **Top class** = it can be public or default only.
9. **Compiler check** = a wrong use fails at compile time.
10. **Good practice** = keep fields private and show only what is needed.

### Syntax
```java
package pkgName; public class ClassName { protected int variableName; }
```

### Example
```java
package pkg1;
public class Protection {
    private int a = 2;                      // class only
    protected int b = 3; public int c = 4;  // package, then everywhere
    int n = 1;                              // default: package only
}
```

### Exam tip
Draw the four row access table first, then one line each. 8 marks in 7 minutes.

---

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
