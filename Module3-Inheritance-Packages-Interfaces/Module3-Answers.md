# JAVA Module 3 College IMP Questions (with Answers)

> Same 25 questions, same order.
> Each answer has a definition, points, syntax, a small example, and the program output.
> The programs are in `module3/programs/Q<n>/`, and the output blocks match them.
> Every paper reference stays under its question.

---

## Q1. Define inheritance. List and explain different types of inheritance in Java [Dec2024-Jan2025 Q.5a; Dec2023-Jan2024 Q.6b; JuneJuly2025 Q.5a]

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

## Q2. Write a program to illustrate single level inheritance [Dec2025-Jan2026 Q.6a; ModelSet1 Q.6a]

**Single level**.

### Definition
Single level inheritance has one superclass and one subclass. The subclass uses `extends` and gets the parent members. It is the simplest form of inheritance in Java.

### Points
1. Only two classes take part, one parent and one child.
2. The child calls inherited methods directly, like `c.showSpeed()`.
3. The child also keeps its own fields, like `brand`.
4. The parent constructor runs first when a child is created.
5. A child object is also a parent object for `instanceof`.
6. A parent reference can hold a child object.
7. Then only the parent members are visible through it.
8. There is no chain here, just one level up.
9. Use it when two classes have a general and special link.

### Syntax
```java
class ChildClassName extends ParentClassName { }
```

**Example**.
```java
class Vehicle { int speed = 60; void show() { } }
class Car extends Vehicle { String brand = "Toyota"; }
Car c = new Car();
c.show();                      // inherited method
System.out.println(c.brand);   // own field
```

### Program
Program: `programs/Q2/SingleInheritance.java`

### Output
```
Vehicle speed = 60 km/h
Brand = Toyota
Inherited speed = 60
Car IS-A Vehicle = true
```

### Conclusion
One child reuses one parent.

---

## Q3. Write a program to illustrate multilevel inheritance with three levels [Dec2025-Jan2026 Q.5a; ModelSet1 Q.5a]

**Multilevel**.

### Definition
Multilevel inheritance is a chain of three or more classes. B extends A, and C extends B. So C gets the members of both A and B.

### Points
1. Three or more classes form a chain, like Person and Student.
2. The chain reads `C extends B` and `B extends A`.
3. The last class gets members of every class above it.
4. Constructors run from the top parent down to the last child.
5. `super(args)` passes values up the chain, one level at a time.
6. Each level can add its own fields, like `usn`.
7. Each level can add its own methods, like `showStudent()`.
8. A method can be overridden at any level of the chain.
9. Java sets no limit, but deep chains are hard to read.
10. Keep chains short, so the code stays easy to follow.

### Syntax
```java
class MiddleClassName extends TopClassName { }
class LastClassName extends MiddleClassName { }
```

**Example**.
```java
class Person { String name = "Ravi"; }
class Student extends Person { int usn = 101; }
class GraduateStudent extends Student { String subject = "Java"; }
GraduateStudent g = new GraduateStudent();
System.out.println(g.name + " " + g.usn + " " + g.subject);
```

### Program
Program: `programs/Q3/MultilevelInheritance.java`

### Output
```
Name: Ravi, Age: 21
USN: 101
Specialisation: Java
```

### Conclusion
Last class gets every level.

---

## Q4. Explain the use of super with example, and dynamic method dispatch [Dec2023-Jan2024 Q.5a]

**super**.

### Definition
`super` points to the parent part of the current object. It calls the parent constructor and reaches hidden parent members. Dynamic dispatch means the real object decides which method runs.

### Points
1. `super()` calls the parent constructor with no arguments.
2. `super(args)` calls the matching parent constructor with arguments.
3. `super.field` reads a parent field hidden by the child.
4. `super.method()` runs the parent version of an overridden method.
5. `super()` must be the first line of a child constructor.
6. If it is missing, the compiler adds `super()` for you.
7. `super` cannot be used in a static method.
8. In dispatch, a parent reference holds a child object.
9. The `new` object decides the method, not the reference type.
10. Dispatch works for overridden methods, not for fields.

### Syntax
```java
class ChildClassName extends ParentClassName { ChildClassName() { super(); } }
```

