# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2025

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Define inheritance. List and explain different types of inheritance in Java

### Definition
Inheritance is the process by which one class acquires the fields and methods of another class. The giver is the superclass and the receiver is the subclass. Java uses the `extends` keyword. It creates an IS-A relationship between the two classes.

### Points
1. `extends` is used, and one class extends exactly one class.
2. Common code is written once in the parent, so the child reuses it.
3. The child gets all non private members, and can add its own members.
4. `private` members exist in the child object but are not accessible there.
5. Constructors are not inherited, and they run parent first.
6. The child can override an inherited method with a new body.
7. Java allows single, multilevel and hierarchical inheritance of classes.
8. Multiple inheritance of classes is not allowed, due to the diamond problem. Interfaces do it instead.

| Type | Meaning | Example |
|---|---|---|
| Single | one parent, one child | Dog extends Animal |
| Multilevel | chain A to B to C | Puppy extends Dog extends Animal |
| Hierarchical | one parent, many children | Cat and Dog extend Animal |
| Multiple | many parents | not for classes, only interfaces |
| Hybrid | mix of the above | classes plus interfaces |

### Syntax
```java
class SuperClass {
    returnType methodName() { }
}

class SubClass extends SuperClass {
    returnType newMethod() { }
}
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
Inheritance lets a class reuse another class, and Java allows single, multilevel and hierarchical forms, with multiple inheritance only through interfaces.

---

---

## Q.5b SHAPE / CIRCLE / TRIANGLE / SQUARE program using inheritance and polymorphism

### Definition
`SHAPE` is the superclass with `DRAW()`, `ERASE()` and `AREA()`. `CIRCLE`, `TRIANGLE` and `SQUARE` extend it and override all three methods. A `SHAPE` array holds the three objects, and one loop calls the methods, so each object answers in its own way.

### Points
1. `SHAPE` is the general class and holds the common method names.
2. The three children extend `SHAPE`, so this is hierarchical inheritance.
3. Each child overrides `DRAW()`, `ERASE()` and `AREA()`.
4. `AREA()` returns `double`, because areas are not always whole numbers.
5. The array `SHAPE[] shapes` holds objects of three different classes.
6. The loop uses one reference type and one set of calls.
7. The version that runs is decided by the object at run time, which is dynamic dispatch.
8. Circle uses `3.14 * r * r`, Triangle uses `0.5 * base * height`, Square uses `side * side`.
9. Adding a new shape needs one new class only, and the loop does not change.
10. A blank line after each shape keeps the output readable.

### Syntax
```java
class SHAPE {
    void DRAW() { }
    double AREA() { return 0; }
}

class CIRCLE extends SHAPE {
    @Override void DRAW() { }
    @Override double AREA() { return 3.14 * r * r; }
}

SHAPE[] shapes = { new CIRCLE(r), new TRIANGLE(b, h), new SQUARE(s) };
for (SHAPE s : shapes) { s.DRAW(); double a = s.AREA(); }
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
The SHAPE program shows inheritance for reuse and polymorphism for one call with many forms, all through a single superclass reference.

---

---

## Q.6a Explain method overriding and how to prevent it

### Definition
Method overriding means redefining a superclass method in a subclass with the same signature. To prevent it, the parent method is declared `final`. A final method can be inherited and called, but its body cannot be replaced.

### Points
1. Overriding needs the same name, same parameters and a compatible return type.
2. It needs an inheritance relation between the two classes.
3. It is decided at run time, from the object and not the reference.
4. `@Override` lets the compiler check the signature.
5. To stop overriding, mark the parent method as `final`.
6. If the child still tries, the compiler gives an error.
7. A final method is inherited and can be called on a child object.
8. `private` methods cannot be overridden, because they are not visible.
9. `static` methods are not overridden, they are hidden.
10. A whole class can be final, and then it cannot be extended at all.

In the program `show()` is final, so the commented override in `Child` would not compile. `display()` is not final, so the child overrides it without any problem.

### Syntax
```java
class Parent {
    final void methodName() { }      // cannot be overridden
    void otherMethod() { }           // can be overridden
}

class Child extends Parent {
    @Override
    void otherMethod() { }
}
```

### Program
Program: `programs/Q8/OverridingAndFinal.java`

### Output
```
display() of Child, overridden
final show() of Parent
```

### Conclusion
Overriding redefines a parent method in the child, and `final` on the parent method blocks it at compile time.

---

---

## Q.6b What is an interface? Give general form and implementation example

