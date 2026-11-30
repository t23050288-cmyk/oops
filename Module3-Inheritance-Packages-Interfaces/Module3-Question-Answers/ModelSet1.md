# Module 3 — Inheritance, Packages and Interfaces
## Paper: ModelSet1

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Write a program to illustrate multilevel inheritance with three levels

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

---

## Q.5c Explain method overriding with syntax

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

---

## Q.5b Illustrate multiple inheritance through interfaces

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

---

## Q.6a Write a program to illustrate single level inheritance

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

---

## Q.6b Explain the role/importance of super keyword (two uses)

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

---

## Q.6c Explain abstract class and abstract method with example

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

---

## Q.7a Explain mechanism to create and import a package with code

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

---

## Q.8a Explain mechanism to create and import a package with code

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

---