**Example**.
```java
class Mobile { void show() { System.out.println("Mobile"); } }
class Samsung extends Mobile {
    void show() { super.show(); System.out.println("Samsung"); }
}
Mobile ref = new Samsung();   // dispatch picks Samsung
ref.show();
```

### Program
Program: `programs/Q4/SuperAndDispatch.java`

### Output
```
Mobile: 9 inch display
Samsung object created
Mobile: 9 inch display
Samsung: 7 inch display
Parent field through super: 9 inch display
Apple: 7.5 inch display
```

### Conclusion
The object picks the method.

---

## Q5. Explain the role/importance of super keyword (two uses) [JuneJuly2024 Q.5a; Dec2025-Jan2026 Q.6b; ModelSet1 Q.6b; BCS306A11 Q.5a]

**super**.

### Definition
`super` refers to the parent class part of the current object. It has two main uses. It calls the superclass constructor, and it reaches a parent member that the child hides.

### Points
1. Use one: `super()` or `super(args)` calls the parent constructor.
2. Use two: `super.member` reaches a parent field or method.
3. `super()` must be the very first statement in the child constructor.
4. If it is not written, Java inserts `super()` automatically.
5. `super()` and `this()` cannot sit in the same constructor.
6. If the parent has only an argument constructor, `super(args)` is compulsory.
7. `super.field` is needed when the child declares the same field name.
8. `super.method()` is needed when the child still wants parent work.
9. `super` cannot be used in a static context.
10. It keeps parent code reusable and avoids copied logic.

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

## Q6. Explain the order of constructor execution in a multilevel class hierarchy [JuneJuly2024 Q.6a]

**Order**.

### Definition
When a low level object is created, constructors run from the top down. The parent constructor finishes before the child constructor starts. In an A, B, C chain the order is A, then B, then C.

### Points
1. The parent part must be ready before the child part.
2. `super()` in the child constructor runs the parent first.
3. That constructor calls its own parent, so the chain moves up.
4. Execution then returns downward and finishes the child bodies.
5. In a three level chain the order is A, B, C.
6. If `super()` is missing, the compiler inserts a no argument one.
7. Without such a parent constructor, the code will not compile.
8. Field initialisers run after `super()` and before the constructor body.
9. Only one object is created, and all parts belong to it.
10. The last constructor to finish is the lowest child.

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

## Q7. Explain method overriding with syntax [JuneJuly2024 Q.5b; ModelSet1 Q.5c; BCS306A11 Q.6c]

**Overriding**.

### Definition
Overriding means a child class writes its own version of a parent method. The name, parameters and return type must match the parent method. The real object decides which body runs, so this is run time polymorphism.

### Points
1. The method name and the parameter list must be the same.
2. The return type must match, or be a subtype.
3. It needs two classes with an IS-A (parent child) relation.
4. The child cannot reduce visibility, so `public` stays `public`.
5. `final`, `static` and `private` methods cannot be overridden.
6. `@Override` is optional, but it catches spelling mistakes.
7. The child can still call the parent version with `super.method()`.
8. The child cannot throw a wider checked exception than the parent.
9. Constructors are not overridden, because they are not inherited.
10. It gives run time polymorphism, so one call has many forms.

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
Child body replaces parent body.

---

## Q8. Explain method overriding and how to prevent it [JuneJuly2025 Q.6a]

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

## Q9. Differentiate method overloading and method overriding [Dec2023-Jan2024 Q.6a; Dec2024-Jan2025 Q.5b; Dec2025-Jan2026 Q.6c]

**Overloading and overriding**.

### Definition
Overloading means one class has many methods with the same name. Their parameter lists differ, so the compiler picks one. Overriding means a child class redefines a parent method with the same signature.

### Points
1. Overloading stays in one class, overriding needs two classes.
2. In overloading the parameters differ, in overriding they match.
3. Overloading may change the return type, overriding may not.
4. The compiler resolves overloading from the argument types.
5. The JVM resolves overriding from the real object type.
6. Overloading is early binding, overriding is late binding.
7. `static` methods can be overloaded but cannot be overridden.
8. Overloading needs no inheritance, overriding needs it.
9. Overloading gives compile time polymorphism, overriding gives run time polymorphism.
10. Read the call site to know which rule applies.

