# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2024

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Explain the role/importance of super keyword (two uses)

*super.*

### Definition
`super` has two jobs. It calls the parent constructor and it reaches a hidden parent member.
Like asking an elder for help with family matters.

### Remember
**C-M-F-T** = Constructor, Member, First line, This clash.

### Points
1. **Use one** = `super()` calls the empty parent constructor.
2. **Use one with values** = `super(args)` passes values to the parent.
3. **Use two** = `super.member` reaches a parent field or method.
4. **First line** = `super()` must be the first statement.
5. **Auto add** = Java inserts `super()` if you skip it.
6. **this clash** = `super()` and `this()` cannot share one constructor.
7. **Value parent** = a parent with no empty constructor needs `super(args)`.
8. **Hidden field** = `super.field` is needed when the child repeats the name.
9. **Parent work** = `super.method()` keeps the parent steps in the child.
10. **One copy** = parent code sits in one place only.

### Syntax
```java
class ChildClassName extends ParentClassName { ChildClassName() { super(); } }
```

### Example
```java
class Vehicle { int maxSpeed = 200; void start() { System.out.println("Key"); } }
class Car extends Vehicle {
    int maxSpeed = 150;
    void show() { System.out.println(super.maxSpeed); super.start(); }
}
new Car().show();     // prints 200, then Key
```

### Exam tip
Write both uses in the first two lines, then the example. 8 marks in 7 minutes.

---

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

*Overriding.*

### Definition
Overriding means the child writes a parent method again with the same name and parameters. The child body replaces the parent body.
Like a father's recipe cooked the son's own way.

### Remember
**S-P-R-V** = Same name, Parameters, Return type, Visibility.

### Points
1. **Same name** = the method name must match the parent exactly.
2. **Same parameters** = a different list would be overloading instead.
3. **Return type** = it must match, or be a smaller type.
4. **Parent link** = the two classes need an inheritance (IS-A) link.
5. **Visibility** = the child cannot make the method more private.
6. **Blocked** = `final`, `static` and `private` methods cannot be overridden.
7. **@Override** = optional tag that catches spelling mistakes.
8. **Parent copy** = `super.method()` still runs the parent body.
9. **Errors** = the child cannot throw a wider checked error.
10. **Polymorphism** = the real object picks the body at run time.

### Syntax
```java
@Override returnType methodName(sameParameters) { }
```

### Example
```java
class Animal { void sound() { System.out.println("Animal sound"); } }
class Dog extends Animal {
    @Override void sound() { System.out.println("Dog barks"); }
}
new Dog().sound();      // the Dog version runs
```

### Exam tip
Write the five rules in one line each, then the small example. 8 marks in 7 minutes.

---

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

## Q.6a Explain the order of constructor execution in a multilevel class hierarchy

*Constructor order.*

### Definition
A parent constructor always finishes before the child constructor starts. So the order runs from the top class down.
Like building a house: the base is laid before the first floor.

### Remember
**T-D-S-F** = Top first, Down, super, Fields.

### Points
1. **Parent first** = the parent part must be ready before the child.
2. **super()** = the child constructor starts by calling the parent.
3. **Climb up** = that parent call goes to its own parent.
4. **Come down** = control returns and the child bodies finish.
5. **Order** = three level chain runs A, then B, then C.
6. **Auto add** = a missing `super()` is added by the compiler.
7. **No empty parent** = the child must call `super(args)`.
8. **Field order** = fields are set after `super()` and before the body.
9. **One object** = only one object is made, with all its parts.
10. **Last child** = the lowest constructor finishes last.

### Syntax
```java
class ChildClassName extends ParentClassName { ChildClassName() { super(); } }
```

### Example
```java
class A { A() { System.out.println("A"); } }
class B extends A { B() { super(); System.out.println("B"); } }
class C extends B { C() { super(); System.out.println("C"); } }
new C();     // prints A, then B, then C
```

### Exam tip
Write the order A, B, C as a diagram first, then the code. 6 marks in 6 minutes.

---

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

*Dispatch.*

### Definition
Dispatch means the call to an overridden method is decided at run time. Java looks at the real object, not the reference type.
Like one remote button that starts a TV, a fan or a light.

### Remember
**R-O-C-L** = Reference, Override, Compiler check, Late binding.

### Points
1. **Parent reference** = it can hold a child object.
2. **Overridden method** = at least one rewritten method is needed.
3. **Compiler check** = it checks only the reference type.
4. **Run time check** = the JVM (Java machine) checks the real object.
5. **Late binding** = the body joins the call at run time.
6. **One array** = a parent array can hold many child objects.
7. **One loop** = the same call runs different work, with no `if`.
8. **Methods only** = fields are not dispatched, only instance methods.
9. **static** = static methods are fixed early, so no dispatch.
10. **Abstract** = abstract methods work only because of dispatch.

### Syntax
```java
ParentClassName ref = new ChildClassName(); ref.methodName();
```

### Example
```java
class Shape { void draw() { System.out.println("shape"); } }
class Circle extends Shape { void draw() { System.out.println("circle"); } }
Shape[] all = { new Shape(), new Circle() };
for (Shape s : all) s.draw();      // shape, then circle
```

### Exam tip
Write the two lines of dispatch first, then the loop. 8 marks in 7 minutes.

---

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

## Q.7a Explain four categories of visibility for class members based on packages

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
