# JAVA Module 3 College IMP Questions (with Answers)

> All 25 questions are exactly as given in `module3/INVENTORY.md`, in the same
> order. Every answer follows: Definition, Points, Syntax, Program, Output,
> Conclusion. Programs are under `module3/programs/Q<n>/` and the output blocks
> match those files. Repeated questions list every paper reference.

---

## Q1. Define inheritance. List and explain different types of inheritance in Java [Dec2024-Jan2025 Q.5a; Dec2023-Jan2024 Q.6b; JuneJuly2025 Q.5a]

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

## Q2. Write a program to illustrate single level inheritance [Dec2025-Jan2026 Q.6a; ModelSet1 Q.6a]

### Definition
Single level inheritance means one superclass and one subclass. The subclass extends the superclass with the `extends` keyword. The subclass gets the accessible members of the parent and can add its own members. It is the simplest form of inheritance.

### Points
1. Only two classes are involved, one parent and one child.
2. The child object calls inherited methods directly, like `c.showSpeed()`.
3. The child keeps its own fields too, like `brand`.
4. The parent constructor runs first when a child object is created.
5. A child object is also a parent object, so `instanceof` gives true.
6. A parent reference can hold a child object, but then only parent members are visible.
7. No chain of classes here, only one level up.
8. It is used when two classes have a clear general and special relation.

### Syntax
```java
class Parent {
    void show() { }
}

class Child extends Parent {
    void ownShow() { }
}

Child obj = new Child();
obj.show();       // inherited
obj.ownShow();    // own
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
In single level inheritance one child extends one parent, reuses its method and adds its own data.

---

## Q3. Write a program to illustrate multilevel inheritance with three levels [Dec2025-Jan2026 Q.5a; ModelSet1 Q.5a]

### Definition
Multilevel inheritance is a chain of inheritance. A class B extends A, and C extends B. So C gets the members of B and also of A, through B. Each level adds something new, so the last class has the widest set of features.

### Points
1. Three or more classes form a chain, like Person, Student, GraduateStudent.
2. The structure is `C extends B` and `B extends A`.
3. The last class gets members of all classes above it.
4. Constructors run from the top parent down to the last child.
5. `super(args)` passes values up the chain, one level at a time.
6. Each level can add its own fields, like `usn` and `specialisation`.
7. Each level can add its own methods, like `showStudent()`.
8. A method can also be overridden at any level of the chain.
9. Java puts no limit on levels, but deep chains get hard to read.

### Syntax
```java
class A {
    A(dataType value) { }
}

class B extends A {
    B(dataType value, dataType extra) { super(value); }
}

class C extends B {
    C(dataType value, dataType extra, dataType more) { super(value, extra); }
}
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
In multilevel inheritance a class inherits from a class that already inherits from another, so the last class gets the whole chain.

---

## Q4. Explain the use of super with example, and dynamic method dispatch [Dec2023-Jan2024 Q.5a]

### Definition
`super` refers to the immediate parent class of the current class. It calls the parent constructor and reaches parent members that are hidden or overridden. Dynamic method dispatch is the run time selection of an overridden method, based on the actual object and not the reference type.

### Points
1. `super()` calls the parent no argument constructor.
2. `super(args)` calls the matching parameterised parent constructor.
3. `super.field` reads a parent field when the child declares a field with the same name.
4. `super.method()` calls the parent version of an overridden method.
5. `super()` must be the first statement of the child constructor.
6. If `super()` is not written, the compiler adds a no argument `super()`.
7. `super` cannot be used in a `static` method, because there is no object.
8. In dispatch, a parent reference holds a child object, like `Mobile ref = new Samsung()`.
9. The method that runs is decided by the object created with `new`, not by the reference.
10. Dispatch works only for overridden instance methods, not for fields and not for static methods.

In the program the single line `ref.show()` prints three different results, because `ref` points to a Mobile, then a Samsung, then an Apple object.

