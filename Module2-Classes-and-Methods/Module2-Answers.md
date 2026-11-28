# JAVA - Module 2 College IMP Questions (with Answers)

> The 22 questions below are from the Module 2 syllabus (Introducing Classes,
> Methods and Classes), in the same order as the verified inventory. Each answer
> follows: **Definition -> Points -> Syntax -> Program -> Output -> Conclusion**.
> All programs are in [programs/](programs/) and were compiled and run. The
> output shown is the verified output recorded in `INVENTORY.md`.

---

## Q1. Interpret the general form of a class with example. [Dec2023/Jan2024 Q.3c; June/July2025-Makeup Q.3b]

### Definition
A class is a template that keeps data and the methods that work on that data in
one place. The general form of a class is the fixed order in which the parts of
a class are written: modifier, the keyword `class`, the class name, and then the
class body. Everything a program knows about an object is decided by this form.

### Points
1. A class starts with an optional access modifier such as `public`, then the keyword `class`, then the class name.
2. The class name should be a noun and should start with a capital letter. The file name must match a public class name.
3. The body of the class is written inside a pair of curly braces `{ }`.
4. Inside the body the first items are usually the instance variables, also called fields or data members.
5. Instance variables hold the state of the object. Each object made from the class gets its own copy of them.
6. After the variables come the constructors. A constructor has the same name as the class and sets up the object when `new` is used.
7. Then come the methods. Methods are the behaviour of the object. They read or change the instance variables.
8. A class may also hold `static` variables and `static` methods, which belong to the class and not to one object.
9. A class can contain nested classes, interfaces and initializer blocks, but a simple class needs only variables, a constructor and methods.
10. No statement can be written directly inside a class body. All code must sit inside a method, a constructor or an initializer block.

### Syntax
```java
[modifier] class ClassName {
    dataType variable;                     // data member
    ClassName(parameters) { }              // constructor
    returnType methodName(parameters) { }  // method
}
```

### Program
Program: `programs/Q1/GeneralFormOfClass.java`

```java
class Box {
    double width;                 // instance variable
    double height;
    double depth;

    Box(double w, double h, double d) {    // constructor
        width = w;
        height = h;
        depth = d;
    }

    double volume() {             // method
        return width * height * depth;
    }
}

public class GeneralFormOfClass {
    public static void main(String[] args) {
        Box b1 = new Box(10, 20, 15);   // declaring an object
        Box b2 = b1;                    // assigning reference variable
        System.out.println("Volume of b1 = " + b1.volume());
        System.out.println("Volume of b2 = " + b2.volume());
        System.out.println("b1 and b2 point to the same object: " + (b1 == b2));
    }
}
```

### Output
```
Volume of b1 = 3000.0
Volume of b2 = 3000.0
b1 and b2 point to the same object: true
```

### Conclusion
The general form is variables, constructor and methods inside one body, and an
object is a live copy of that body made with `new`.

---

## Q2. Define class, object, new, constructor and garbage collection in Java. [June/July2025-Makeup Q.3a]

### Definition
A **class** is a user defined blueprint that describes the variables and methods
of an object. An **object** is a real instance of a class that lives in memory.
**new** is the operator that creates that object. A **constructor** is a special
method that runs once at creation. **Garbage collection** is the automatic
removal of objects that no part of the program can use any more.

### Points
1. Class: a template. It is only a logical idea, so it does not occupy memory by itself.
2. Class: it decides what data an object will hold and what the object can do.
3. Object: a physical copy of the class, with its own values for the instance variables.
4. Object: two objects of the same class are separate. Changing one does not change the other.
5. new: allocates memory for the object on the heap.
6. new: after allocating, it calls the matching constructor, and then gives back the reference of the new object.
7. `Student s = new Student("Ravi", 85);` creates one object and stores its address in `s`.
8. Constructor: same name as the class, no return type, runs automatically, used to give first values.
9. Constructor: it can be overloaded, so one class can create objects in more than one way.
10. Garbage collection: the JVM finds objects that no reference points to and takes their memory back, so the programmer never calls `free()` as in C.

### Syntax
```java
ClassName reference = new ClassName(arguments);   // class, new, object
```

### Program
Program: `programs/Q2/ClassObjectDemo.java`

### Output
```
Constructor called for Ravi
Constructor called for Anita
Ravi scored 85
Anita scored 92
Both references are null, objects are garbage
```

### Conclusion
A class is the design, an object is the built copy, `new` builds it, the
constructor prepares it, and garbage collection clears it when it is unused.

---

## Q3. Develop a Java program to create a class 'Employee' with name, designation, empid, basic salary and read()/write(); read and write five employees from main(). [Dec2023/Jan2024 Q.4b]