### Syntax
```java
returnType methodName(int a, int b) { }   // overload: parameters differ
```

**Example**.
```java
class Calc {
    int add(int a, int b) { return a + b; }            // overload
    double add(double a, double b) { return a + b; }   // overload
}
class Shape { double area() { return 0; } }
class Circle extends Shape { double area() { return 3.14; } }   // override
```

### Program
Program: `programs/Q9/OverloadOverride.java`

### Output
```
add(2,3)       = 5
add(2.5,3.5)   = 6.0
add(1,2,3)     = 6
Circle area    = 12.56
Square area    = 9.0
```

### Conclusion
Same name, different rules.

---

## Q10. Explain the use of final with inheritance [BCS306A11 Q.5c; JuneJuly2025-Makeup Q.5b; Dec2024-Jan2025 Q.6b]

**final**.

### Definition
`final` means the thing cannot be changed after it is set. In inheritance it protects a variable, a method or a class. Each use blocks one kind of change.

### Points
1. A final variable cannot be reassigned after the first value.
2. A final method cannot be overridden, but it can be inherited.
3. A final class cannot be extended by any class.
4. A blank final is set once inside the constructor.
5. `static final` is the normal way to write a constant.
6. Constant names are written in capital letters by convention.
7. A final parameter cannot be reassigned inside the method.
8. A final reference cannot point to a new object.
9. The object data behind a final reference can still change.
10. `final` and `abstract` cannot be used on the same method.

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

## Q11. Explain dynamic method dispatch with an example [JuneJuly2024 Q.6b; Dec2025-Jan2026 Q.5c; BCS306A11 Q.5b]

**Dispatch**.

### Definition
Dynamic method dispatch picks an overridden method at run time. The reference is the parent type, but the object is a child. The JVM runs the version of the real object.

### Points
1. It needs a parent reference and a child object.
2. It needs at least one overridden method.
3. The compiler checks only the reference type.
4. The JVM checks the object type at run time.
5. This is also called late binding.
6. A parent array can hold objects of many children.
7. One loop then calls different behaviours with no `if`.
8. Fields are not dispatched, only instance methods are.
9. `static` methods are picked at compile time, so no dispatch.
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

## Q12. Define overriding, dynamic method dispatch, abstract class and uses of super [JuneJuly2025-Makeup Q.5a]

**Four terms**.

### Definition
This question asks for four definitions, so each one is short here. The four terms are overriding, dispatch, abstract class and `super`. They work together in one parent and child pair.

### Points
1. Overriding: a child rewrites a parent method with the same signature.
2. Overriding keeps the return type same or narrower.
3. Overriding cannot reduce visibility, and cannot touch final methods.
4. Dispatch: a parent reference holds a child object.
5. Dispatch calls the method of the real object at run time.
6. Abstract class: declared with `abstract`, and `new` is not allowed.
7. Abstract method: no body, just a declaration and a semicolon.
8. A class with one abstract method must be abstract.
9. `super()` calls the parent constructor, and `super.member` reaches parent code.
10. All four work together in one parent and child pair.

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

## Q13. Explain abstract class and abstract method with example [ModelSet1 Q.6c]

**Abstract**.

### Definition
An abstract class is declared with `abstract` and cannot be created with `new`. It may hold abstract methods, which have no body. A child must implement them, or it must also be abstract.

### Points
1. `abstract` is used on the class and on the method.
2. An abstract method ends with a semicolon and no braces.
3. `new Shape()` is an error for an abstract class.
4. The class can still have a constructor, used by `super()`.
5. It can have normal methods with full bodies.
6. It can hold fields, static members and even `main`.
7. One abstract method makes the whole class abstract.
8. The child must implement every abstract method.
9. An abstract class cannot be `final`.
10. It fits when common code and forced work live together.

### Syntax
```java
abstract class ClassName { abstract returnType methodName(parameters); }
```

**Example**.
```java
abstract class Shape { abstract double area(); }
class Circle extends Shape {
    double area() { return 3.14 * 2 * 2; }
}
Shape s = new Circle();
System.out.println(s.area());
```

### Program
Program: `programs/Q13/AbstractDemo.java`

### Output
```
Area = 28.27
Area = 20.00
```