### Syntax
```java
class Parent {
    dataType field = value;
    void show() { }
}

class Child extends Parent {
    dataType field = value;

    Child() { super(); }

    @Override
    void show() {
        super.show();
        dataType x = super.field;
    }
}

Parent ref = new Child();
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
`super` reaches the parent constructor and parent members, and dispatch picks the overridden method from the real object at run time.

---

## Q5. Explain the role/importance of super keyword (two uses) [JuneJuly2024 Q.5a; Dec2025-Jan2026 Q.6b; ModelSet1 Q.6b; BCS306A11 Q.5a]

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

## Q6. Explain the order of constructor execution in a multilevel class hierarchy [JuneJuly2024 Q.6a]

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

## Q7. Explain method overriding with syntax [JuneJuly2024 Q.5b; ModelSet1 Q.5c; BCS306A11 Q.6c]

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

## Q8. Explain method overriding and how to prevent it [JuneJuly2025 Q.6a]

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

## Q9. Differentiate method overloading and method overriding [Dec2023-Jan2024 Q.6a; Dec2024-Jan2025 Q.5b; Dec2025-Jan2026 Q.6c]

### Definition
Overloading means several methods with the same name but different parameter lists in one class. Overriding means a subclass redefines a parent method with the same signature. Overloading is compile time polymorphism, and overriding is run time polymorphism.

### Points
1. Overloading happens in one class, overriding needs two classes with inheritance.
2. In overloading the parameter list must differ, in overriding it must be the same.
3. Overloading can change the return type freely, overriding must keep it same or covariant.
4. Overloading is resolved by the compiler from the argument types.
5. Overriding is resolved by the JVM from the actual object type.
6. Overloading is static binding or early binding, overriding is dynamic binding or late binding.
7. `static` methods can be overloaded but cannot be overridden.
8. Overloading does not need inheritance, overriding cannot happen without it.

| Point | Overloading | Overriding |
|---|---|---|
| Classes | same class | parent and child |
| Parameters | must differ | must be same |
| Return type | any | same or subtype |
| Binding | compile time | run time |
| Inheritance | not needed | needed |
| Example | `add(int,int)`, `add(double,double)` | `area()` in Circle and Square |

### Syntax
```java
class One {
    int add(int a, int b) { return a + b; }           // overload
    double add(double a, double b) { return a + b; }  // overload
}

class Parent {
    double area() { return 0; }
}

class Child extends Parent {
    @Override double area() { return 1; }             // override
}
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
Overloading is the same name with different parameters in one class at compile time, while overriding is the same signature in a child class at run time.

---

## Q10. Explain the use of final with inheritance [BCS306A11 Q.5c; JuneJuly2025-Makeup Q.5b; Dec2024-Jan2025 Q.6b]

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

## Q11. Explain dynamic method dispatch with an example [JuneJuly2024 Q.6b; Dec2025-Jan2026 Q.5c; BCS306A11 Q.5b]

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

## Q12. Define overriding, dynamic method dispatch, abstract class and uses of super [JuneJuly2025-Makeup Q.5a]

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

## Q13. Explain abstract class and abstract method with example [ModelSet1 Q.6c]

### Definition
An abstract class is declared with the `abstract` keyword and cannot be instantiated with `new`. It may contain abstract methods, which are declared without a body. A subclass must implement all abstract methods, or it must also be abstract.

### Points
1. `abstract` is used on both the class and the method.
2. An abstract method has only a declaration and ends with a semicolon.
3. `new Shape()` is a compile error, because an abstract class cannot be instantiated.
4. It can still have a constructor, which the child uses through `super()`.
5. It can have normal concrete methods with full bodies, like `describe()`.
6. It can have fields, static members and even `main`.
7. If a class has one abstract method, the whole class must be abstract.
8. The child must implement every abstract method, else the child must be abstract too.
9. An abstract class cannot be `final`, and an abstract method cannot be `private` or `static`.
10. It is used when some behaviour is common and some must be decided by each child.

