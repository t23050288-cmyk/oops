# Module 3 — Inheritance, Packages and Interfaces
## Paper: JuneJuly2024

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Explain the role/importance of super keyword (two uses)

### Definition
`super` is a reference to the parent class part of the current object. It has two main uses. First, it calls the superclass constructor. Second, it accesses a superclass member that the subclass has hidden or overridden.

### Points
1. Use one: `super()` or `super(args)` calls the parent constructor.
2. Use two: `super.member` reaches a parent field or parent method.
3. `super()` must be the very first statement in the child constructor.
4. If it is not written, Java inserts `super()` automatically.
5. `super()` and `this()` cannot be used in the same constructor, since both must be first.
6. If the parent has only a parameterised constructor, `super(args)` becomes compulsory.
7. `super.field` is needed when the child declares a field with the same name.
8. `super.method()` is needed when the child overrides but still wants the parent work.
9. `super` cannot be used in a static context, and it cannot skip a level.
10. It keeps parent code reusable and avoids copying the same logic.

In the program both classes have `maxSpeed`. `super.maxSpeed` is the only way to read 200 from the Car object, and `super.start()` runs the parent version first.

### Syntax
```java
class Parent {
    dataType field = value;
    Parent() { }
    void show() { }
}

class Child extends Parent {
    dataType field = value;

    Child() { super(); }

    void show() {
        super.show();
        dataType x = super.field;
    }
}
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
`super` calls the parent constructor and reaches hidden or overridden parent members, and both uses keep parent code reusable.

---

---

## Q.5b Explain method overriding with syntax

### Definition
Method overriding means a subclass provides its own version of a method already defined in its superclass. The name, parameter list and return type must match. The version that runs depends on the object, so it is run time polymorphism.

### Points
1. The method name and the parameter list must be exactly the same.
2. The return type must be the same, or a subtype of the parent return type.
3. It can happen only between two classes with an IS-A relation.
4. The child cannot reduce visibility, so `public` cannot become `protected`.
5. `final`, `static` and `private` methods cannot be overridden.
6. `@Override` is optional, but it catches spelling mistakes at compile time.
7. The child can call the parent version using `super.method()`.
8. The child cannot throw a broader checked exception than the parent method.
9. Constructors are not overridden, because they are not inherited.
10. Overriding gives run time polymorphism, so one reference type behaves differently.

### Syntax
```java
class Parent {
    returnType methodName(dataType a) { }
}

class Child extends Parent {
    @Override
    returnType methodName(dataType a) { }
}

Parent ref = new Child();
ref.methodName(value);     // child version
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
Overriding replaces a parent method body in the child, and the object created decides which body runs.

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

## Q.6a Explain the order of constructor execution in a multilevel class hierarchy

### Definition
When an object of the lowest class is created, constructors run from the top of the hierarchy down to the bottom. The parent constructor finishes first, then the child constructor. So in an A, B, C hierarchy the order is A, then B, then C.

### Points
1. The reason is that the parent part of the object must be ready before the child part is built.
2. `super()` inside the child constructor runs the parent constructor first.
3. That parent constructor again calls its own parent, so the chain moves upward.
4. Execution then returns downward and finishes the child constructor bodies.
5. In a three level chain the visible order is A, then B, then C.
6. If no `super()` is written, the compiler inserts a no argument `super()`.
7. If the parent has no no argument constructor, the code will not compile without `super(args)`.
8. Field initialisers of a class run after its `super()` call and before its own constructor body.
9. Only one object is created in memory, and all the parts belong to it.
10. In the program C calls `super()`, that is B, which calls `super("called from B")`, that is A(String).

### Syntax
```java
class A { A() { } }

class B extends A {
    B() { super(); }
}

class C extends B {
    C() { super(); }
}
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
Constructors always execute top to bottom, parent first and child last, so the superclass part is ready before the subclass part.

---

---

## Q.6b Explain dynamic method dispatch with an example

### Definition
Dynamic method dispatch is the mechanism by which a call to an overridden method is resolved at run time. The reference is of the superclass and the object is of a subclass. The JVM runs the version of the actual object. This is how Java does run time polymorphism.

### Points
1. It needs a superclass reference and a subclass object, like `Shape s = new Circle()`.
2. It needs at least one overridden method, else the parent version always runs.
3. The compiler checks only that the method exists in the reference type.
4. The JVM checks the real object type at run time and calls that version.
5. This is called late binding or dynamic binding.
6. A superclass array can hold objects of many subclasses, like `Shape[] shapes`.
7. One loop over that array calls different behaviours without any `if` check.
8. Fields are not dispatched, only instance methods are.
9. `static` methods are chosen at compile time, so they are not dispatched.
10. Abstract methods work only because of dispatch, since the call goes through a parent reference.

The program keeps a `Shape[]` array with a plain Shape, a Circle, a Rectangle and a Triangle. The single statement `s.draw()` prints four different lines, and the loop never knows the real class.

### Syntax
```java
class Parent {
    void show() { }
}

class ChildOne extends Parent {
    @Override void show() { }
}

Parent ref;
ref = new ChildOne();
ref.show();       // ChildOne version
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
Dynamic method dispatch chooses the overridden method from the real object at run time, which gives one reference type many behaviours.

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

## Q.7a Explain four categories of visibility for class members based on packages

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