### Definition
An array of objects is a group of objects of the same class kept under one name.
Here the class `Employee` holds name, designation, empid and basic salary, and the
methods `read()` and `write()` do the input and output for one employee. `main()`
repeats the same two methods for five employees.

### Points
1. The class `Employee` has four instance variables: `name`, `designation`, `empid`, `basicSalary`.
2. `read()` takes a `Scanner` object as parameter, so all input work stays inside the class.
3. `read()` reads in a fixed order: name, designation, empid, basic salary. The typed input must follow this order.
4. `write()` prints one row in a fixed column order, so the output looks like a table.
5. `main()` creates `Employee[] e = new Employee[5]`. At this stage the array holds only null references.
6. Each element must be created with `new Employee()` before `read()` is called. Otherwise a `NullPointerException` comes.
7. `write()` is called in a second loop, so the header line prints once and then the five rows print.
8. Keeping the data inside the class is encapsulation. `main()` never touches the fields directly.
9. Storing objects in an array keeps the code short. More employees only need a bigger array size.
10. Closing the `Scanner` at the end releases the input stream.

### Syntax
```java
Employee[] e = new Employee[5];
e[i] = new Employee();   e[i].read(sc);   e[i].write();
```

### Program
Program: `programs/Q3/EmployeeReadWrite.java`

### Output
```
EmpID  Name   Designation  BasicSalary
101 Ravi Programmer 45000.0
...
105 Kiran Developer 61000.0
```
Note: the program reads five records from the keyboard. The inventory records
this output with the header, the first row and the last row.

### Conclusion
A class with `read()` and `write()` methods plus an array of objects handles a
list of records with very little code in `main()`.

---

## Q4. Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count. [June/July2024 Q.4b; BCS306A11 Q.4b; June/July2025-Makeup Q.4c]

### Definition
This class hides its data with `private` and exposes behaviour through methods.
Two constructors set up a full record or a blank record, `raiseSalary()` changes
the salary, and a `static` counter with a `static` method reports how many
objects were created.

### Points
1. The three fields `id`, `name` and `salary` are `private`, so outside code cannot change them directly. This is encapsulation.
2. A no-arg constructor builds a default employee through `this(0, "Not Assigned", 0.0)`.
3. A three-arg constructor copies the arguments into the fields using `this.id = id` and so on.
4. The `static` variable `count` has one copy for the whole class and is increased inside the three-arg constructor.
5. The no-arg constructor reaches the three-arg constructor through `this(...)`, so the count also rises for a default object. That is why the final count is 3.
6. `raiseSalary(double percent)` adds `salary * percent / 100` to the present salary, so the object changes itself.
7. `display()` prints id, name and salary in one line, so all objects print in the same format.
8. `showCount()` is `static`, so it is called as `Employee.showCount()` and needs no object.
9. A `static` method cannot use instance variables directly, because it does not belong to any one object.
10. The same methods work for every object, so the class is reusable without any change.

### Syntax
```java
Employee(int id, String name, double salary) { }
void raiseSalary(double percent) { }
static void showCount() { }
```

### Program
Program: `programs/Q4/EmployeeRaiseSalary.java`

### Output
```
101 Ravi 30000.0
102 Anita 40000.0
0 Not Assigned 0.0
after raise 101 Ravi 33000.0
102 Anita 48000.0
Number of Employee objects = 3
```

### Conclusion
Private data, overloaded constructors and a static counter together make a small
class that tracks its own objects.

---

## Q5. Define Constructor. Explain two types of constructors with an example. [Dec2025/Jan2026 Q.3a; ModelSet1 Q.3a; Dec2023 Q.4c; BCS306A11 Q.3a]

### Definition
A constructor is a special method that is called automatically when an object is
created with `new`. Its job is to put the object into a valid starting state. The
two common types are the default (no-argument) constructor and the parameterized
constructor.

### Points
1. A constructor has the same name as the class.
2. It has no return type, not even `void`.
3. It is called once, automatically, by the `new` operator. It is never called by name like a normal method.
4. Default constructor: takes no arguments and sets fixed starting values.
5. Default constructor: if the programmer writes no constructor at all, the compiler adds an empty one.
6. Parameterized constructor: takes arguments and copies them into the instance variables.
7. Parameterized constructor: lets different objects start with different values.
8. A class can have many constructors. This is constructor overloading, and the call is matched by the argument list.
9. A constructor cannot be `static`, `final`, `abstract` or `synchronized`, and it is not inherited by subclasses.
10. `this(...)` can call another constructor of the same class, and it must be the first statement in the body.

### Syntax
```java
ClassName() { }                            // default constructor
ClassName(dataType p1, dataType p2) { }    // parameterized constructor
```

### Program
Program: `programs/Q5/ConstructorTypes.java`

### Output
```
Default constructor called
Parameterized constructor called
Unknown 0
Rita 85
```