### Syntax
```java
abstract class ClassName {
    abstract returnType methodName(parameters);
    returnType otherMethod(parameters) { }
}

class ChildName extends ClassName {
    @Override returnType methodName(parameters) { return value; }
}

ClassName ref = new ChildName();   // allowed
```

### Program
Program: `programs/Q13/AbstractDemo.java`

### Output
```
Area = 28.27
Area = 20.00
```

### Conclusion
An abstract class cannot be instantiated and forces every child to implement its abstract methods, while keeping common code in one place.

---

## Q14. SHAPE / CIRCLE / TRIANGLE / SQUARE program using inheritance and polymorphism [Dec2023-Jan2024 Q.6c; JuneJuly2024 Q.5c; JuneJuly2025 Q.5b; JuneJuly2025-Makeup Q.5c]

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

## Q15. Analyze an interface in Java and list out its scope, illustrate [Dec2024-Jan2025 Q.6a]

### Definition
An interface is a reference type that holds a set of method declarations and constants. It says what a class must do, not how. A class implements it and supplies the bodies. An interface cannot be instantiated and has no instance fields.

Note: the scan reads "speed of an interface"; it means the scope or specification of an interface.

### Points
1. An interface is a contract, so it lists method signatures only.
2. Members allowed: constants, abstract methods, default methods, static methods, private methods and nested types.
3. Every variable is `public static final`, so it must be initialised.
4. Every abstract method is `public abstract` by default, so `public` is written in the class.
5. There are no instance fields and no constructors, so `new Shape()` is not allowed.
6. A class uses `implements` and must implement all abstract methods, or be abstract.
7. One class can implement many interfaces, which gives multiple inheritance of type.
8. One interface can extend many interfaces with `extends`.
9. `default` methods (Java 8) have a body, so old implementing classes need not change.
10. `static` methods (Java 8) are called with the interface name, and `private` methods (Java 9) are helpers inside the interface.

Scope in practice: a common contract across unrelated classes, loose coupling, callback methods and multiple inheritance. In the program `report(Shape s)` works for both Circle and Rectangle.

### Syntax
```java
interface InterfaceName {
    dataType CONSTANT = value;                      // public static final
    returnType methodName(parameters);              // public abstract
    default returnType methodName2(parameters) { }  // default method
    static returnType methodName3(parameters) { }   // static method
}

class ClassName implements InterfaceName {
    public returnType methodName(parameters) { return value; }
}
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
An interface defines only the scope of behaviour, that is the method set and constants, and any number of classes can implement that scope in their own way.

---

## Q16. What is an interface? Give general form and implementation example [BCS306A11 Q.6a; JuneJuly2025-Makeup Q.6b; JuneJuly2025 Q.6b]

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

## Q17. Interface reference, variables, nested interface, multiple inheritance definitions [JuneJuly2025-Makeup Q.6a]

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

## Q18. Define interface. Explain nested interface with program [Dec2025-Jan2026 Q.5b; BCS306A11 Q.6b]

### Definition
An interface is a contract of abstract methods and constants that a class agrees to implement. A nested interface is an interface declared inside another interface or inside a class. It is used as `Outer.Inner` and is implicitly static.

### Points
1. An interface declares what to do, and the implementing class decides how.
2. A nested interface is written inside the body of a class or an interface.
3. It is referred to with the outer name, like `Test.Yes` or `Outer.Inner`.
4. A nested interface is implicitly `static`, so it needs no outer object.
5. It can be `public`, `protected` or `private` when it is inside a class.
6. It groups related contracts and avoids long lists of top level names.
7. It avoids name clashes, since two classes can each have an inner interface with the same name.
8. The implementing class writes `implements Outer.Inner` and gives public bodies.
9. The reference type must also be written as `Outer.Inner`.
10. Java libraries use this, for example `Map.Entry` is a nested interface of `Map`.

### Syntax
```java
class Outer {
    interface Inner {
        void show();
    }
}

