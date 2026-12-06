# JAVA Module 3 Memorization Notes

> Same 25 questions, same order.
> Every answer has Definition, Remember, Points, Syntax, Example, Exam tip.
> Learn the letters first, then the numbered points, then the small code.

---

## Q1. Define inheritance. List and explain different types of inheritance in Java [Dec2024-Jan2025 Q.5a; Dec2023-Jan2024 Q.6b; JuneJuly2025 Q.5a]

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
## Q2. Write a program to illustrate single level inheritance [Dec2025-Jan2026 Q.6a; ModelSet1 Q.6a]

*Single level.*

### Definition
Single level inheritance has one parent class and one child class. The child takes the parent members and adds its own.
Like one father and one son: the son gets the family name.

### Remember
**T-E-P-O-I** = Two classes, Extends, Parent first, Own fields, IS-A.

### Points
1. **Two classes** = one parent and one child only.
2. **extends** = the single link between them.
3. **Inherited call** = the child uses parent methods directly.
4. **Own members** = the child adds its own fields, like `brand`.
5. **Parent first** = the parent constructor runs before the child.
6. **IS-A** = a child object also counts as a parent.
7. **Parent reference** = it can hold a child object.
8. **Limited view** = that reference shows parent members only.
9. **One step** = there is no chain, just one level up.

### Syntax
```java
class ChildClassName extends ParentClassName { }
```

### Example
```java
class Vehicle { int speed = 60; void show() { } }
class Car extends Vehicle { String brand = "Toyota"; }
Car c = new Car();
c.show();                        // parent method
System.out.println(c.brand);     // own field
```

### Exam tip
Write the two class lines first, then the main lines. 6 marks in 7 minutes.

---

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

*Multilevel.*

### Definition
Multilevel inheritance is a chain of three or more classes. Each class extends the one above it.
Like grandfather, father and son in one family line.

### Remember
**C-T-S-A-O** = Chain, Top down, super, Add members, Override.

### Points
1. **Chain** = three or more classes in one straight line.
2. **Order** = `C extends B` and `B extends A`.
3. **Full reach** = the last class gets every level above.
4. **Top down** = constructors run from the top parent to the child.
5. **super(args)** = the parent call that passes values up one level.
6. **Add fields** = each level adds its own data, like `usn`.
7. **Add methods** = each level adds its own work, like `showStudent()`.
8. **Override** = any level can rewrite a method from above.
9. **Middle role** = the middle class is child and parent at once.
10. **Short chains** = long chains are hard to read, so keep three.

### Syntax
```java
class LastClassName extends MiddleClassName { }   // Middle already extends Top
```

### Example
```java
class Person { String name = "Ravi"; }
class Student extends Person { int usn = 101; }
class Graduate extends Student { String subject = "Java"; }
Graduate g = new Graduate();
System.out.println(g.name + " " + g.usn + " " + g.subject);
```

### Exam tip
Draw the three boxes A, B, C first, then write the code. 8 marks in 8 minutes.

---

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

*super and dispatch.*

### Definition
`super` points to the parent part of the same object. Dispatch means the real object picks the method at run time.
Like a door to your father's room: you knock and use what is inside.

### Remember
**C-F-M-D** = Constructor, Field, Method, Dispatch.

### Points
1. **super()** = calls the parent constructor with no values.
2. **super(args)** = calls the parent constructor that takes values.
3. **super.field** = reads a parent field hidden by the child.
4. **super.method()** = runs the parent copy of a rewritten method.
5. **First line** = `super()` must start the child constructor.
6. **Auto add** = the compiler adds `super()` when it is missing.
7. **No static** = `super` cannot be used inside a static method.
8. **Dispatch** = a parent reference holds a child object.
9. **Run time** = the real object picks the body, not the reference.
10. **Methods only** = fields are picked by the reference type.

### Syntax
```java
class ChildClassName extends ParentClassName { ChildClassName() { super(); } }
```

### Example
```java
class Mobile { void show() { System.out.println("Mobile"); } }
class Samsung extends Mobile {
    void show() { super.show(); System.out.println("Samsung"); }
}
Mobile ref = new Samsung();   // real object is Samsung
ref.show();
```

### Exam tip
Write the two uses of super first, then the dispatch line. 10 marks in 8 minutes.

---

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
## Q6. Explain the order of constructor execution in a multilevel class hierarchy [JuneJuly2024 Q.6a]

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
## Q7. Explain method overriding with syntax [JuneJuly2024 Q.5b; ModelSet1 Q.5c; BCS306A11 Q.6c]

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
## Q8. Explain method overriding and how to prevent it [JuneJuly2025 Q.6a]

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
## Q9. Differentiate method overloading and method overriding [Dec2023-Jan2024 Q.6a; Dec2024-Jan2025 Q.5b; Dec2025-Jan2026 Q.6c]

