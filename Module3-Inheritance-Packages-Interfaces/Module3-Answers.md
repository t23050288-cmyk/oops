# JAVA Module 3 College IMP Questions (with Answers)

> Same 25 questions, same order.
> Each answer has a definition, points, syntax, a small example, and the program output.
> The programs are in `module3/programs/Q<n>/`, and the output blocks match them.
> Every paper reference stays under its question.

---

## Q1. Define inheritance. List and explain different types of inheritance in Java [Dec2024-Jan2025 Q.5a; Dec2023-Jan2024 Q.6b; JuneJuly2025 Q.5a]

**Inheritance**.

### Definition
Think of inheritance as a family tree. The son gets the father's house and name for free. In Java the child class (the taker) gets the parent fields and methods. The parent is the superclass (giver) and the child is the subclass (taker). The `extends` word makes that link.

### Points
1. `extends` sits in the child class line.
2. Shared code is written once, inside the parent class.
3. The child gets every parent member that is not private.
4. Private parent members stay hidden inside the child.
5. Constructors (setup methods) are not inherited, but run first.
6. Single: one parent and one child, one straight link.
7. Multilevel: A to B to C, a chain of three.
8. Hierarchical: one parent with many children below it.
9. Many parents: only interfaces (job lists) allow that.
10. Hybrid: a mix of the types written above.

### Syntax
```java
class SubClassName extends SuperClassName { }
```

**Example**.
```java
class Animal { void eat() { } }
class Dog extends Animal { void bark() { } }     // one parent
class Puppy extends Dog { void weep() { } }      // a chain
class Cat extends Animal { void meow() { } }     // many children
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
The child reuses the parent code.

---

## Q2. Write a program to illustrate single level inheritance [Dec2025-Jan2026 Q.6a; ModelSet1 Q.6a]

**Single level**.

### Definition
Imagine one father and one son. The son gets all that the father has, then adds a little of his own. In Java one child class extends one parent class.

### Points
1. Only two classes take part, one parent and one child.
2. The child calls the parent methods with no extra work.
3. The child also keeps its own fields, like `brand`.
4. The parent constructor runs first when the child is born.
5. A child object also counts as a parent object.
6. A parent reference can hold a child object.
7. Then only parent members are seen through that reference.
8. There is no chain here, just one step up.
9. Use it when two classes are general and special.

### Syntax
```java
class ChildClassName extends ParentClassName { }
```

**Example**.
```java
class Vehicle { int speed = 60; void show() { } }
class Car extends Vehicle { String brand = "Toyota"; }
Car c = new Car();
c.show();                      // parent method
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
Think of a family with grandfather, father and son. The son gets habits from both the father and the grandfather. In Java C extends B and B extends A, so C gets both.

### Points
1. Three or more classes form one straight chain.
2. The chain reads `C extends B` and `B extends A`.
3. The last class gets members from every class above.
4. Constructors run from the top parent down to the child.
5. `super(args)` (the parent call) passes values up one level.
6. Each level can add its own fields, like `usn`.
7. Each level can add its own methods, like `showStudent()`.
8. A method can be overridden (rewritten) at any level.
9. Java sets no limit, but long chains are hard to read.
10. Keep chains short, so the code stays clear.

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
The last class gets every level.

---

## Q4. Explain the use of super with example, and dynamic method dispatch [Dec2023-Jan2024 Q.5a]

**super**.

### Definition
Think of `super` as the door to your father's room. You knock and use what is inside. In Java it reaches the parent part of the same object.

### Points
1. `super()` calls the parent constructor with no arguments.
2. `super(args)` calls the parent constructor that takes values.
3. `super.field` reads a parent field hidden by the child.
4. `super.method()` runs the parent copy of an overridden method.
5. `super()` must be the first line of the child constructor.
6. If you forget it, the compiler adds `super()`.
7. `super` cannot be used inside a static method.
8. Dispatch (the object picks the method) needs a parent reference.
9. That reference can hold a child object of any class.
10. Dispatch works for methods, not for fields.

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
Mobile ref = new Samsung();   // the real object is Samsung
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

## Q6. Explain the order of constructor execution in a multilevel class hierarchy [JuneJuly2024 Q.6a]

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

## Q7. Explain method overriding with syntax [JuneJuly2024 Q.5b; ModelSet1 Q.5c; BCS306A11 Q.6c]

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

## Q8. Explain method overriding and how to prevent it [JuneJuly2025 Q.6a]

**final**.

### Definition
Think of a fixed recipe on a hotel wall. Any cook may read it, but nobody may change it. In Java a `final` method can be inherited and called. But the child cannot write it again.

### Points
1. Overriding needs the same name and the same parameters.
2. It also needs a parent child link between the classes.
3. The real object decides at run time, not the reference.
4. `@Override` lets the compiler check the signature for you.
5. To block it, mark the parent method as `final`.
6. A child that tries anyway gets a compile error.
7. A `final` method is inherited, but it cannot be replaced.
8. `private` methods are hidden, so they cannot be overridden.
9. `static` methods are hidden too, not overridden.
10. A `final` class cannot be extended at all.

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
Think of the word bank, which means a river side and also a money shop. The meaning changes with the sentence. In Java, overloading (same name, different inputs) is picked by the compiler. Overriding (child writes it again) is picked at run time.

### Points
1. Overloading stays in one class, overriding needs two.
2. In overloading the inputs differ, in overriding they match.
3. Overloading may change the return type, overriding may not.
4. The compiler picks the overload from the argument types.
5. The JVM (the Java machine) picks the override at run time.
6. Overloading is early binding, overriding is late binding.
7. `static` methods can be overloaded, but not overridden.
8. Overloading needs no inheritance, overriding needs it.
9. Overloading is compile time polymorphism, overriding is run time.
10. Read the call to know which rule applies.