### Conclusion
The default constructor gives safe starting values and the parameterized
constructor gives the values the programmer wants at creation.

---

## Q6. What are constructors? Give the types and explain the properties of constructors. [Dec2024/Jan2025 Q.3b]

### Definition
Constructors are special methods that run at the moment an object is created and
set the first values of that object. They are of two types, default and
parameterized, and they follow a fixed set of rules called the properties of
constructors.

### Points
1. The name of a constructor must be exactly the class name.
2. A constructor has no return type. If a return type is written, it becomes an ordinary method.
3. A constructor is called by `new`, not by a normal statement.
4. A constructor can be overloaded. Any number of constructors can exist if their parameter lists differ.
5. A constructor is not inherited, so a subclass does not receive the constructors of its parent.
6. A constructor cannot be `static`, `final`, `abstract` or `synchronized`.
7. If no constructor is written, the compiler supplies a default no-arg constructor that does nothing.
8. If even one constructor is written, the compiler stops supplying the default one.
9. `this(...)` calls another constructor of the same class and must be the first statement. `super(...)` calls a parent constructor.
10. A constructor can change instance variables and call methods, but a method cannot call a constructor directly.

### Syntax
```java
Account() { this(0, "Unknown", 0.0); }             // chains to the other one
Account(int no, String name, double bal) { }
```

### Program
Program: `programs/Q6/ConstructorProperties.java`

### Output
```
Three-arg constructor for account 0
No-arg constructor finished
Three-arg constructor for account 101
0 Unknown 0.0
101 Ravi 5000.0
```

### Conclusion
A constructor always runs by itself at creation, has no return type, and can be
overloaded but never inherited.

---

## Q7. Outline the following keywords with an example: (i) this (ii) static [Dec2023/Jan2024 Q.4a; June/July2024 Q.4a; BCS306A11 Q.3b]

### Definition
`this` is a reference that points to the current object inside a method or a
constructor. `static` is a keyword that makes a member belong to the class
instead of to one object.

### Points
1. `this` can be used only inside a non-static method or a constructor.
2. `this.name` refers to the instance variable when a parameter has the same name.
3. `this(...)` calls another constructor of the same class.
4. `this` can be passed as an argument and can also be returned from a method.
5. A `static` variable is created once when the class is loaded and is shared by all objects.
6. A `static` variable is written as `static int count;` and is used as `ClassName.count`.
7. A `static` method belongs to the class, so it can be called without any object.
8. A `static` method cannot use `this`, and cannot use instance variables directly.
9. `static` is used for counters, constants, utility methods and `main()`.
10. In the program the counter rises inside the constructor, so it shows how many objects exist.

### Syntax
```java
this.variable = variable;
static dataType variable;    // one copy for the whole class
```

### Program
Program: `programs/Q7/ThisStaticKeywords.java`

### Output
```
Name = Ravi
Name = Anita
Total students = 2
count using class name = 2
```

### Conclusion
`this` talks about one object, `static` talks about the whole class, and the
program uses both to store names and to count objects.

---

## Q8. Explain the use of this keyword in java with an example. [Dec2025/Jan2026 Q.4c; ModelSet1 Q.4c]

### Definition
`this` is a keyword that holds the reference of the current object. It is used
inside a method or a constructor when the code has to talk about the object that
called it.

### Points
1. `this` is available only in a non-static context. A static method has no current object, so `this` cannot be used there.
2. Use 1, to refer to an instance variable when a parameter hides it: `this.salary = salary;`
3. Use 2, to call another constructor of the same class: `this("Not Assigned", 0.0);` and it must be the first line.
4. Use 3, to call a method of the same object: `this.display();`
5. Use 4, to return the current object from a method, which allows method chaining: `return this;`
6. Use 5, to pass the current object as an argument to another method: `obj.compare(this);`
7. `this` is a final reference. It cannot be pointed to another object, but the fields of that object can be changed.
8. `this` cannot be used inside a static block either, for the same reason as a static method.
9. In the program `setSalary()` returns `this`, so `e2.setSalary(35000).display()` works in one line.
10. Using `this` keeps the code clear when field names and parameter names are the same.

### Syntax
```java
this.field = field;     this(arguments);     return this;
```

### Program
Program: `programs/Q8/ThisKeywordDemo.java`

### Output
```
Not Assigned 0.0
Ravi 30000.0
Ravi 35000.0
```

### Conclusion
`this` removes the confusion between fields and parameters, links constructors,
and makes chaining possible.

---

## Q9. Define static, final, this keywords and access control in Java. [June/July2025-Makeup Q.4a]

### Definition
`static` makes a member belong to the class. `final` makes a value or a member
unchangeable. `this` points to the current object. Access control, done with
`private`, default, `protected` and `public`, decides who is allowed to see a
member.