*Overloading and overriding.*

### Definition
Overloading means one class has many methods with one name and different inputs. Overriding means the child rewrites a parent method with the same inputs.
Like the word bank: a river side or a money shop.

### Remember
**C-I-R-B** = Class count, Inputs, Return type, Binding.

### Points
1. **Class count** = overloading stays in one class.
2. **Two classes** = overriding needs a parent and a child.
3. **Inputs** = overloading differs, overriding matches.
4. **Return type** = overloading may change it, overriding may not.
5. **Compiler pick** = overloading is chosen from the argument types.
6. **JVM pick** = overriding is chosen at run time by the object.
7. **Binding** = overloading is early, overriding is late.
8. **static** = static methods can be overloaded but not overridden.
9. **Inheritance** = overloading needs none, overriding needs it.
10. **Polymorphism** = overloading is compile time, overriding is run time.

### Syntax
```java
returnType methodName(int a, int b) { }   // overload: inputs differ
```

### Example
```java
class Calc {
    int add(int a, int b) { return a + b; }             // overload
    double add(double a, double b) { return a + b; }    // overload
}
class Shape { double area() { return 0; } }
class Circle extends Shape { double area() { return 3.14; } }   // override
```

### Exam tip
Draw a two column table first, then the small example. 8 marks in 7 minutes.

---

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
## Q11. Explain dynamic method dispatch with an example [JuneJuly2024 Q.6b; Dec2025-Jan2026 Q.5c; BCS306A11 Q.5b]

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
## Q12. Define overriding, dynamic method dispatch, abstract class and uses of super [JuneJuly2025-Makeup Q.5a]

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
## Q13. Explain abstract class and abstract method with example [ModelSet1 Q.6c]

*Abstract.*

### Definition
An abstract class is a half finished class that cannot be created with `new`. An abstract method has a name and no body.
Like a house plan with one room left blank.

### Remember
**A-C-F-S** = Abstract method, Cannot create, Final clash, Shared code.

### Points
1. **abstract** = the word sits on the class and on the method.
2. **No body** = an abstract method ends with a semicolon.
3. **No new** = `new Shape()` fails when `Shape` is abstract.
4. **Constructor** = it can have one, and children call it with `super()`.
5. **Normal methods** = full methods with bodies are allowed too.
6. **Fields** = it can hold fields, static members and even `main`.
7. **One enough** = one abstract method makes the whole class abstract.
8. **Child duty** = the child must write every abstract method.
9. **No final** = an abstract class cannot be `final`.
10. **Use** = shared code and forced work live together here.

### Syntax
```java
abstract class ClassName { abstract returnType methodName(parameters); }
```

### Example
```java
abstract class Shape { abstract double area(); }
class Circle extends Shape {
    double area() { return 3.14 * 2 * 2; }
}
Shape s = new Circle();
System.out.println(s.area());
```

### Exam tip
Write the two abstract rules first, then the small shape code. 8 marks in 7 minutes.

---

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
## Q15. Analyze an interface in Java and list out its scope, illustrate [Dec2024-Jan2025 Q.6a]

*Interface.*

### Definition
An interface is a list of jobs a class promises to do. It holds method names and constants, and the class writes the bodies.
Like a job list on a shop wall: it says what, not who.

### Remember
**C-A-M-D** = Constants, Abstract methods, Many parents, Default methods.

### Points
1. **Promise list** = an interface holds method names, not bodies.
2. **Allowed members** = constants, abstract, default, static and private methods.
3. **Variables** = every variable is `public static final` and needs a value.
4. **Methods** = every plain method is `public abstract` by default.
5. **No state** = there are no object fields and no constructors.
6. **implements** = a class uses it and writes every abstract method.
7. **Many interfaces** = one class can implement more than one.
8. **extends many** = one interface can extend more than one interface.
9. **default** = it has a body, so old classes need no change.
10. **Scope** = one promise works across classes that are not related.

### Syntax
```java
interface InterfaceName { dataType CONSTANT = value; returnType methodName(parameters); }
```

### Example
```java
interface Shape { double PI = 3.14159; double area(); }
class Circle implements Shape {
    public double area() { return PI * 2 * 2; }
}
Shape s = new Circle();
System.out.println(s.area());
```

### Exam tip
Write the five allowed members first, then the constant rule. 8 marks in 7 minutes.

