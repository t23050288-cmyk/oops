# Module 3 — Inheritance, Packages and Interfaces
## Paper: ModelSet1

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Write a program to illustrate multilevel inheritance with three levels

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

---

## Q.5c Explain method overriding with syntax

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

## Q.5b Illustrate multiple inheritance through interfaces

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

---

## Q.6a Write a program to illustrate single level inheritance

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

---

## Q.6b Explain the role/importance of super keyword (two uses)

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

## Q.6c Explain abstract class and abstract method with example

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

---

## Q.7a Explain mechanism to create and import a package with code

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

---

## Q.8a Explain mechanism to create and import a package with code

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

---