### Points
1. `static` variable: one copy per class, shared by all objects, created when the class is loaded.
2. `static` method: called with the class name, cannot use `this` or instance variables directly.
3. `static` is used for constants, counters and utility methods such as `main()`.
4. `final` variable: once a value is given it cannot be changed, so it behaves like a constant.
5. `final` method: cannot be overridden by a subclass.
6. `final` class: cannot be extended by any other class.
7. `static final` together make a class level constant such as `PI`.
8. `this` refers to the current object, and `this(...)` calls another constructor of the same class.
9. Access control from narrow to wide: `private`, default, `protected`, `public`.
10. `private` is only inside the class, default is only inside the package, `protected` adds subclasses, `public` is everywhere.

### Syntax
```java
static final double PI = 3.14159;
this.radius = radius;
private int a;   public int b;
```

### Program
Program: `programs/Q9/StaticFinalThisDemo.java`

### Output
```
Area 1 = 78.53975
Area 2 = 153.93791
PI = 3.14159
Objects created = 2
```

### Conclusion
`static` shares one value, `final` protects a value, `this` names the current
object, and access control decides who can use them.

---

## Q10. Examine Java Garbage collection mechanism by classifying the 3 generations of Java heap. [Dec2023/Jan2024 Q.3a]

### Definition
Garbage collection is the automatic process by which the JVM removes objects that
can no longer be reached and takes their memory back. The heap is divided into
three parts called generations: the young generation, the old (tenured)
generation and the permanent generation, which from Java 8 is called metaspace.

### Points
1. An object becomes garbage when no live reference points to it, for example after `ref = null`.
2. The JVM does not free memory object by object. It collects in groups called generations.
3. Young generation: every new object is created here, first inside a space called Eden.
4. The young generation also has two survivor spaces, S0 and S1.
5. When Eden fills up, a minor GC runs. Live objects are copied to a survivor space and the dead ones are cleared.
6. On every minor GC the age of a surviving object increases, and it is copied between S0 and S1.
7. After a fixed age, usually 15, the object is promoted, that is moved into the old generation.
8. Old generation: holds long lived objects. It is cleaned by a major or full GC, which is slower and less frequent.
9. Permanent generation: in older Java it held class metadata. From Java 8 metaspace replaces it and sits outside the heap.
10. A GC first stops the application threads for a short time (stop the world), then marks live objects, clears dead ones and compacts the free space.
11. The programmer can only request a collection with `System.gc()`. The JVM decides when to run it.

### Syntax
```java
Runtime rt = Runtime.getRuntime();
long used = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
System.gc();     // only a request
```

### Program
Program: `programs/Q10/GarbageGenerations.java`

### Output
```
Used memory at start = 19 MB
After 20000 short lived objects = 19 MB
After 20000 long lived objects = 27 MB
After System.gc() = 16 MB
```
Note: the MB values are machine dependent. On another machine or JVM the numbers
will be different, but the pattern stays the same.

### Conclusion
Short lived objects die in the young generation, long lived ones are promoted to
the old generation, and metaspace holds class data outside the heap.

---

## Q11. Explain the Garbage collection and finalize() method in Java. [June/July2025 Q.3b; Dec2025/Jan2026 Q.3c]

### Definition
Garbage collection frees the memory of objects that can no longer be used.
`finalize()` is a method of the `Object` class that the garbage collector calls
once on an object just before removing it, so the object can close its resources.

### Points
1. An object is eligible for garbage collection when no reference variable points to it.
2. Setting a reference to `null`, or letting it go out of scope, makes the object eligible.
3. The JVM runs the collector automatically when free memory becomes low.
4. `System.gc()` and `Runtime.getRuntime().gc()` only request a collection. They do not force it.
5. `finalize()` is declared as `protected void finalize()` and is inherited from `Object`.
6. It is called by the garbage collector thread, not by the program, and only once for each object.
7. There is no guarantee that `finalize()` runs at all. If the program ends first, it may never run.
8. The order of the `finalize()` calls is not fixed, so the output can change between runs.
9. Code inside `finalize()` should be short, because it delays the collection of that object.
10. `finalize()` is deprecated since Java 9 and later removed. `close()` or try-with-resources should be used instead.

### Syntax
```java
protected void finalize() { }   // called by the GC before removal
System.gc();
```

### Program
Program: `programs/Q11/GarbageFinalize.java`

### Output
```
Object created: A
Object created: B
finalize() called for A
d2 is still in use: B
End of main method
finalize() called for B
```
Note: the ordering varies. The `finalize()` line for B can come before or after
the end of `main()` on a different run.

### Conclusion
Garbage collection is automatic and cannot be forced, and `finalize()` is only a
last chance to clean up, not a reliable method.

---