### Definition
An interface is a named collection of abstract method declarations and constants. It is Java's way of specifying a contract. A class that implements the interface agrees to provide all the methods. An interface cannot be instantiated, but an interface reference can point to an implementing object.

### Points
1. It is declared with the `interface` keyword instead of `class`.
2. Methods are `public abstract` by default, so the body is missing.
3. Variables are `public static final` by default and must be given a value.
4. An interface cannot have instance fields and cannot have constructors.
5. A class implements it with the `implements` keyword.
6. The implementing methods must be `public`, because interface methods are public.
7. All abstract methods must be implemented, else the class must be abstract.
8. An interface reference can hold an object of any implementing class.
9. One class can implement several interfaces, separated by commas.
10. Since Java 8 an interface can also have `default` and `static` methods with bodies.

General form: `interface Name { constants; abstract methods; }` and then `class X implements Name { ... }`. The class must give bodies for every abstract method.

### Syntax
```java
interface InterfaceName {
    dataType CONSTANT = value;
    returnType methodOne(parameters);
    returnType methodTwo(parameters);
}

class ClassName implements InterfaceName {
    public returnType methodOne(parameters) { return value; }
    public returnType methodTwo(parameters) { return value; }
}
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
An interface is a contract of abstract methods and constants, and a class implements it by writing public bodies for every method.

---

---

## Q.7a Explain mechanism to create and import a package with code

### Definition
A package is a named group of related classes. To create one, the `package` statement is written as the first line of the file, and the file is kept in a folder with the same name. To use it, another program writes an `import` statement or the fully qualified class name.

### Points
1. Write `package pack;` as the very first statement, before any import or class.
2. Save the file inside a folder named `pack`, so the folder name matches the package.
3. Compile from the parent folder with `javac -d . pack/Addition.java`, where `-d` builds the folder structure.
4. Import with `import pack.*;` to get all public classes of the package.
5. Import with `import pack.Addition;` to get only one class.
6. Use the full name `pack.Addition` when no import is written.
7. Set the class path so the JVM can find the package, for example `java -cp . UsePack`.
8. Only `public` classes of a package can be used from another package.
9. Package names are lowercase by convention, and sub packages use dots, like `pack.util`.
10. The same class name can exist in two packages, because the package name is part of the full name.

There are two ways to use a package class. The import statement is shorter, and the fully qualified name needs no import and is clearer when two packages have the same class name.

### Syntax
```java
// file pack/Addition.java
package pack;

public class Addition {
    public void sum() { }
}
```
```java
// file UsePack.java, in the parent folder
import pack.*;

public class UsePack {
    public static void main(String[] args) {
        Addition a = new Addition();
        a.sum();
    }
}
```
```java
pack.Addition a = new pack.Addition();   // no import needed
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
A package is created with the `package` statement and a matching folder, and it is used with `import pack.*`, `import pack.Class` or the full class name.

---

---

## Q.8b(ii) Explain four categories of visibility for class members based on packages

### Definition
Java controls who can use a member with four access levels: `private`, default (no keyword), `protected` and `public`. The package is the unit that decides the middle two levels. So a member can be visible in the class, in the package, in a subclass, or everywhere.

### Points
1. `private`: visible only inside the same class, not even in a subclass.
2. Default (no modifier): visible inside the same package only, also called package private.
3. `protected`: visible inside the same package, and also in subclasses of other packages.
4. `public`: visible everywhere, in every package and every class.
5. A protected member of another package is reachable in a subclass only through inheritance, not through a parent object.
6. `private` is the most restrictive and `public` is the most open.
7. The order of openness is private, default, protected, public.
8. A top level class can be `public` or default only, not private or protected.
9. Access control is checked by the compiler, so a wrong use is a compile time error.
10. Good practice is to keep fields `private` and expose only what is needed.

| Modifier | Same class | Same package | Other package subclass | Other package |
|---|---|---|---|---|
| `private` | Yes | No | No | No |
| default | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes | No |
| `public` | Yes | Yes | Yes | Yes |

In the program the derived class in `pkg2` reads `n_prot` and `n_publ` only, and the non subclass in `pkg2` reads `n_publ` only.

### Syntax
```java
package pkg1;

public class Protection {
    int n = 1;                 // default
    private int n_priv = 2;    // class only
    protected int n_prot = 3;  // package and subclasses
    public int n_publ = 4;     // everywhere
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
The four levels private, default, protected and public decide visibility by class, by package, by subclass and by everyone.

---

---