---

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
## Q17. Interface reference, variables, nested interface, multiple inheritance definitions [JuneJuly2025-Makeup Q.6a]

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
## Q18. Define interface. Explain nested interface with program [Dec2025-Jan2026 Q.5b; BCS306A11 Q.6b]

*Nested.*

### Definition
A nested interface is an interface written inside another type. You reach it by naming both, outer first.
Like a drawer inside a cupboard.

### Remember
**N-S-O-G** = Nested, Static, Outer name, Grouped.

### Points
1. **Interface** = it says what to do, the class decides how.
2. **Nested** = it sits inside the body of another type.
3. **Full name** = it is named `Outer.Inner`, like `Test.Yes`.
4. **static** = it is static, so no outer object is needed.
5. **Access** = inside a class it can be public, protected or private.
6. **Grouping** = related promises stay in one place.
7. **No clash** = it avoids name clashes between classes.
8. **implements** = the class writes `implements Outer.Inner`.
9. **Reference** = the reference type must also be `Outer.Inner`.
10. **Real use** = Java itself uses `Map.Entry` inside `Map`.

### Syntax
```java
class OuterClassName { interface InnerName { void methodName(); } }
```

### Example
```java
class Outer {
    interface Inner { void show(); }
}
class Impl implements Outer.Inner { public void show() { } }
Outer.Inner ref = new Impl(); ref.show();
```

### Exam tip
Write the outer class with the inner interface first. 6 marks in 6 minutes.

---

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

*Many parents.*

### Definition
One class can implement many interfaces, but it can extend only one class. This gives many parent types with no data clash.
Like a child who learns cooking from mother and driving from father.

### Remember
**I-N-S-D** = implements list, No fields, Same method, Diamond safe.

### Points
1. **implements list** = `class C implements A, B` takes two promises.
2. **No fields** = interfaces hold no object fields, so data cannot clash.
3. **Same method** = one public method satisfies both interfaces.
4. **Same constant** = the class must use the full name.
5. **extends many** = an interface can extend several interfaces.
6. **Write all** = the class must write every abstract method.
7. **Two views** = one object can be seen through either interface type.
8. **Default clash** = two same default methods must be overridden.
9. **Types not bodies** = many parent types, not parent bodies.
10. **Diamond safe** = it avoids two copies of one grandparent.

### Syntax
```java
class ClassName implements FirstName, SecondName { }
```

### Example
```java
interface Father { void habit(); }
interface Mother { void cooking(); }
class Child implements Father, Mother {
    public void habit() { } public void cooking() { }
}
Father f = new Child(); f.habit();
```

### Exam tip
Draw one child with two arrows above it, then the code. 8 marks in 7 minutes.

---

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

*Resizable.*

### Definition
`Resizable` is an interface with one method, `resize(int radius)`. `Circle` implements it and writes that method.
Like a balloon you can blow up or let down.

### Remember
**N-I-P-R** = Name only, implements, Public body, Reference.

### Points
1. **Interface method** = `Resizable` names `void resize(int radius);` with no body.
2. **implements** = `Circle` must write that method.
3. **public** = the method must be public, like the interface method.
4. **private field** = `Circle` keeps `radius` private, so the data is safe.
5. **Order** = the old radius prints first, then the field changes.
6. **Own method** = `area()` belongs to `Circle` only.
7. **Reference** = `Resizable r = c;` points the interface to a `Circle`.
8. **Limited view** = only `resize()` can be called through `r`.
9. **Run time** = `r.resize(8)` runs the `Circle` version.
10. **Result** = the area goes from 78.5 to 200.96.

### Syntax
```java
interface InterfaceName { void methodName(int value); }
```

### Example
```java
interface Resizable { void resize(int radius); }
class Circle implements Resizable {
    private int radius = 5;
    public void resize(int radius) { this.radius = radius; }
}
Resizable r = new Circle(); r.resize(8);
```

### Exam tip
Write the interface line first, then the Circle class. 6 marks in 6 minutes.

---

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
## Q22. Explain four categories of visibility for class members based on packages [JuneJuly2024 Q.7a; JuneJuly2025 Q.8b(ii); JuneJuly2025-Makeup Q.7b]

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
## Q23. Explain mechanism to create and import a package with code [JuneJuly2025 Q.7a; ModelSet1 Q.7a; BCS306A11 Q.7a; Dec2025-Jan2026 Q.7a and Q.8a; ModelSet1 Q.8a]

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
## Q24. Create package mypack, import it and use its class [JuneJuly2025-Makeup Q.7c]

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
## Q25. Define package, access protection, importing, and related terms [JuneJuly2025-Makeup Q.7a]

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