## Q12. Explain method overloading in Java with examples. [June/July2024 Q.3a; June/July2025 Q.4a; BCS306A11 Q.3c; June/July2025-Makeup Q.4b]

### Definition
Method overloading means writing more than one method with the same name in the
same class, but with a different parameter list. The compiler chooses the right
method by looking at the number, types and order of the arguments.

### Points
1. The methods must differ in the number, type or order of the parameters.
2. Changing only the return type is not overloading. It is a compile error.
3. Overloading is resolved at compile time, so it is called compile time polymorphism or static binding.
4. The parameter names do not matter. Only the count and the types matter.
5. Constructors can be overloaded in the same way as methods.
6. `static` methods and `private` methods can also be overloaded.
7. `main()` can be overloaded, but the JVM always calls `main(String[] args)`.
8. Java allows type promotion, so a `byte` can go to an `int` parameter and an `int` can go to a `double` parameter.
9. If two methods are equally suitable after promotion, the call becomes ambiguous and does not compile.
10. Overloading improves readability, because one name covers the same idea for different inputs.

### Syntax
```java
returnType methodName(int a) { }
returnType methodName(int a, int b) { }
returnType methodName(double a) { }
```

### Program
Program: `programs/Q12/MethodOverloading.java`

### Output
```
No parameters
One int parameter: a = 10
Two int parameters: a = 10, b = 20
One double parameter: a = 123.25
Result = 15190.5625
```

### Conclusion
One method name with different parameter lists is overloading, and the compiler
picks the version from the arguments.

---

## Q13. Develop a Java program to find area of rectangle, circle, triangle using method overloading. [Dec2023/Jan2024 Q.3b]

### Definition
The same method name `area()` is written three times in the class `Area`, with
one, two and three parameters. The compiler chooses the circle, rectangle or
triangle version from the arguments passed at the call.

### Points
1. One `double` parameter means radius, so the circle formula `3.14159 * r * r` is used.
2. Two `double` parameters mean length and breadth, so the rectangle formula `length * breadth` is used.
3. Three `double` parameters mean the three sides of a triangle, so Heron's formula is used.
4. Heron's formula: `s = (a + b + c) / 2`, then area is the square root of `s(s-a)(s-b)(s-c)`.
5. All three methods have the same name and the same return type, but different parameter lists, so this is valid overloading.
6. `Math.sqrt()` from `java.lang` is used for the square root, so no import is needed.
7. `main()` calls the same name three times with different arguments, and each call is bound to one method.
8. The version is fixed at compile time from the argument count, not at run time.
9. Overloading keeps one clear name instead of `areaCircle`, `areaRect` and `areaTriangle`.
10. If no parameter list matches exactly, Java tries type promotion before it reports an error.

### Syntax
```java
double area(double r) { }
double area(double length, double breadth) { }
```

### Program
Program: `programs/Q13/AreaOverloading.java`

```java
class Area {
    double area(double r) {                       // circle
        return 3.14159 * r * r;
    }

    double area(double length, double breadth) {  // rectangle
        return length * breadth;
    }

    double area(double a, double b, double c) {   // triangle, Heron's formula
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}

public class AreaOverloading {
    public static void main(String[] args) {
        Area ar = new Area();
        System.out.println("Area of circle    = " + ar.area(5));
        System.out.println("Area of rectangle = " + ar.area(8, 6));
        System.out.println("Area of triangle  = " + ar.area(3, 4, 5));
    }
}
```

### Output
```
Area of circle = 78.53975
Area of rectangle = 48.0
Area of triangle = 6.0
```

### Conclusion
The number of arguments decides which `area()` runs, so one method name handles
three shapes.

---

## Q14. Illustrate with an example program to pass objects as arguments. [Dec2024/Jan2025 Q.4a; BCS306A11 Q.4a]

### Definition
A method can take an object as a parameter, just like a simple variable. What is
copied is the reference of the object, so the method works on the same object
that the caller created.

### Points
1. The parameter type is the class name, for example `boolean isSame(Box other)`.
2. Only the reference is copied, not the whole object. Copying the object would be expensive.
3. Because the reference points to the same object, changes made to the fields inside the method are seen by the caller.
4. Reassigning the parameter to a new object inside the method does not change the caller's variable.
5. A method can take more than one object and compare them.
6. A method can also return an object. The return type is then the class name.
7. In the program `isSame()` compares the volumes of two `Box` objects and returns a `boolean`.
8. `bigger()` returns the object with the larger volume, so the method returns a reference to an object.
9. `this` is used for the calling object and `other` for the parameter object, which keeps the code readable.
10. This idea is used for linked lists and trees, where one object holds a reference to another object of the same class.

### Syntax
```java
returnType methodName(ClassName other) { }
ClassName methodName(ClassName other) { return this; }
```

### Program
Program: `programs/Q14/ObjectAsParameter.java`

