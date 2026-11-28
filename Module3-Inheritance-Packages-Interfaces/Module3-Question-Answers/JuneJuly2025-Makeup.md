# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5b Explain the use of final with inheritance

### Definition
`final` means "cannot be changed further". With inheritance it is used in three places. A final variable becomes a constant, a final method cannot be overridden, and a final class cannot be extended.

### Points
1. `final` variable: the value cannot be reassigned after the first assignment.
2. `final` method: the child cannot override it, but it can inherit and call it.
3. `final` class: no class can extend it, so it cannot act as a parent.
4. A blank final is declared without a value and set once inside the constructor.
5. `static final` is the normal way to write a constant, and the name is in capitals.
6. A final parameter cannot be reassigned inside the method body.
7. A final reference cannot point to another object, but the object data can still change.
8. `final` makes code safer, because no subclass can change the behaviour.
9. `String` and `Integer` are final classes in Java.
10. `final` and `abstract` cannot be used together, because an abstract method must be implemented.

In the program `RATE = 7.0` fails, overriding `rules()` fails, and `class Copy extends Locked` fails. All three errors come from the same keyword.

### Syntax
```java
class Parent {
    final dataType CONSTANT = value;      // final variable
    final void methodName() { }           // final method
}

final class LastClass { }

// class Child extends LastClass { }      // ERROR
```

### Program
Program: `programs/Q10/FinalDemo.java`

### Output
```
Rate = 6.5 %
Follow the bank rules
Object of a final class
```

### Conclusion
`final` protects a variable, a method or a class from further change, and this control matters most in inheritance.

---

---

## Q.5a Define overriding, dynamic method dispatch, abstract class and uses of super

### Definition
This question asks for four definitions. Overriding is redefining a parent method in the child. Dynamic method dispatch is run time selection of the overridden method. An abstract class cannot be instantiated and may hold abstract methods. `super` refers to the parent part of the object.

### Points
1. Overriding: same name and same parameters in a subclass, with a new body, for run time polymorphism.
2. Overriding rules: return type same or subtype, visibility not reduced, `final`, `static` and `private` cannot be overridden.
3. Dynamic method dispatch: a parent reference holds a child object, and the JVM calls the method of the object, not of the reference.
4. Dispatch needs overriding, and it is late binding, so the decision is at run time.
5. Abstract class: declared with `abstract`, cannot be created with `new`, used as a base for common code.
6. Abstract method: declared with `abstract`, has no body and ends with a semicolon, so the child must implement it.
7. A class with even one abstract method must be declared abstract.
8. Uses of `super`: call the parent constructor with `super()` or `super(args)`.
9. Uses of `super`: reach a hidden parent field or an overridden parent method with `super.member`.
10. All four work together: the abstract parent declares, the child implements, the reference dispatches, and `super` reaches parent code.

### Syntax
```java
abstract class Parent {
    Parent(dataType value) { }
    abstract void mustDo();
    void common() { }
}

class Child extends Parent {
    Child(dataType value) { super(value); }
    @Override void mustDo() { }
}

Parent ref = new Child(value);
ref.mustDo();
```

### Program
Program: `programs/Q12/DefineTerms.java`

### Output
```
Name: Tommy
Tommy barks
Name: Kitty
Kitty meows
```

### Conclusion
Overriding changes behaviour in the child, dispatch selects it at run time, abstract classes force implementation, and `super` reaches the parent.

---

---

## Q.5c SHAPE / CIRCLE / TRIANGLE / SQUARE program using inheritance and polymorphism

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

## Q.6a Interface reference, variables, nested interface, multiple inheritance definitions

### Definition
An interface reference is a variable whose type is the interface, and it can point to any object of an implementing class. Interface variables are constants, because they are `public static final`. A nested interface is declared inside another interface or inside a class. Multiple inheritance through interfaces means one class implements several interfaces.

### Points
1. Interface reference: `Printable p = new Demo();` is valid when `Demo implements Printable`.
2. Through the reference only interface methods can be called, not the extra methods of the class.
3. The call goes to the object, so the implementing version runs.
4. Interface variable: always `public static final`, so `COPIES = 2` cannot be changed.
5. The variable must be initialised where it is declared.
6. It is accessed as `InterfaceName.CONSTANT`, or through the implementing class.
7. Nested interface: declared inside a class or interface, and used as `Outer.Inner`.
8. A nested interface is implicitly `static`, so no outer object is needed.
9. Multiple inheritance: `class C implements A, B` is allowed, and `interface C extends A, B` is also allowed.
10. If two interfaces have the same method signature, one implementation satisfies both.

In the program `p` is a `Printable` reference, so it can call only `print()`. `Demo.Inner` is nested, and `Both` extends two interfaces.

### Syntax
```java
interface One {
    int VALUE = 10;
    void m1();
}

interface Two { void m2(); }

interface Both extends One, Two { }

class Impl implements Both {
    public void m1() { }
    public void m2() { }
    interface Inner { void m3(); }
}

One ref = new Impl();
ref.m1();
```

### Program
Program: `programs/Q17/InterfaceTerms.java`

### Output
```
print() called, copies = 2
print() called, copies = 2
show() called
innerShow() of nested interface
COPIES = 2
```