### Conclusion
Children must fill the gaps.

---

## Q14. SHAPE / CIRCLE / TRIANGLE / SQUARE program using inheritance and polymorphism [Dec2023-Jan2024 Q.6c; JuneJuly2024 Q.5c; JuneJuly2025 Q.5b; JuneJuly2025-Makeup Q.5c]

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

## Q15. Analyze an interface in Java and list out its scope, illustrate [Dec2024-Jan2025 Q.6a]

**Interface**.

### Definition
An interface is a reference type that holds method declarations and constants. It says what a class must do, not how. A class implements it and writes the bodies.

### Points
1. An interface is a contract, so it lists method signatures.
2. Allowed members are constants, abstract, default, static and private methods.
3. Every variable is `public static final`, so it needs a value.
4. Every abstract method is `public abstract` by default.
5. There are no instance fields and no constructors.
6. A class uses `implements` and writes every abstract method.
7. One class can implement many interfaces.
8. One interface can extend many interfaces.
9. `default` methods have bodies, so old classes need no change.
10. Use it for a common contract across unrelated classes.

The scan says "speed of an interface", but it means the scope of an interface.

### Syntax
```java
interface InterfaceName { dataType CONSTANT = value; returnType methodName(parameters); }
```

**Example**.
```java
interface Shape { double PI = 3.14159; double area(); }
class Circle implements Shape {
    public double area() { return PI * 2 * 2; }
}
Shape s = new Circle();
System.out.println(s.area());
```

### Program
Program: `programs/Q15/InterfaceImportance.java`

### Output
```
Area = 153.94, Perimeter = 43.98
Area = 24.00, Perimeter = 20.00
PI from interface = 3.14159
```

### Conclusion
One contract, many classes.

---

## Q16. What is an interface? Give general form and implementation example [BCS306A11 Q.6a; JuneJuly2025-Makeup Q.6b; JuneJuly2025 Q.6b]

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

## Q17. Interface reference, variables, nested interface, multiple inheritance definitions [JuneJuly2025-Makeup Q.6a]

**Three terms**.

### Definition
An interface reference is a variable of the interface type. It can point to any object of an implementing class. A nested interface sits inside another type, and multiple inheritance uses many interfaces.

### Points
1. `Printable p = new Demo();` works when `Demo implements Printable`.
2. Through the reference only interface methods can be called.
3. The call still reaches the object, so its version runs.
4. Interface variables are `public static final`, so they cannot change.
5. The variable must get a value where it is declared.
6. It is used as `InterfaceName.CONSTANT`, or through the class.
7. A nested interface is declared inside a class or interface.
8. It is used as `Outer.Inner` and is implicitly static.
9. `class C implements A, B` gives multiple inheritance of type.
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

## Q18. Define interface. Explain nested interface with program [Dec2025-Jan2026 Q.5b; BCS306A11 Q.6b]

**Nested**.

### Definition
An interface is a contract of methods and constants for a class. A nested interface is declared inside another interface or a class. It is used as `Outer.Inner` and is implicitly static.

### Points
1. The interface says what to do, the class decides how.
2. A nested interface sits inside the body of another type.
3. It is named with the outer name, like `Test.Yes`.
4. It is implicitly static, so no outer object is needed.
5. Inside a class it can be `public`, `protected` or `private`.
6. It groups related contracts in one place.
7. It avoids name clashes between classes.
8. The class writes `implements Outer.Inner` and gives public bodies.
9. The reference type must also be `Outer.Inner`.
10. Java uses this, for example `Map.Entry` inside `Map`.

### Syntax
```java
class OuterClassName { interface InnerName { void methodName(); } }
```

**Example**.
```java
class Outer {
    interface Inner { void show(); }
}
class Impl implements Outer.Inner { public void show() { } }
Outer.Inner ref = new Impl(); ref.show();
```

### Program
Program: `programs/Q18/NestedInterface.java`

### Output
```
show() of Test.Yes
outerShow() of Outer
innerShow() of Outer.Inner
```

### Conclusion
Inner contracts stay grouped.

---

## Q19. Illustrate multiple inheritance through interfaces [ModelSet1 Q.5b]

**Multiple**.