### Output
```
Volume of b1 = 120.0
Volume of b2 = 120.0
b1 and b2 have same volume: true
Bigger box volume = 120.0
```

### Conclusion
Passing an object passes its reference, so the method can read and change the
same object the caller holds.

---

## Q15. Define class. Explain call by value and call by reference with an example program. [Dec2025/Jan2026 Q.4a; ModelSet1 Q.4a]

### Definition
A class is a blueprint for objects. Java always passes arguments by value, which
means a copy of the variable is given to the method. When that variable is an
object, the copy is a copy of the reference, so the method can change the object
but not the caller's reference.

### Points
1. A class groups data and methods. An object is created from it with `new`.
2. Call by value: the method receives a copy of the actual value, so changing the copy does not touch the original.
3. Call by value is used for all primitive types such as `int`, `double`, `char` and `boolean`.
4. In the program `changePrimitive(a)` makes `x = 110` inside the method, but `a` is still 10 after the call.
5. Call by reference in the C sense does not exist in Java. There is no `&` operator and no pointer.
6. For an object, the reference is copied. Now the caller and the method both point to one object.
7. `changeObject(num)` changes `n.value`, and the caller sees 110 because it is the same object.
8. `reassign(num)` makes `n` point to a new `Number(999)`. The caller's `num` still points to the old object, so it prints 110.
9. So Java is pass by value of the reference. The contents of the object can change, the reference cannot.
10. Arrays behave like objects. A method can change the elements, but it cannot make the caller's array name point elsewhere.

### Syntax
```java
static void changePrimitive(int x) { x = x + 100; }
static void changeObject(Number n) { n.value = n.value + 100; }
```

### Program
Program: `programs/Q15/CallByValueReference.java`

### Output
```
Inside method, x = 110
After method, a = 10
After changeObject, value = 110
After reassign, value = 110
```

### Conclusion
Java is always call by value. For objects the value is a reference, so the object
changes but the caller's reference does not.

---

## Q16. Define Recursion. Write a recursive program to find factorial. [Dec2025/Jan2026 Q.3b]

### Definition
Recursion is a technique in which a method calls itself to solve a smaller
version of the same problem. Every recursive method needs a base case that stops
the calls, and a recursive case that moves closer to that base case.

### Points
1. A recursive method must have a base case, otherwise the calls never stop.
2. Factorial is defined as `n! = n * (n-1)!`, and `0! = 1! = 1`. So the base case is `n == 0` or `n == 1`.
3. Each call is placed on the call stack with its own copy of the parameter and local variables.
4. When the base case returns, the stack unwinds and the multiplications happen from the bottom up.
5. `fact(5)` calls `fact(4)`, which calls `fact(3)`, and so on until `fact(1)` returns 1.
6. Then 2*1, 3*2, 4*6 and 5*24 give 120.
7. Recursion keeps the code short and close to the mathematical definition.
8. The cost is memory, because every pending call holds a stack frame.
9. If the base case is missing or the input is too large, a `StackOverflowError` is thrown.
10. `long` is used for the return type, because factorial grows very fast and `int` overflows after 12!.

### Syntax
```java
static long fact(int n) {
    if (n == 0 || n == 1) return 1;   // base case
    return n * fact(n - 1);           // recursive case
}
```

### Program
Program: `programs/Q16/RecursionFactorial.java`

```java
public class RecursionFactorial {
    static long fact(int n) {
        if (n == 0 || n == 1)          // base case
            return 1;
        return n * fact(n - 1);        // recursive call
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 6; i++) {
            System.out.println("Factorial of " + i + " = " + fact(i));
        }
    }
}
```

### Output
```
Factorial of 1 = 1 ... Factorial of 6 = 720
```
Note: the inventory records this output in shortened form. The loop prints one
line for each value from 1 to 6.

### Conclusion
Recursion solves factorial by breaking it into `n * (n-1)!` and stops at the base
case 1.

---

## Q17. Define recursion. Write a recursive program to find nth Fibonacci number. [ModelSet1 Q.3b]

### Definition
Recursion is a method calling itself on a smaller input. The nth Fibonacci number
is the sum of the two numbers before it, so `fib(n) = fib(n-1) + fib(n-2)`, with
`fib(0) = 0` and `fib(1) = 1`.

### Points
1. Two base cases are needed here, because the series starts with two fixed values.
2. `fib(0) = 0` and `fib(1) = 1`. Every other value is the sum of the two before it.
3. The method makes two recursive calls, so the calls form a tree and not a straight line.
4. `fib(4)` calls `fib(3)` and `fib(2)`, and each of those calls two more.
5. This repeats work. `fib(2)` is computed again and again, so the time grows very fast.
6. The time complexity is about O(2^n), which is why plain recursion is slow for large n.
7. A simple loop does the same job in O(n) time and is used when the whole series is needed.
8. Recursion is still useful, because the code matches the definition in one line.
9. Memory use is O(n), because of the depth of the call stack.
10. The values grow quickly, so `int` is fine only for small n. `long` or `BigInteger` is needed for bigger values.

