# Module 3 — Inheritance, Packages and Interfaces
## Paper: ModelSet1

Questions from this paper that belong to Module 3, with full answers.

---

## Q.5a Write a program to illustrate multilevel inheritance with three levels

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

---

## Q.5c Explain method overriding with syntax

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

## Q.5b Illustrate multiple inheritance through interfaces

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

---

## Q.6a Write a program to illustrate single level inheritance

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

---

## Q.6b Explain the role/importance of super keyword (two uses)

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

## Q.6c Explain abstract class and abstract method with example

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

---

## Q.7a Explain mechanism to create and import a package with code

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

---

## Q.8a Explain mechanism to create and import a package with code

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

---