### Definition
Multiple inheritance means one class gets features from many parents. Java blocks it for classes, because of the diamond problem (two parent copies). Interfaces allow it, because they carry no instance data.

### Points
1. `class C implements A, B` takes two contracts at once.
2. Interfaces have no instance fields, so no data clashes.
3. If both declare the same method, one public method satisfies both.
4. The same constant name in both needs the qualified name.
5. An interface can extend several interfaces with `extends`.
6. The class must write every abstract method of every interface.
7. One object can be seen through either interface type.
8. Two clashing `default` methods must be overridden by the class.
9. This is multiple inheritance of type, not of code.
10. It avoids the diamond problem and still allows many roles.

### Syntax
```java
class ClassName implements FirstName, SecondName { }
```

**Example**.
```java
interface Father { void habit(); }
interface Mother { void cooking(); }
class Child implements Father, Mother {
    public void habit() { } public void cooking() { }
}
Father f = new Child(); f.habit();
```

### Program
Program: `programs/Q19/MultipleInheritance.java`

### Output
```
Child follows father's habits
Child learns mother's cooking
Child follows father's habits
m1() implemented
m2() implemented
```

### Conclusion
Many contracts, no diamond problem.

---

## Q20. Resizable interface with resize(int radius) implemented by Circle [Dec2023-Jan2024 Q.5b]

**Resizable**.

### Definition
The interface `Resizable` has one method, `resize(int radius)`. `Circle` implements it and changes its own radius. An interface reference then calls the method.

### Points
1. `Resizable` declares `void resize(int radius);` with no body.
2. `Circle` implements `Resizable`, so it must write that method.
3. The method must be `public`, because the interface method is public.
4. `Circle` keeps `radius` private, so the data is safe.
5. The old radius prints first, then the field changes.
6. `area()` belongs to `Circle` only, not to the interface.
7. `Resizable r = c;` points the interface to a `Circle`.
8. Through `r` only `resize()` can be called.
9. `r.resize(8)` runs the `Circle` version at run time.
10. The same object shows the new area after the resize.

Before resize the area is 78.5, and after it is 200.96.

### Syntax
```java
interface InterfaceName { void methodName(int value); }
```

**Example**.
```java
interface Resizable { void resize(int radius); }
class Circle implements Resizable {
    private int radius = 5;
    public void resize(int radius) { this.radius = radius; }
}
Resizable r = new Circle(); r.resize(8);
```

### Program
Program: `programs/Q20/ResizableCircle.java`

### Output
```
Area before resize = 78.5
Old radius = 5
New radius = 8
Area after resize  = 200.96
```

### Conclusion
Interface fixes the method name.

---

## Q21. Resizable interface with resizeWidth/resizeHeight implemented by Rectangle [JuneJuly2024 Q.6c; JuneJuly2025-Makeup Q.6c]

**Two methods**.

### Definition
Here `Resizable` declares `resizeWidth(int width)` and `resizeHeight(int height)`. `Rectangle` implements both and changes its own width and height. This shows that an interface can hold many methods.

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

## Q22. Explain four categories of visibility for class members based on packages [JuneJuly2024 Q.7a; JuneJuly2025 Q.8b(ii); JuneJuly2025-Makeup Q.7b]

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

## Q23. Explain mechanism to create and import a package with code [JuneJuly2025 Q.7a; ModelSet1 Q.7a; BCS306A11 Q.7a; Dec2025-Jan2026 Q.7a and Q.8a; ModelSet1 Q.8a]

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

## Q24. Create package mypack, import it and use its class [JuneJuly2025-Makeup Q.7c]

**mypack**.

### Definition
This program creates a package `mypack` with one class, `Student`. Another file imports that class and creates two objects. It shows the full cycle: define, compile, import and use.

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

## Q25. Define package, access protection, importing, and related terms [JuneJuly2025-Makeup Q.7a]

**Package terms**.

### Definition
A package is a named collection of related classes and interfaces. Access protection decides who can see a member. Importing lets a program use another package with a short name.

### Points
1. The `package name;` line acts as a namespace.
2. It avoids name clashes and keeps classes organised.
3. Access protection has four levels, from private to public.
4. `private` is class only, default is package only.
5. `protected` adds subclasses, and `public` is everywhere.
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