### Syntax
```java
static int fib(int n) {
    if (n == 0) return 0;
    if (n == 1) return 1;
    return fib(n - 1) + fib(n - 2);
}
```

### Program
Program: `programs/Q17/RecursionFibonacci.java`

```java
public class RecursionFibonacci {
    static int fib(int n) {
        if (n == 0) return 0;            // base case 1
        if (n == 1) return 1;            // base case 2
        return fib(n - 1) + fib(n - 2);  // two recursive calls
    }

    public static void main(String[] args) {
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
        System.out.println("fib(8) = " + fib(8));
    }
}
```

### Output
```
Fibonacci series: 0 1 1 2 3 5 8 13 21 34
fib(8) = 21
```

### Conclusion
The recursive Fibonacci method is short and correct but slow, because it solves
the same small problems many times.

---

## Q18. Explain different access specifiers in Java with example program. [Dec2024/Jan2025 Q.4b; June/July2025 Q.3a; ModelSet1 Q.3c]

### Definition
Access specifiers, also called access modifiers, decide which part of a program
can see and use a class, a variable, a constructor or a method. Java has four:
`private`, default (no keyword), `protected` and `public`.

### Points
1. `private`: visible only inside the same class. This is the strictest level, used for data hiding.
2. default: written by writing no modifier at all. Visible only inside the same package.
3. `protected`: visible inside the same package and also inside subclasses in other packages.
4. `public`: visible everywhere. This is the loosest level.
5. A top level class can be only `public` or default. `private` and `protected` are not allowed on a top level class.
6. Members inside a class can use all four levels.
7. A `private` member cannot be used even by a subclass. That is the main difference from `protected`.
8. `private` data is normally reached through `public` getter and setter methods. This is encapsulation.
9. The order from narrow to wide is `private`, default, `protected`, `public`.
10. In the program the `private` field can be printed only by `showAll()`, which is inside the class. A line printing it from `main()` would not compile.

### Syntax
```java
private int a;      // same class only
int b;              // default, same package
protected int c;    // package plus subclasses
public int d;       // everywhere
```

### Program
Program: `programs/Q18/AccessSpecifiers.java`

```java
class AccessDemo {
    public int pub = 1;          // visible everywhere
    protected int pro = 2;       // package + subclasses
    int def = 3;                 // default, only inside the package
    private int pri = 4;         // only inside this class

    public void showAll() {
        System.out.println("Inside same class: " + pub + " " + pro + " " + def + " " + pri);
    }
}

public class AccessSpecifiers {
    public static void main(String[] args) {
        AccessDemo a = new AccessDemo();
        System.out.println("public    = " + a.pub);
        System.out.println("protected = " + a.pro);
        System.out.println("default   = " + a.def);
        // System.out.println(a.pri);   // ERROR: pri has private access in AccessDemo
        a.showAll();
    }
}
```

### Output
```
public = 1
protected = 2
default = 3
Inside same class: 1 2 3 4
```

### Conclusion
`private` protects data, default and `protected` open it to the package, and
`public` opens it to the whole program.

---

## Q19. List the different uses of final and demonstrate each with the help of code snippets. [Dec2024/Jan2025 Q.6b]

### Definition
`final` is a keyword that means "cannot be changed". It can be used in four
places: a variable, a method, a class and a method parameter, and each use stops
a different kind of change.

### Points
1. `final` variable: once a value is assigned it cannot be assigned again, so it becomes a constant.
2. A `final` local variable must be given a value before it is used, for example `final int MAX = 100;`.
3. A `final` instance variable must be assigned in the declaration or in every constructor.
4. `final` method: a subclass cannot override it. It can still be inherited and called.
5. `final` class: no class can extend it. `String` and `Integer` are final for this reason.
6. `final` parameter: the method cannot give a new value to the parameter.
7. `static final`: one copy for the class and the value never changes. Used for constants such as `PI`.
8. `final` on an object reference stops the reference from pointing to another object, but the fields of that object can still change.
9. `final` gives safety, because a value or a behaviour cannot be changed by mistake.
10. `final` also helps the compiler and the JVM, because the value or the method is known and fixed.

### Syntax
```java
final int MAX = 100;
final void show() { }
final class Locked { }
```

### Program
Program: `programs/Q19/FinalUses.java`

### Output
```
final variable MAX = 100
static final PI = 3.14159
final method called, cannot be overridden
final class used, cannot be extended
```

### Conclusion
`final` locks a value, a method or a whole class, and the program shows each of
these uses in one file.

