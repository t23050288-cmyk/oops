# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5b Explain the use of final with inheritance

*final.*

### Definition
`final` means this cannot be changed any further. With inheritance it locks a variable, a method or a class.
Like a sealed bottle: you can use it, but you cannot open it.

### Remember
**V-M-C-B-S** = Variable, Method, Class, Blank final, Static final.

### Points
1. **Variable** = a final variable takes one value only.
2. **Method** = it is inherited but cannot be overridden.
3. **Class** = no class can extend a final class.
4. **Blank final** = it gets its value once, inside the constructor.
5. **Constant** = `static final` is the normal way to write one.
6. **Naming** = constant names use capital letters.
7. **Parameter** = a final parameter cannot be given a new value.
8. **Reference** = a final reference cannot point to a new object.
9. **Inside data** = the data inside that object can still change.
10. **Clash** = `final` and `abstract` cannot sit on one method.

### Syntax
```java
final class ClassName { final dataType CONSTANT_NAME = value; }
```

### Example
```java
class Bank {
    final double RATE = 6.5;            // constant
    final void rules() { System.out.println("Follow rules"); }
}
final class Locked { }
// class Copy extends Locked { }        // ERROR
```

### Exam tip
Write the three targets of final first, then the example. 8 marks in 6 minutes.

---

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

*Four terms.*

### Definition
These four terms work together in one parent child pair. The child rewrites, the object picks, and the plan stays open.
Like a family business: the father sets rules, the son follows his way.

### Remember
**O-D-A-S** = Overriding, Dispatch, Abstract, Super.

### Points
1. **Overriding** = the child writes a parent method again.
2. **Same return** = the return type stays the same or smaller.
3. **No hiding** = the child cannot make the method more private.
4. **Dispatch** = a parent reference holds a child object.
5. **Real body** = the method of the real object runs.
6. **Abstract class** = marked `abstract`, so `new` is not allowed.
7. **Abstract method** = a name and a semicolon, no body.
8. **One is enough** = one abstract method makes the class abstract.
9. **super()** = it calls the parent constructor.
10. **super.member** = it reaches a hidden parent field or method.

### Syntax
```java
abstract class ClassName { abstract returnType methodName(parameters); }
```

### Example
```java
abstract class Animal { abstract void sound(); }
class Dog extends Animal { void sound() { System.out.println("bark"); } }
Animal ref = new Dog();
ref.sound();      // dispatch calls the Dog version
```

### Exam tip
Write the four terms as four headings, one line each. 10 marks in 8 minutes.

---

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

## Q.6a Interface reference, variables, nested interface, multiple inheritance definitions

*Three terms.*

### Definition
An interface reference can point to any object of a class that implements it. The reference type decides which methods you may call.
Like a remote that works with any TV.

### Remember
**R-V-N-M** = Reference, Variables, Nested, Many parents.

### Points
1. **Reference** = `Printable p = new Demo();` works with `implements`.
2. **Limited view** = only interface methods can be called through `p`.
3. **Real body** = the call still reaches the object version.
4. **Variables** = interface variables are `public static final` and cannot change.
5. **Value needed** = the variable must get a value there.
6. **Use** = write `InterfaceName.CONSTANT` or use it through the class.
7. **Nested** = a nested interface sits inside a class or an interface.
8. **Naming** = it is used as `Outer.Inner` and is static by default.
9. **Many parents** = `class C implements A, B` gives many parent types.
10. **Extends** = `interface C extends A, B` also works.

### Syntax
```java
interface BothName extends FirstName, SecondName { }
```

### Example
```java
interface Printable { int COPIES = 2; void print(); }
interface Showable { void show(); }
class Both implements Printable, Showable {
    public void print() { } public void show() { }
}
Printable p = new Both(); p.print();
```

### Exam tip
Write the four terms as four short blocks, then the example. 8 marks in 8 minutes.

---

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

*Two methods.*

### Definition
`Resizable` names two methods, `resizeWidth` and `resizeHeight`. `Rectangle` implements both.
Like a photo you can stretch sideways or up and down.

### Remember
**T-B-C-R** = Two methods, Both written, Constructor, Reference.

### Points
1. **Two methods** = both abstract methods must be written.
2. **Private fields** = `Rectangle` keeps `width` and `height` private.
3. **Constructor** = it sets the first values, 10 and 5.
4. **resizeWidth** = it changes only the width.
5. **resizeHeight** = it changes only the height.
6. **show()** = it prints width, height and area.
7. **Not in interface** = `show()` belongs to `Rectangle` only.
8. **Reference** = `Resizable ref = r;` uses the interface as the type.
9. **Two calls** = both resize calls go through that reference.
10. **Area** = `width * height`, so 50 becomes 160.

### Syntax
```java
interface InterfaceName { void methodOne(int value); void methodTwo(int value); }
```

### Example
```java
interface Resizable { void resizeWidth(int w); void resizeHeight(int h); }
class Rectangle implements Resizable {
    private int width = 10, height = 5;
    public void resizeWidth(int w) { this.width = w; }
    public void resizeHeight(int h) { this.height = h; }
}
```

### Exam tip
Write the two method names first, then the Rectangle class. 6 marks in 6 minutes.

---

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

## Q.7c Create package mypack, import it and use its class

*mypack.*

### Definition
`mypack` is the package name and `Student` is the public class inside it. `import mypack.Student;` brings that class into another file.
Like a labelled library shelf: you put the book there and borrow it by name.

### Remember
**P-F-P-I** = Package line, Folder, Public class, Import.

### Points
1. **Package line** = `Student.java` starts with `package mypack;`.
2. **Folder** = the file sits in a folder named `mypack`.
3. **public class** = `Student` is public, so other packages can use it.
4. **private fields** = `usn` and `name` stay hidden.
5. **Constructor** = it sets both fields.
6. **display()** = it is public and prints the data.
7. **User file** = `UseMyPack.java` sits in the parent folder.
8. **Import** = `import mypack.Student;` brings that one class.
9. **Reuse** = two objects show the class is reused.
10. **Compile** = `javac -d . mypack/Student.java` runs first.

### Syntax
```java
package packName; public class ClassName { private dataType variableName; }
```

### Example
```java
package mypack;
public class Student {
    private int usn;
    public Student(int usn) { this.usn = usn; }
    public void display() { System.out.println(usn); }
}
```

### Exam tip
Write the package line and the folder name first. 6 marks in 6 minutes.

---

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

*Package terms.*

### Definition
A package groups related classes under one name and one folder. Access protection decides who can see each member.
Like a school bag with a separate pocket for each subject.

### Remember
**G-A-I-C** = Grouping, Access levels, Import, Class path.

### Points
1. **Package line** = `package name;` acts as a family name.
2. **Clash free** = it stops two classes with one name.
3. **Organised** = related classes sit together in one folder.
4. **Four levels** = private, default, protected and public.
5. **private** = class only, and default is package only.
6. **protected** = it adds child classes, and public is everywhere.
7. **Star import** = `import pack.*;` brings all classes of a package.
8. **Single import** = `import pack.Class;` brings just one class.
9. **Full name** = `java.util.Scanner` needs no import.
10. **Class path** = it lists the folders where packages are found.

### Syntax
```java
package packName; import packName.ClassName;
```

### Example
```java
package mypack;
import java.util.Scanner;
class Demo {
    private int a = 1;
    int b = 2; protected int c = 3; public int d = 4;
}
```

### Exam tip
Write the package line and the four access levels first. 8 marks in 7 minutes.

---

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
