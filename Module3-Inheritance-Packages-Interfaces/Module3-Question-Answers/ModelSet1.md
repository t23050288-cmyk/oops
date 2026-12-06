# Module 3 — Inheritance, Packages and Interfaces
## Paper: ModelSet1

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Write a program to illustrate multilevel inheritance with three levels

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

---

## Q.5c Explain method overriding with syntax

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

## Q.5b Illustrate multiple inheritance through interfaces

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

---

## Q.6a Write a program to illustrate single level inheritance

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

---

## Q.6b Explain the role/importance of super keyword (two uses)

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

## Q.6c Explain abstract class and abstract method with example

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

---

## Q.7a Explain mechanism to create and import a package with code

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

---

## Q.8a Explain mechanism to create and import a package with code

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

---