---

## Q20. Explain with a java code snippet how inheritance can be prevented? [June/July2025-Makeup Q.5b]

### Definition
Inheritance is prevented by marking the class as `final`. A `final` class cannot
be extended by any other class, and if a subclass is written anyway, the compiler
reports an error.

### Points
1. The keyword `final` before `class` closes the whole class for inheritance.
2. The general form is `final class FinalClass { }`.
3. A class that tries `class Child extends FinalClass` gets a compile error: cannot inherit from final FinalClass.
4. Objects of a final class can still be created and used in the normal way.
5. A final class can still extend another class. Only the role of parent is stopped.
6. Every method of a final class becomes effectively final, because no subclass can override it.
7. A second way is a `final` method. The class can be extended, but that one method cannot be overridden.
8. A class with only `private` constructors also cannot be extended, because a subclass cannot call `super()`.
9. A class with only static members is often made final, to show that it is only a utility class.
10. The reason to use final is security and fixed behaviour. `String` and the wrapper classes are final for the same reason.

### Syntax
```java
final class ClassName { }
// class Child extends ClassName { }   // compile error
```

### Program
Program: `programs/Q20/PreventInheritance.java`

### Output
```
class marked final cannot be extended; compile error shown in comment
```
Note: the inventory records the result in this form. The program itself prints
its two messages, and the compile error appears when the commented `extends` line
is uncommented.

### Conclusion
`final` on a class stops inheritance completely, and `final` on a method stops
only overriding.

---

## Q21. Define interface. With suitable program explain nested interface in java. [Dec2025/Jan2026 Q.5b]

### Definition
An interface is a reference type that holds constants and abstract methods, and
it says what a class must do without saying how. An interface written inside
another class or interface is called a nested interface, and it is used with the
outer name, for example `Outer.Greeting`.

### Points
1. An interface is declared with the keyword `interface`. Its methods are `public` and `abstract` by default.
2. All variables in an interface are `public static final`, even when the keywords are not written.
3. A class `implements` an interface and must give bodies for all its methods.
4. A nested interface is declared inside a class or inside another interface.
5. It is used as `Outer.Greeting`, so the name is qualified by the outer type.
6. A nested interface is implicitly `static`, so it can be used without an object of the outer class.
7. It can be `public`, `protected`, `private` or default, which lets the outer class keep it hidden.
8. A class implements it with `class GreetImpl implements Outer.Greeting`.
9. A class can implement several interfaces at once, which gives multiple inheritance of type.
10. A nested interface is different from an inner class. A `static` nested class needs no outer object, while an inner class needs `outer.new Inner()`.

### Syntax
```java
class Outer {
    interface Greeting { void greet(); }   // nested interface
}
class Impl implements Outer.Greeting { public void greet() { } }
```

### Program
Program: `programs/Q21/NestedInnerClasses.java`

### Output
```
nested interface method implemented
```
Note: the inventory records the output in this summary form. The exact strings
printed are visible in the program source.

### Conclusion
A nested interface groups a small contract inside the class that owns it, and
another class implements it as `Outer.Greeting`.

---

## Q22. Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods. [June/July2024 Q.3b; Dec2024/Jan2025 Q.3a; June/July2025 Q.4b; June/July2025-Makeup Q.3c; Dec2025/Jan2026 Q.4b]

### Definition
A stack is a linear structure that follows LIFO, last in first out. Only the top
element can be removed. The `Stack` class keeps an `int` array of size N, a `top`
index, and the methods push, pop and display.

### Points
1. The constructor `Stack(int n)` decides the maximum size. It creates the array and sets `top = -1`.
2. `top = -1` means the stack is empty, so the first element goes to index 0.
3. `push(value)` first checks for overflow, that is `top == data.length - 1`.
4. If there is space, `top` is increased and the value is stored at `data[top]`.
5. `pop()` first checks for underflow, that is `top == -1`, and returns -1 with a message.
6. Otherwise it returns `data[top]` and then decreases `top`.
7. `display()` prints from `top` down to 0, so the top element appears first.
8. The array and `top` are `private`, so outside code cannot break the stack. This is encapsulation.
9. The size is fixed at creation, so the stack cannot grow. A growable version uses an `ArrayList` or copies into a bigger array.
10. push, pop and peek take O(1) time, while display takes O(n) time.

### Syntax
```java
Stack(int n) { data = new int[n]; top = -1; }
void push(int v) { data[++top] = v; }
int pop() { return data[top--]; }
```

### Program
Program: `programs/Q22/StackDemo.java`

### Output
```
push/pop/display stack trace
```
Note: the inventory records the output in this summary form. The program prints
one line for each push, then the display, then the popped values.

### Conclusion
A fixed size array with a `top` index gives a clean stack in O(1) time for push
and pop.