### Syntax
```java
returnType methodName(int a, int b) { }   // overload: inputs differ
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

## Q11. Explain dynamic method dispatch with an example [JuneJuly2024 Q.6b; Dec2025-Jan2026 Q.5c; BCS306A11 Q.5b]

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

## Q12. Define overriding, dynamic method dispatch, abstract class and uses of super [JuneJuly2025-Makeup Q.5a]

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

## Q13. Explain abstract class and abstract method with example [ModelSet1 Q.6c]

**Abstract**.

### Definition
Think of a house plan with one room left blank. The plan cannot be used until someone fills that room. In Java an abstract class (a half finished class) cannot be created with `new`.

### Points
1. `abstract` is written on the class and on the method.
2. An abstract method ends with a semicolon, not braces.
3. `new Shape()` fails when `Shape` is abstract.
4. The class can still have a constructor, used by `super()`.
5. It can have normal methods with full bodies.
6. It can hold fields, static members and even `main`.
7. One abstract method makes the whole class abstract.
8. The child must write every abstract method.
9. An abstract class cannot be `final`.
10. Use it when shared code and forced work live together.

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

## Q15. Analyze an interface in Java and list out its scope, illustrate [Dec2024-Jan2025 Q.6a]

**Interface**.

### Definition
Think of a job list stuck on a shop wall. It says what must be done, not who does it. In Java an interface (a list of jobs) holds method names and constants. Each class then fills in the work.

### Points
1. An interface is a promise list, so it holds method names.
2. Allowed members are constants, abstract, default, static and private methods.
3. Every variable is `public static final`, so it needs a value.
4. Every plain method is `public abstract` by default.
5. There are no object fields and no constructors.
6. A class uses `implements` and writes every abstract method.
7. One class can implement many interfaces.
8. One interface can extend many interfaces.
9. `default` methods have bodies, so old classes need no change.
10. Use it for one promise across classes that are not related.

The question paper says "speed of an interface". It means the scope (the reach) of an interface.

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
One promise, many classes.

---

## Q16. What is an interface? Give general form and implementation example [BCS306A11 Q.6a; JuneJuly2025-Makeup Q.6b; JuneJuly2025 Q.6b]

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

## Q17. Interface reference, variables, nested interface, multiple inheritance definitions [JuneJuly2025-Makeup Q.6a]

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

## Q18. Define interface. Explain nested interface with program [Dec2025-Jan2026 Q.5b; BCS306A11 Q.6b]

**Nested**.

### Definition
Think of a drawer inside a cupboard. You reach it by naming both, cupboard first. In Java a nested interface (an interface inside another type) is used as `Outer.Inner`.

### Points
1. The interface says what to do, the class decides how.
2. A nested interface sits inside the body of another type.
3. It is named with the outer name, like `Test.Yes`.
4. It is static by default, so no outer object is needed.
5. Inside a class it can be `public`, `protected` or `private`.
6. It keeps related promises in one place.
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
Inner promises stay grouped.

---

## Q19. Illustrate multiple inheritance through interfaces [ModelSet1 Q.5b]

**Multiple**.

### Definition
Think of a child who learns cooking from mother and driving from father. The child gets both skills, with no clash. In Java one class can take many interfaces (job lists), but only one parent class.

### Points
1. `class C implements A, B` takes two promises at once.
2. Interfaces have no object fields, so no data clashes.
3. If both name the same method, one public method satisfies both.
4. The same constant name in both needs the full name.
5. An interface can extend several interfaces with `extends`.
6. The class must write every abstract method of every interface.
7. One object can be seen through either interface type.
8. Two clashing `default` methods must be overridden by the class.
9. This gives many parent types, not many parent bodies.
10. It avoids the diamond problem (two copies of one parent).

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
Many promises, no diamond problem.

---

## Q20. Resizable interface with resize(int radius) implemented by Circle [Dec2023-Jan2024 Q.5b]

**Resizable**.

### Definition
Think of a balloon you can blow up or let down. One word, resize, changes its size. In Java the interface `Resizable` names the job, and `Circle` writes the work.

### Points
1. `Resizable` names `void resize(int radius);` with no body.
2. `Circle` implements `Resizable`, so it must write that method.
3. The method must be `public`, because the interface method is public.
4. `Circle` keeps `radius` private, so the data is safe.
5. The old radius prints first, then the field changes.
6. `area()` belongs to `Circle` only, not to the interface.
7. `Resizable r = c;` points the interface to a `Circle`.
8. Through `r` only `resize()` can be called.
9. `r.resize(8)` runs the `Circle` version at run time.
10. The same object shows the new area after the resize.

Before resize the area is 78.5. After it is 200.96.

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
The interface fixes the method name.

---

## Q21. Resizable interface with resizeWidth/resizeHeight implemented by Rectangle [JuneJuly2024 Q.6c; JuneJuly2025-Makeup Q.6c]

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

## Q22. Explain four categories of visibility for class members based on packages [JuneJuly2024 Q.7a; JuneJuly2025 Q.8b(ii); JuneJuly2025-Makeup Q.7b]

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

## Q23. Explain mechanism to create and import a package with code [JuneJuly2025 Q.7a; ModelSet1 Q.7a; BCS306A11 Q.7a; Dec2025-Jan2026 Q.7a and Q.8a; ModelSet1 Q.8a]

**Packages**.

### Definition
Think of a courier parcel with a full address on it. The address tells the system where the parcel lives. In Java the `package` line (a folder name) sits first. Then `import` brings a class from that folder.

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

## Q25. Define package, access protection, importing, and related terms [JuneJuly2025-Makeup Q.7a]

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