### Conclusion
An interface reference can hold any implementing object, interface variables are final constants, and nested and multiple interfaces extend the same idea.

---

---

## Q.6c Resizable interface with resizeWidth/resizeHeight implemented by Rectangle

### Definition
Here `Resizable` declares two methods, `resizeWidth(int width)` and `resizeHeight(int height)`. The class `Rectangle` implements both and changes its own width and height. This shows that an interface can declare more than one method.

### Points
1. The interface has two abstract methods, so the class must write both.
2. `Rectangle` keeps `width` and `height` as private fields.
3. The constructor sets the first values, here 10 and 5.
4. `resizeWidth(int width)` changes only the width.
5. `resizeHeight(int height)` changes only the height.
6. `show()` prints width, height and area, and it is not part of the interface.
7. `Resizable ref = r;` uses the interface type for the reference.
8. Both resize calls go through the interface reference, which shows dispatch.
9. The same `Rectangle` object is used, so the second `show()` prints the new values.
10. Area is `width * height`, so 10 by 5 gives 50 and 20 by 8 gives 160.

### Syntax
```java
interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable {
    private int width, height;
    public void resizeWidth(int width) { this.width = width; }
    public void resizeHeight(int height) { this.height = height; }
}

Resizable ref = new Rectangle(10, 5);
ref.resizeWidth(20);
ref.resizeHeight(8);
```

### Program
Program: `programs/Q21/ResizableRectangle.java`

### Output
```
Width = 10, Height = 5, Area = 50
Width = 20, Height = 8, Area = 160
```

### Conclusion
An interface can declare several methods, and Rectangle implements both resize methods to change its own dimensions.

---

---

## Q.7b Explain four categories of visibility for class members based on packages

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

## Q.7c Create package mypack, import it and use its class

### Definition
This program creates a package `mypack` with one class `Student`, then imports that class in another file and creates objects of it. It shows the full cycle: define, compile with the right folder, import and use.

### Points
1. `Student.java` starts with `package mypack;` as the first line.
2. The file is stored in a folder named `mypack`.
3. `Student` is `public`, so other packages can use it.
4. Its fields `usn` and `name` are `private`, so they are hidden.
5. The constructor sets both fields.
6. `display()` prints the data, and it is `public`.
7. `UseMyPack.java` is in the parent folder and has no package statement.
8. It uses `import mypack.Student;` to bring in one class.
9. Two objects are created with different data, so the class is reused.
10. Compile with `javac -d . mypack/Student.java`, then compile `UseMyPack.java`.

The private fields are the access protection part. Code in `UseMyPack` can create a `Student` and call `display()`, but it cannot read `usn` or `name` directly.

### Syntax
```java
// file mypack/Student.java
package mypack;

public class Student {
    private int usn;
    private String name;

    public Student(int usn, String name) { this.usn = usn; this.name = name; }

    public void display() { }
}
```
```java
// file UseMyPack.java
import mypack.Student;

public class UseMyPack {
    public static void main(String[] args) {
        Student s = new Student(101, "Ravi");
        s.display();
    }
}
```

### Program
Program: `programs/Q24/mypack` with `programs/Q24/UseMyPack.java`

### Output
```
USN: 101, Name: Ravi
USN: 102, Name: Anu
```

### Conclusion
A package is created by the `package` line plus a matching folder, and the class is then imported with `import mypack.Student` and used normally.

---

---

## Q.7a Define package, access protection, importing, and related terms

### Definition
A package is a named collection of related classes and interfaces. Access protection is the control over which members are visible outside the class or package. Importing is the statement that lets a program use classes of another package without writing the full name. Related terms are class path, default package and sub package.

### Points
1. Package: a group of related classes, declared with `package name;`, and it also acts as a namespace.
2. Benefits: name clash is avoided, classes are organised, and access can be controlled.
3. Access protection: the four levels `private`, default, `protected` and `public` decide visibility.
4. `private` is class only, default is package only, `protected` adds subclasses, `public` is everywhere.
5. Importing: `import pack.*;` for all classes, `import pack.Class;` for one class.
6. A full name like `java.util.Scanner` works without any import.
7. The `import` statement comes after the `package` statement and before the class.
8. Class path: the list of folders where the compiler and JVM look for packages.
9. Default package: a file with no `package` statement belongs to the unnamed package, and it cannot be imported.
10. Sub package: a package inside a package, written with dots, like `java.util`, and it is not imported automatically.

In the program `Demo` has the four access levels. Inside the class all four work. From the same package the private one fails, so that line is commented. The `Scanner` part shows importing from the built in `java.util` package.

### Syntax
```java
package mypack;              // package statement, first line

import java.util.Scanner;    // import one class
import mypack.*;             // import a whole package

public class ClassName {
    private int a;           // class only
    int b;                   // package only
    protected int c;         // package and subclasses
    public int d;            // everywhere
}
```

### Program
Program: `programs/Q25/PackageTerms.java`

### Output
```
inside Demo: 1 2 3 4
same package: b = 2
same package: c = 3
same package: d = 4
Scanner sum = 30
```

### Conclusion
A package groups related classes and controls visibility, while import and class path decide how those classes are found and used.

---
