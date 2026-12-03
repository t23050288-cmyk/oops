# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5b Explain the use of final with inheritance

**final**.

### Definition
Think of a sealed bottle. You can use it, but you cannot open it or change what is inside. In Java `final` locks a variable, a method or a class.

### Points
1. A `final` variable cannot be given a new value.
2. A `final` method can be inherited, but not overridden.
3. A `final` class cannot be extended by any class.
4. A blank `final` gets its value once, in the constructor.
5. `static final` is the normal way to write a constant.
6. Constant names are written in capital letters.
7. A `final` parameter cannot be given a new value inside.
8. A `final` reference cannot point to a new object.
9. But the data inside that object can still change.
10. `final` and `abstract` cannot sit on the same method.

### Syntax
```java
final class ClassName { final dataType CONSTANT = value; }
```

**Example**.
```java
class Bank {
    final double RATE = 6.5;            // constant
    final void rules() { System.out.println("Follow rules"); }
}
final class Locked { }
// class Copy extends Locked { }        // ERROR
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
`final` blocks changes.

---

---

## Q.5a Define overriding, dynamic method dispatch, abstract class and uses of super

**Four terms**.

### Definition
Think of a family business. The father sets the rules, and the son follows them in his own way. Overriding, dispatch, abstract class and `super` (the parent door) all work in that one pair.

### Points
1. Overriding: the child writes a parent method again.
2. Overriding keeps the return type the same or smaller.
3. Overriding cannot hide the method more, or touch `final`.
4. Dispatch: a parent reference holds a child object.
5. Dispatch runs the method of the real object.
6. Abstract class: marked `abstract`, and `new` is not allowed.
7. Abstract method: no body, just a name and a semicolon.
8. One abstract method makes the whole class abstract.
9. `super()` calls the parent constructor, `super.member` reaches parent code.
10. All four work together in one parent child pair.

### Syntax
```java
abstract class ClassName { abstract returnType methodName(parameters); }
```

**Example**.
```java
abstract class Animal { abstract void sound(); }
class Dog extends Animal { void sound() { System.out.println("bark"); } }
Animal ref = new Dog();
ref.sound();      // dispatch calls the Dog version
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
Four terms, one design.

---

---

## Q.5c SHAPE / CIRCLE / TRIANGLE / SQUARE program using inheritance and polymorphism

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

## Q.6a Interface reference, variables, nested interface, multiple inheritance definitions

**Three terms**.

### Definition
Think of a remote that works with any TV. The remote is the interface reference, and any set can be plugged in. In Java an interface reference can point to any class that implements it.

### Points
1. `Printable p = new Demo();` works when `Demo implements Printable`.
2. Through that reference only interface methods can be called.
3. The call still reaches the object, so its own version runs.
4. Interface variables are `public static final`, so they cannot change.
5. The variable must get a value where it is written.
6. Use it as `InterfaceName.CONSTANT`, or through the class.
7. A nested interface sits inside a class or an interface.
8. It is used as `Outer.Inner` and is static by default.
9. `class C implements A, B` gives many parent types.
10. `interface C extends A, B` also works.

### Syntax
```java
interface BothName extends FirstName, SecondName { }
```

**Example**.
```java
interface Printable { int COPIES = 2; void print(); }
interface Showable { void show(); }
class Both implements Printable, Showable {
    public void print() { } public void show() { }
}
Printable p = new Both(); p.print();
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
References, constants, nesting, many parents.

---

---

## Q.6c Resizable interface with resizeWidth/resizeHeight implemented by Rectangle

**Two methods**.

### Definition
Think of a photo you can stretch sideways or up and down. Each direction has its own handle. In Java `Resizable` names two jobs, and `Rectangle` writes both.

### Points
1. Two abstract methods mean the class must write both.
2. `Rectangle` keeps `width` and `height` as private fields.
3. The constructor sets the first values, 10 and 5.
4. `resizeWidth(int width)` changes only the width.
5. `resizeHeight(int height)` changes only the height.
6. `show()` prints width, height and area.
7. `show()` is not part of the interface.
8. `Resizable ref = r;` uses the interface as the type.
9. Both resize calls go through that reference.
10. The area is `width * height`, so 50 becomes 160.

### Syntax
```java
interface InterfaceName { void methodOne(int value); void methodTwo(int value); }
```

**Example**.
```java
interface Resizable { void resizeWidth(int w); void resizeHeight(int h); }
class Rectangle implements Resizable {
    private int width = 10, height = 5;
    public void resizeWidth(int w) { this.width = w; }
    public void resizeHeight(int h) { this.height = h; }
}
```

### Program
Program: `programs/Q21/ResizableRectangle.java`

### Output
```
Width = 10, Height = 5, Area = 50
Width = 20, Height = 8, Area = 160
```

### Conclusion
Two methods, one object.

---

---

## Q.7b Explain four categories of visibility for class members based on packages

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

## Q.7c Create package mypack, import it and use its class

**mypack**.

### Definition
Think of a library shelf with a label on it. You put the book there, then borrow it by name. In Java `mypack` is the shelf, `Student` is the book, and `import` is the borrow.

### Points
1. `Student.java` starts with `package mypack;`.
2. The file sits in a folder named `mypack`.
3. `Student` is `public`, so other packages can use it.
4. Its fields `usn` and `name` are private, so they stay hidden.
5. The constructor sets both fields.
6. `display()` is public and prints the data.
7. `UseMyPack.java` stays in the parent folder, with no package line.
8. `import mypack.Student;` brings in that one class.
9. Two objects show that the class is reused.
10. Compile with `javac -d . mypack/Student.java` first.

The private fields are the access protection part.

### Syntax
```java
package packName; public class ClassName { private dataType variableName; }
```

**Example**.
```java
package mypack;
public class Student {
    private int usn;
    public Student(int usn) { this.usn = usn; }
    public void display() { System.out.println(usn); }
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
Package line plus folder.

---

---

## Q.7a Define package, access protection, importing, and related terms

**Package terms**.

### Definition
Think of a school bag with separate pockets. Each pocket holds one subject, so nothing mixes. In Java a package (a folder of related classes) groups classes and stops name clashes.

### Points
1. The `package name;` line acts as a family name.
2. It avoids name clashes and keeps classes organised.
3. Access protection has four levels, from private to public.
4. `private` is class only, default is package only.
5. `protected` adds child classes, and `public` is everywhere.
6. `import pack.*;` brings in all classes of a package.
7. `import pack.Class;` brings in just one class.
8. A full name like `java.util.Scanner` needs no import.
9. The class path lists the folders where packages are found.
10. A file with no `package` line sits in the default package.

### Syntax
```java
package packName; import packName.ClassName;
```

**Example**.
```java
package mypack;
import java.util.Scanner;
class Demo {
    private int a = 1;
    int b = 2; protected int c = 3; public int d = 4;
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
Packages group and protect classes.

---

---