class Impl implements Outer.Inner {
    public void show() { }
}

Outer.Inner ref = new Impl();
ref.show();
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
A nested interface is an interface inside another type, used with the outer name, and it keeps related contracts grouped and static.

---

## Q19. Illustrate multiple inheritance through interfaces [ModelSet1 Q.5b]

### Definition
Multiple inheritance means one class gets features from more than one parent. Java does not allow this with classes, because of the diamond problem. It is allowed with interfaces, because an interface has no instance state. A class can implement two or more interfaces and satisfy all their methods.

### Points
1. Java allows `class C implements A, B`, so two contracts are taken at once.
2. Interfaces have no instance fields, so there is no confusion about which data to use.
3. If both interfaces declare the same method, one public method satisfies both.
4. If both declare the same constant with different values, the class must use the qualified name.
5. An interface can also extend several interfaces with `extends`.
6. The class must implement every abstract method from every interface.
7. An interface reference can point to the same object through either parent type.
8. If two `default` methods clash, the class must override and resolve it.
9. This gives multiple inheritance of type, not of implementation.
10. It keeps classes free of the diamond problem and still allows many roles.

### Syntax
```java
interface First { void methodOne(); }
interface Second { void methodTwo(); }

class Combined implements First, Second {
    public void methodOne() { }
    public void methodTwo() { }
}

First ref = new Combined();
ref.methodOne();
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
Multiple inheritance in Java is done with interfaces, so one class can take many contracts while the diamond problem is avoided.

---

## Q20. Resizable interface with resize(int radius) implemented by Circle [Dec2023-Jan2024 Q.5b]

### Definition
The question asks for an interface `Resizable` with one method `resize(int radius)`. The class `Circle` implements it and changes its own radius. An interface reference is used to call the method, which shows dispatch through an interface.

### Points
1. `Resizable` declares `void resize(int radius);` with no body.
2. `Circle` implements `Resizable`, so it must write `public void resize(int radius)`.
3. The method must be `public`, because interface methods are public.
4. `Circle` keeps `radius` as a private field, so the data is protected.
5. The old radius is printed first, then the field is updated.
6. `area()` belongs to `Circle` only, not to the interface.
7. `Resizable r = c;` is an interface reference pointing to a `Circle` object.
8. Through `r` only `resize()` can be called, not `area()`.
9. The call `r.resize(8)` runs the `Circle` version, decided at run time.
10. After the resize the same object shows the new area, because the object is shared.

The area before resize is `3.14 * 5 * 5 = 78.5`. After resize it is `3.14 * 8 * 8 = 200.96`. The printed values confirm that the interface call changed the real object.

### Syntax
```java
interface Resizable {
    void resize(int radius);
}

class Circle implements Resizable {
    private int radius;
    Circle(int radius) { this.radius = radius; }
    public void resize(int radius) { this.radius = radius; }
}

Resizable r = new Circle(5);
r.resize(8);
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
The Resizable interface fixes only the method name and signature, and Circle implements it to change its own radius through an interface reference.

---

## Q21. Resizable interface with resizeWidth/resizeHeight implemented by Rectangle [JuneJuly2024 Q.6c; JuneJuly2025-Makeup Q.6c]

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

## Q22. Explain four categories of visibility for class members based on packages [JuneJuly2024 Q.7a; JuneJuly2025 Q.8b(ii); JuneJuly2025-Makeup Q.7b]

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

## Q23. Explain mechanism to create and import a package with code [JuneJuly2025 Q.7a; ModelSet1 Q.7a; BCS306A11 Q.7a; Dec2025-Jan2026 Q.7a and Q.8a; ModelSet1 Q.8a]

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

## Q24. Create package mypack, import it and use its class [JuneJuly2025-Makeup Q.7c]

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

## Q25. Define package, access protection, importing, and related terms [JuneJuly2025-Makeup Q.7a]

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
