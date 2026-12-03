# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2024

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Explain the role/importance of super keyword (two uses)

**super**.

### Definition
Think of `super` as the elder you ask for help. In Java it points to the parent part of the object. It has two jobs: call the parent constructor, and reach a hidden parent member.

### Points
1. Use one: `super()` calls the parent constructor with no values.
2. Also use one: `super(args)` calls the constructor that takes values.
3. Use two: `super.member` reaches a parent field or method.
4. `super()` must be the first line of the child constructor.
5. If it is not written, Java puts it in for you.
6. `super()` and `this()` cannot sit in one constructor.
7. If the parent has only a value constructor, use `super(args)`.
8. `super.field` is needed when the child repeats the field name.
9. `super.method()` is used when the child still wants parent work.
10. It keeps parent code in one place, so nothing is copied.

### Syntax
```java
class ChildClassName extends ParentClassName { ChildClassName() { super(); } }
```

**Example**.
```java
class Vehicle { int maxSpeed = 200; void start() { System.out.println("Key"); } }
class Car extends Vehicle {
    int maxSpeed = 150;
    void show() { System.out.println(super.maxSpeed); super.start(); }
}
new Car().show();     // prints 200, then Key
```

### Program
Program: `programs/Q5/SuperDemo.java`

### Output
```
Vehicle constructor runs
Car constructor runs
Car maxSpeed    = 150
Vehicle maxSpeed = 200
Vehicle starts with a key
Car starts with a button
```

### Conclusion
Two uses, one keyword.

---

---

## Q.5b Explain method overriding with syntax

**Overriding**.

### Definition
Imagine the father teaches a recipe, and the son cooks it his own way. Same dish name, different taste. In Java the child class writes the same method again with its own body. This is called run time polymorphism (the object picks the method).

### Points
1. The method name and the parameter list must match.
2. The return type must match, or be a smaller type.
3. It needs two classes with a parent child link.
4. The child cannot make the method more private.
5. `final`, `static` and `private` methods cannot be overridden.
6. `@Override` is optional, but it catches spelling mistakes.
7. The child can still call the parent copy with `super.method()`.
8. The child cannot throw a wider checked error than the parent.
9. Constructors are not overridden, because they are not passed down.
10. The real object picks the body, which is run time polymorphism.

### Syntax
```java
class ChildClassName extends ParentClassName { @Override returnType methodName(parameters) { } }
```

**Example**.
```java
class Animal { void sound() { System.out.println("Animal sound"); } }
class Dog extends Animal {
    @Override void sound() { System.out.println("Dog barks"); }
}
new Dog().sound();      // the Dog version runs
```

### Program
Program: `programs/Q7/OverridingDemo.java`

### Output
```
Animal makes a sound
Dog barks
Cat meows
Animal makes a sound
```

### Conclusion
The child body replaces the parent body.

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

## Q.6a Explain the order of constructor execution in a multilevel class hierarchy

**Order**.

### Definition
Think of building a house from the ground up. The base is laid before the first floor. In Java the parent constructor finishes before the child constructor starts. So the order is A, then B, then C.

### Points
1. The parent part must be ready before the child part.
2. `super()` in the child constructor runs the parent first.
3. That parent constructor calls its own parent, so the chain climbs.
4. Then control comes back down and the child bodies finish.
5. In a three level chain the order is A, B, C.
6. If `super()` is missing, Java adds the empty one.
7. If the parent has no empty constructor, the code fails.
8. Field values are set after `super()` and before the body.
9. Only one object is made, and all parts belong to it.
10. The lowest child constructor finishes last.

### Syntax
```java
class ChildClassName extends ParentClassName { ChildClassName() { super(); } }
```

**Example**.
```java
class A { A() { System.out.println("A"); } }
class B extends A { B() { super(); System.out.println("B"); } }
class C extends B { C() { super(); System.out.println("C"); } }
new C();     // prints A, then B, then C
```

### Program
Program: `programs/Q6/ConstructorOrder.java`

### Output
```
Creating object of C
A(String) constructor: called from B
B() constructor
C() constructor
Object of C ready
```

### Conclusion
Parents finish before children.

---

---

## Q.6b Explain dynamic method dispatch with an example

**Dispatch**.

### Definition
Think of a remote with one button. The same button starts a TV, a fan or a light. In Java a parent reference can hold any child object. The real object then picks the method.

### Points
1. It needs a parent reference and a child object.
2. It needs at least one overridden method.
3. The compiler checks only the reference type.
4. The JVM checks the real object at run time.
5. This is also called late binding.
6. A parent array can hold objects of many children.
7. One loop then calls different work, with no `if`.
8. Fields are not dispatched, only instance methods are.
9. `static` methods are fixed at compile time, so no dispatch.
10. Abstract methods work only because of dispatch.

### Syntax
```java
ParentClassName ref = new ChildClassName(); ref.methodName();
```

**Example**.
```java
class Shape { void draw() { System.out.println("shape"); } }
class Circle extends Shape { void draw() { System.out.println("circle"); } }
Shape[] all = { new Shape(), new Circle() };
for (Shape s : all) s.draw();      // shape, then circle
```

### Program
Program: `programs/Q11/DynamicDispatch.java`

### Output
```
Drawing a general shape
Drawing a circle
Drawing a rectangle
Drawing a triangle
```

### Conclusion
One call, many behaviours.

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

## Q.7a Explain four categories of visibility for class members based on packages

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
