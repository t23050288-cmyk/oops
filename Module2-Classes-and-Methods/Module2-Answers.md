# JAVA - Module 2 College IMP Questions (with Answers)

> Module 2 covers classes. The 22 questions follow the checked order.
> Each answer has Definition, Remember, Points, Syntax, Example and Exam tip.
> The compiled program and its Output sit under each answer. All programs
> are in [programs/](programs/) and were compiled and run.

---

## Q1. Interpret the general form of a class with example. [Dec2023/Jan2024 Q.3c; June/July2025-Makeup Q.3b]

### Definition
A class (a plan) always has the same shape in Java.
That shape is the general form.
Like a recipe card: name on top, then ingredients, then steps.

### Remember
**C-N-B-D** = Class, Name, Body, Data.

### Points
1. **Class** = plan. Write `public` then `class`.
2. **Name** = capital first letter, and it must match the file.
3. **Body** = two curly braces `{ }` hold everything.
4. **Data** = instance variables (per object values) come first.
5. **Copy** = each object keeps its own data copy.
6. **Constructor** = setup code, same name as the class.
7. **Methods** = the work of the object, written last.
8. **Static** = one shared copy for the class, optional.
9. **Loose** = no plain statement may sit in the body.
10. **Minimum** = data, one constructor and some methods.

### Syntax
```java
class ClassName { dataType variable; ClassName(parameters) { } returnType methodName(parameters) { } }
```

### Example
```java
class Box {
    double width;                                      // data first
    Box(double w) { width = w; }                       // constructor next
    double volume() { return width * width * width; }  // method last
}
```

### Exam tip
Write the four parts in order, then the 4-line example. 5 marks in 4 minutes.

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

---

## Q2. Define class, object, new, constructor and garbage collection in Java. [June/July2025-Makeup Q.3a]

### Definition
A class is a plan.
An object is the real thing made from that plan.
Like a recipe (class) and the dish you cook from it (object).

### Remember
**C-N-C-G** = Class, New, Constructor, Garbage.

### Points
1. **Class** = plan. It lists the data and the work.
2. **Class** = no memory. It is only paper until `new`.
3. **Object** = real copy. Each object keeps its own values.
4. **Object** = separate. Two objects never share values.
5. **new** = asks the JVM (the Java machine) for memory.
6. **new** = then calls the constructor, and gives back the address.
7. **Constructor** = setup code. Same name as class, no return type.
8. **Constructor** = runs once, when the object is born.
9. **Garbage collection** = the JVM's cleaning job, so no `free()`.
10. **Garbage collection** = deletes objects that no name points to.

### Syntax
```java
ClassName ref = new ClassName(arguments);
```

### Example
```java
class Student {
    String name;
    Student(String n) { name = n; }   // constructor
}
Student s = new Student("Ravi");      // new + constructor
```

### Exam tip
Write the 5 words, give one line each, then the 4-line example. 10 marks in 8 minutes.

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

---

## Q3. Develop a Java program to create a class 'Employee' with name, designation, empid, basic salary and read()/write(); read and write five employees from main(). [Dec2023/Jan2024 Q.4b]

### Definition
An array of objects is one name that holds many objects.
Each slot holds one object.
Like five forms on one shop clipboard, all filled the same way.

### Remember
**C-F-R-W** = Class, Fields, Read, Write.

### Points
1. **Class** = plan with four fields (data items).
2. **Fields** = name, designation, id and salary, read in that order.
3. **Read** = one method takes input for one object.
4. **Write** = one method prints one object row.
5. **Array** = five slots, `new Employee[5]`.
6. **Empty** = slots start as null (no object yet).
7. **Build** = each slot needs `new Employee()` first.
8. **Loop** = one loop reads, a second loop prints.
9. **Private** = fields hidden, so outside code cannot break them.
10. **Close** = close the `Scanner` (input reader) at the end.

### Syntax
```java
Employee[] e = new Employee[5]; e[i] = new Employee(); e[i].read(sc); e[i].write();
```

### Example
```java
Employee[] e = new Employee[5];       // five empty slots
for (int i = 0; i < 5; i++) {
    e[i] = new Employee();            // build the object
    e[i].read(sc);                    // fill it
    e[i].write();                     // print it
}
```

### Exam tip
Write the class with read and write first, then the two loops. 8 marks in 7 minutes.

### Program
Program: `programs/Q3/EmployeeReadWrite.java`

### Output
```
EmpID  Name   Designation  BasicSalary
101 Ravi Programmer 45000.0
...
105 Kiran Developer 61000.0
```

---

## Q4. Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count. [June/July2024 Q.4b; BCS306A11 Q.4b; June/July2025-Makeup Q.4c]

### Definition
A class (a plan) holds the data and the work for one kind of object.
A `static` (one copy for all) counter belongs to the class.
Like a hotel register, with one desk counter for all guests.

### Remember
**F-N-T-S** = Fields, No-arg, Three-arg, Static.

### Points
1. **Fields** = id, name and salary, all `private` (hidden).
2. **No-arg** = constructor calls `this(0, "Not Assigned", 0.0)`.
3. **Three-arg** = constructor copies each input into its field.
4. **Static** = `count` has one copy for the whole class.
5. **Count** = goes up inside the three-arg constructor.
6. **Default** = a no-arg object also adds one to the count.
7. **Raise** = `raiseSalary(p)` adds `salary * p / 100`.
8. **Display** = prints id, name and salary on one line.
9. **Class-name** = we call `Employee.showCount()` with the class name.
10. **Instance** = a static method cannot touch per object data.

### Syntax
```java
Employee(int id, String name, double salary) { }    static void showCount() { }
```

### Example
```java
Employee(int id, String name, double s) { this.id = id; this.name = name; salary = s; count++; }
void raiseSalary(double p) { salary = salary + salary * p / 100; }
static void showCount() { System.out.println("Count = " + count); }
```

### Exam tip
Write the fields and both constructors first, then raise and count. 10 marks in 8 minutes.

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

---

## Q5. Define Constructor. Explain two types of constructors with an example. [Dec2025/Jan2026 Q.3a; ModelSet1 Q.3a; Dec2023 Q.4c; BCS306A11 Q.3a]

### Definition
A constructor (setup code) runs when `new` (the making keyword) builds an object.
It gives the fresh object its first values.
Like a bus ticket counter: one ticket with no details, one with name and seat.

### Remember
**N-R-O-D** = Name, Return, Once, Default.

### Points
1. **Name** = same as the class, exactly.
2. **Return** = none, not even `void` (empty).
3. **Once** = `new` calls it one time only.
4. **Default** = no inputs, fixed starting values.
5. **Compiler** = adds the default one when you write none.
6. **Parameterized** = takes inputs, copies them into fields.
7. **Different** = two objects can start with other values.
8. **Overloading** = many constructors, same name, new inputs.
9. **Banned** = cannot be `static`, `final`, `abstract` or `synchronized`.
10. **Inherit** = a child class never gets the parent constructor.

### Syntax
```java
ClassName() { }    ClassName(dataType p1, dataType p2) { }
```

### Example
```java
Student() { name = "Unknown"; }                    // default
Student(String n, int m) { name = n; marks = m; }  // parameterized
Student a = new Student();
Student b = new Student("Rita", 85);
```

### Exam tip
Write the definition and the two types first, then the 4-line example. 8 marks in 6 minutes.

### Program
Program: `programs/Q5/ConstructorTypes.java`

### Output
```
Default constructor called
Parameterized constructor called
Unknown 0
Rita 85
```

---

## Q6. What are constructors? Give the types and explain the properties of constructors. [Dec2024/Jan2025 Q.3b]

### Definition
A constructor (setup code) is a form filled once, when the object is born.
It never runs again for that same object.
Like a bank account form: filled at opening, then filed away.

### Remember
**M-R-N-O** = Match, Return, New, Overload.

### Points
1. **Match** = name must equal the class name.
2. **Return** = a written return type makes it a method.
3. **New** = `new` calls it, never a plain statement.
4. **Overload** = same name with different inputs is allowed.
5. **Inherit** = a child class does not get constructors.
6. **Banned** = not `static`, `final`, `abstract` or `synchronized`.
7. **Empty** = compiler adds an empty one when none is written.
8. **Silent** = with one written, the compiler adds none.
9. **First** = `this(...)` must be the first line.
10. **No-call** = a method cannot call a constructor by name.

### Syntax
```java
ClassName() { this(arguments); }    ClassName(int a) { }
```

### Example
```java
Account() { this(0, "Unknown"); }        // calls the next one
Account(int no, String name) { this.no = no; this.name = name; }
Account a = new Account();               // no-arg version runs
```

### Exam tip
Write the definition, the two types, then ten properties as one-liners. 8 marks in 7 minutes.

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

---

## Q7. Outline the following keywords with an example: (i) this (ii) static [Dec2023/Jan2024 Q.4a; June/July2024 Q.4a; BCS306A11 Q.3b]

### Definition
`this` (the current object) points at the object running the code.
`static` (one shared copy) belongs to the class, not one object.
Like each student (this) and the one class roll (static).

### Remember
**T-F-C-P** = This, Field, Chain, Pass.

### Points
1. **This** = points at the object running the code.
2. **Field** = `this.name` picks the field when input hides it.
3. **Chain** = `this(...)` calls another constructor of the class.
4. **Pass** = `this` can be sent or returned.
5. **Static** = one shared copy for the whole class.
6. **Shared** = all objects see the same static value.
7. **Class-name** = `Student.count` is the call.
8. **No-this** = a static method cannot use `this` or object data.
9. **Uses** = counters, fixed values and helper methods.
10. **Counter** = the program counts objects inside the constructor.

### Syntax
```java
this.variable = variable;    static dataType variable;
```

### Example
```java
static int count = 0;                    // one copy for the class
Student(String n) { this.name = n; count++; }
System.out.println(Student.count);       // called with the class name
```

### Exam tip
Write both keywords with one line each, then the counter example. 6 marks in 5 minutes.

### Program
Program: `programs/Q7/ThisStaticKeywords.java`

### Output
```
Name = Ravi
Name = Anita
Total students = 2
count using class name = 2
```

---

## Q8. Explain the use of this keyword in java with an example. [Dec2025/Jan2026 Q.4c; ModelSet1 Q.4c]

### Definition
`this` (the current object) points at the object running the code.
It lets an object talk about itself.
Like a name tag: two people named Ravi, one tag each.

### Remember
**T-S-F-C** = This, Static-ban, Field, Chain.

### Points
1. **This** = the object that is running the code.
2. **Static-ban** = `this` is not allowed in a static method.
3. **Field** = `this.name` separates the field from the input.
4. **Chain** = `this(...)` calls another constructor.
5. **Method** = `this.show()` calls a method of the same object.
6. **Return** = `return this` gives back the object.
7. **Pass** = `this` can be an input to another method.
8. **Fixed** = `this` is `final` (fixed), so it cannot move.
9. **Fields-change** = the object's fields can still change.
10. **Chaining** = `setSalary()` returns `this`, so calls chain.

### Syntax
```java
this.field = field;    this(arguments);    return this;
```

### Example
```java
Employee(String name) { this.name = name; }        // field vs input
Employee setSalary(double s) { this.salary = s; return this; }
e.setSalary(35000).display();                      // chaining
```

### Exam tip
Write the five uses as a numbered list first, then the chaining example. 6 marks in 5 minutes.

### Program
Program: `programs/Q8/ThisKeywordDemo.java`

### Output
```
Not Assigned 0.0
Ravi 30000.0
Ravi 35000.0
```

---

## Q9. Define static, final, this keywords and access control in Java. [June/July2025-Makeup Q.4a]

### Definition
`final` (locked) stops a change, and access control (who may see) sets the doors.
`static` is one copy for all, and `this` is the current object.
Like a shop with a fixed price list and a locked cash box.

### Remember
**S-S-F-L** = Static, Shared, Final, Locked.

### Points
1. **Static** = one copy per class, shared by all objects.
2. **Shared** = static suits constants, counters and helpers like `main()`.
3. **Final** = value locked once, it cannot change.
4. **Locked** = a final method cannot be replaced by a child.
5. **Sealed** = a final class cannot be extended.
6. **Constant** = `static final` gives one class value, like `PI`.
7. **This** = points at the object running the code.
8. **Order** = private, default, protected, public, narrow to wide.
9. **Open** = public is seen everywhere, private only inside.
10. **Hidden** = private members stay inside the class.

### Syntax
```java
static final double PI = 3.14159;    private int a;    public int b;
```

### Example
```java
static final double PI = 3.14159;    // class constant
private int a;    public int b;      // narrow and wide
this.radius = radius;                // current object field
```

### Exam tip
Write the four words with one line each, then the three snippets. 8 marks in 6 minutes.

### Program
Program: `programs/Q9/StaticFinalThisDemo.java`

### Output
```
Area 1 = 78.53975
Area 2 = 153.93791
PI = 3.14159
Objects created = 2
```

---

## Q10. Examine Java Garbage collection mechanism by classifying the 3 generations of Java heap. [Dec2023/Jan2024 Q.3a]

### Definition
The heap (object memory) is split into three generations.
The JVM (the Java machine) cleans each generation in its own way.
Like a post office with three trays: new, older, oldest.

### Remember
**G-G-Y-M** = Garbage, Generations, Young, Minor.

### Points
1. **Garbage** = an object that no reference (address) points to.
2. **Generations** = the JVM (Java machine) cleans in groups.
3. **Young** = new objects start in Eden (the first space).
4. **Minor** = a small clean up runs when Eden fills.
5. **Survivor** = live objects move there, dead ones go.
6. **Age** = each minor clean up raises a survivor's age.
7. **Old** = after age 15 the object moves to old space.
8. **Major** = a slow clean up clears the old generation.
9. **Metaspace** = class data, and it sits outside the heap.
10. **Request** = `System.gc()` only asks, the JVM decides.

### Syntax
```java
System.gc();    // request only, the JVM decides when
```

### Example
```java
Runtime rt = Runtime.getRuntime();                        // memory tool
long used = (rt.totalMemory() - rt.freeMemory()) / 1048576;
System.gc();                                              // request only
```

### Exam tip
Draw the three trays first, then the memory snippet. 8 marks in 6 minutes.

### Program
Program: `programs/Q10/GarbageGenerations.java`

### Output
```
Used memory at start = 19 MB
After 20000 short lived objects = 19 MB
After 20000 long lived objects = 27 MB
After System.gc() = 16 MB
```

---

## Q11. Explain the Garbage collection and finalize() method in Java. [June/July2025 Q.3b; Dec2025/Jan2026 Q.3c]

### Definition
Garbage collection (automatic clean up) frees objects that no name points to.
`finalize()` (the last note) runs once before that clean up.
Like a hotel checkout: the cleaner clears the room after you leave.

### Remember
**G-N-L-R** = Garbage, Null, Low-memory, Request.

### Points
1. **Garbage** = object with no reference (address) pointing to it.
2. **Null** = `ref = null` makes that object ready for clearing.
3. **Low-memory** = the JVM runs the collector when memory is low.
4. **Request** = `System.gc()` asks only, it cannot force.
5. **Finalize** = `protected void finalize()` comes from the `Object` class.
6. **Thread** = the collector thread calls it, once only.
7. **Promise** = none, `finalize()` may never run.
8. **Order** = not fixed, so the output can change.
9. **Delay** = long work inside it holds the object back.
10. **Deprecated** = old from Java 9, so use `close()`.

### Syntax
```java
protected void finalize() { }    // called by the collector
```

### Example
```java
class Demo {
    protected void finalize() { System.out.println("removed"); }
}
System.gc();                          // request only
```

### Exam tip
Write garbage collection in five points first, then finalize in five. 6 marks in 6 minutes.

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

---

## Q12. Explain method overloading in Java with examples. [June/July2024 Q.3a; June/July2025 Q.4a; BCS306A11 Q.3c; June/July2025-Makeup Q.4b]

### Definition
Overloading (one name, many forms) gives one method name to many jobs.
The inputs decide which job runs.
Like the word open for a door, a box and a bottle.

### Remember
**S-I-R-C** = Same-name, Inputs, Return-only, Compile-time.

### Points
1. **Same-name** = one name, many forms in one class.
2. **Inputs** = number, types or order must differ.
3. **Return-only** = a different return type alone is not enough.
4. **Compile-time** = the compiler picks the method, so it is fixed early.
5. **Names** = input names do not matter, only count and types.
6. **Constructors** = can be overloaded in the same way.
7. **Static-private** = `static` and `private` methods can be overloaded too.
8. **Main** = `main()` can be overloaded, the JVM uses `main(String[] args)`.
9. **Widening** = an `int` can go to a `double` if needed.
10. **Unclear** = two equal matches make the call fail.

### Syntax
```java
returnType methodName(int a) { }    returnType methodName(int a, int b) { }
```

### Example
```java
void show(int a) { }                 // one int
void show(int a, int b) { }          // two ints
void show(double a) { }              // one double
show(10);   show(10, 20);   show(1.5);
```

### Exam tip
Write the definition and the three rules first, then the four calls. 8 marks in 6 minutes.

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

---

## Q13. Develop a Java program to find area of rectangle, circle, triangle using method overloading. [Dec2023/Jan2024 Q.3b]

### Definition
Overloading (one name, many forms) lets one `area()` name serve three shapes.
The input count decides which shape runs.
Like one shop counter with three windows.

### Remember
**O-T-T-H** = One, Two, Three, Heron.

### Points
1. **One** = one `double` input means radius, so circle.
2. **Two** = two `double` inputs mean length and breadth.
3. **Three** = three inputs are the sides of a triangle.
4. **Heron** = the triangle formula, it needs the half sum `s`.
5. **Sqrt** = `Math.sqrt()` gives the square root, no import needed.
6. **Shared-name** = all three methods use the name `area()`.
7. **Count** = the input count picks the method at compile time.
8. **Replace** = one name replaces `areaCircle` and two more.
9. **Widening** = without an exact match, Java widens the type.
10. **Shape** = the shape is chosen by how many numbers you pass.

### Syntax
```java
double area(double r) { }    double area(double length, double breadth) { }
```

### Example
```java
double area(double r) { return 3.14159 * r * r; }   // circle
double area(double l, double b) { return l * b; }   // rectangle
double s = (a + b + c) / 2;                         // Heron half sum
ar.area(5);   ar.area(8, 6);   ar.area(3, 4, 5);
```

### Exam tip
Write the three methods first, then main with three calls. 8 marks in 7 minutes.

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

---

## Q14. Illustrate with an example program to pass objects as arguments. [Dec2024/Jan2025 Q.4a; BCS306A11 Q.4a]

### Definition
A method input can be an object, and only its reference (address) is copied.
The method then works on the same object.
Like giving a friend the address of your house.

### Remember
**T-A-C-R** = Type, Address, Changes, Repoint.

### Points
1. **Type** = the input type is the class name, `Box other`.
2. **Address** = only the reference (address) is copied.
3. **Changes** = field changes inside the method are seen outside.
4. **Repoint** = a new object inside the method changes nothing outside.
5. **Compare** = a method can take two objects and compare them.
6. **Return** = a method can also give back an object.
7. **Same** = `isSame()` compares the volumes of two boxes.
8. **Bigger** = `bigger()` returns the object with the larger volume.
9. **This-other** = `this` is the caller, `other` is the input.
10. **Nodes** = linked lists and trees use this for their nodes.

### Syntax
```java
returnType methodName(ClassName other) { }
```

### Example
```java
boolean isSame(Box other) { return this.volume() == other.volume(); }
Box bigger(Box other) { return this.volume() >= other.volume() ? this : other; }
System.out.println(b1.isSame(b2));      // object as input
```

### Exam tip
Write the class with one object method first, then main. 6 marks in 6 minutes.

### Program
Program: `programs/Q14/ObjectAsParameter.java`

### Output
```
Volume of b1 = 120.0
Volume of b2 = 120.0
b1 and b2 have same volume: true
Bigger box volume = 120.0
```

---

## Q15. Define class. Explain call by value and call by reference with an example program. [Dec2025/Jan2026 Q.4a; ModelSet1 Q.4a]

### Definition
A class (a plan) groups data and methods, and `new` builds objects from it.
Java always passes a copy of the value.
Like photocopying a page: your own page never changes.

### Remember
**C-C-S-N** = Class, Copy, Simple, No-pointers.

### Points
1. **Class** = groups data and methods, `new` makes objects.
2. **Copy** = the method always gets a copy of the value.
3. **Simple** = `int` and `char` are copied, so the caller keeps 10.
4. **No-pointers** = Java has no `&` sign and no raw addresses.
5. **Reference** = for an object, the copied value is the address.
6. **Object-change** = `changeObject(num)` changes `n.value`, the caller sees 110.
7. **Repoint** = `reassign(num)` moves the copy only.
8. **Always-value** = Java is always pass by value, even for objects.
9. **Arrays** = act like objects, items change but the name cannot.
10. **Swap** = a method cannot swap two caller variables.

### Syntax
```java
static void methodName(int x) { }    static void methodName(ClassName n) { }
```

### Example
```java
static void changePrimitive(int x) { x = x + 100; }              // copy only
static void changeObject(Number n) { n.value = n.value + 100; }  // same object
changePrimitive(a);        // a stays 10
changeObject(num);         // num.value becomes 110
```

### Exam tip
Write the class definition first, then the two cases with outputs. 10 marks in 8 minutes.

### Program
Program: `programs/Q15/CallByValueReference.java`

### Output
```
Inside method, x = 110
After method, a = 10
After changeObject, value = 110
After reassign, value = 110
```

---

## Q16. Define Recursion. Write a recursive program to find factorial. [Dec2025/Jan2026 Q.3b]

### Definition
Recursion (a method calling itself) solves a small copy of the same problem.
It stops at the base case (the stop point).
Like two mirrors facing each other.

### Remember
**R-B-S-F** = Recursion, Base, Smaller, Formula.

### Points
1. **Recursion** = a method that calls itself.
2. **Base** = the stop point, it returns 1 for 0 and 1.
3. **Smaller** = each call gets a smaller input, `n-1`.
4. **Formula** = `n!` is `n` times `(n-1)!`.
5. **Stack** = each waiting call keeps its own input in memory.
6. **Unwind** = the stack returns values when the base case hits.
7. **Chain** = `fact(5)` goes down to `fact(1)`, then 120 comes back.
8. **Short** = the code stays close to the maths.
9. **Cost** = every waiting call uses stack memory.
10. **Overflow** = a missing base case throws `StackOverflowError`, so use `long`.

### Syntax
```java
static long fact(int n) { if (n <= 1) return 1; return n * fact(n - 1); }
```

### Example
```java
static long fact(int n) {
    if (n <= 1) return 1;          // base case
    return n * fact(n - 1);        // recursive case
}
```

### Exam tip
Write the definition and base case first, then the four-line method. 6 marks in 5 minutes.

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

---

## Q17. Define recursion. Write a recursive program to find nth Fibonacci number. [ModelSet1 Q.3b]

### Definition
Recursion (a method calling itself) solves a small copy of the same problem.
Each answer is the sum of two smaller answers.
Like a family tree: each person is the sum of the two above.

### Remember
**R-T-S-T** = Recursion, Two-base, Sum, Tree.

### Points
1. **Recursion** = a method that calls itself.
2. **Two-base** = two stops, `fib(0)=0` and `fib(1)=1`.
3. **Sum** = each other value is the sum of the two before.
4. **Tree** = two calls make a tree, not a straight line.
5. **Repeat** = the same small sums are added again and again.
6. **Slow** = time grows about O(2^n), which doubles the work.
7. **Loop** = a simple loop does the same job in O(n).
8. **Memory** = O(n) stack depth, from the waiting calls.
9. **Type** = `int` is fine only for small n, so use `long`.
10. **Trace** = `fib(4)` calls `fib(3)` and `fib(2)`, and each calls more.

### Syntax
```java
static int fib(int n) { return (n < 2) ? n : fib(n - 1) + fib(n - 2); }
```

### Example
```java
static int fib(int n) {
    if (n == 0) return 0;               // base case 1
    if (n == 1) return 1;               // base case 2
    return fib(n - 1) + fib(n - 2);     // two calls
}
```

### Exam tip
Write the definition and the two base cases first, then the method. 6 marks in 5 minutes.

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

---

## Q18. Explain different access specifiers in Java with example program. [Dec2024/Jan2025 Q.4b; June/July2025 Q.3a; ModelSet1 Q.3c]

### Definition
Access specifiers (who may see a member) decide who can read a field or method.
A `package` (a folder of classes) is one of the four levels.
Like a house with four doors: bedroom, hall, garden, street.

### Remember
**P-D-P-P** = Private, Default, Protected, Public.

### Points
1. **Private** = same class only, the strictest door.
2. **Default** = no keyword, same package (folder of classes) only.
3. **Protected** = package plus child classes in other packages.
4. **Public** = seen everywhere, the loosest door.
5. **Class-level** = a top class can be only public or default.
6. **Members** = inside a class, all four levels work.
7. **Child** = a private member is hidden even from a child class.
8. **Getters** = get and set methods give safe access to private data.
9. **Order** = private, default, protected, public, narrow to wide.
10. **Inside** = `showAll()` prints the private field from inside.

### Syntax
```java
private int a;    int b;    protected int c;    public int d;
```

### Example
```java
private int pri = 4;        // same class only
int def = 3;                // same package
protected int pro = 2;      // package and child classes
public int pub = 1;         // everywhere
```

### Exam tip
Write the four levels as a table first, then the four fields. 8 marks in 6 minutes.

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

---

## Q19. List the different uses of final and demonstrate each with the help of code snippets. [Dec2024/Jan2025 Q.6b]

### Definition
`final` (locked) stops a change on a variable, a method or a class.
The lock is set once and stays.
Like a sealed medicine bottle.

### Remember
**V-L-F-M** = Variable, Local, Field, Method.

### Points
1. **Variable** = value fixed once, it cannot change.
2. **Local** = a final local needs a value before use.
3. **Field** = set at declaration or inside a constructor.
4. **Method** = a child class cannot override it.
5. **Class** = no other class can extend it.
6. **Safety** = `String` and `Integer` are final.
7. **Input** = a final input cannot get a new value.
8. **Constant** = `static final` gives one class value, like `PI`.
9. **Reference** = a final reference cannot move, its object can change.
10. **Speed** = fixed values help the compiler and the JVM.

### Syntax
```java
final int MAX = 100;    final void methodName() { }    final class ClassName { }
```

### Example
```java
final int MAX = 100;                 // constant
final void show() { }                // cannot be replaced
final class Locked { }               // cannot be extended
```

### Exam tip
Write the three uses as headings first, then one snippet each. 6 marks in 5 minutes.

### Program
Program: `programs/Q19/FinalUses.java`

### Output
```
final variable MAX = 100
static final PI = 3.14159
final method called, cannot be overridden
final class used, cannot be extended
```

---

## Q20. Explain with a java code snippet how inheritance can be prevented? [June/July2025-Makeup Q.5b]

### Definition
A `final` class (locked class) cannot be a parent.
No class can extend it.
Like a club that gives no membership to branches.

### Remember
**F-F-E-O** = Final, Form, Error, Objects.

### Points
1. **Final** = `final` before `class` closes the whole class.
2. **Form** = the general shape is `final class Name { }`.
3. **Error** = `class Child extends Name` then fails to compile.
4. **Objects** = a final class can still make and use objects.
5. **Parent** = a final class can still extend another class.
6. **Fixed** = its methods cannot be overridden by anyone.
7. **Method-way** = a `final` method is the second way.
8. **Private-constructor** = only private constructors also block extension.
9. **Helper** = classes with only static members are often final.
10. **Java** = `String` and the wrapper classes are final.

### Syntax
```java
final class ClassName { }    // class Child extends ClassName { } fails
```

### Example
```java
final class Locked { }              // cannot be a parent
// class Child extends Locked { }   // compile error
Locked l = new Locked();            // objects still work
```

### Exam tip
Write the final class snippet first, then one line on the compile error. 5 marks in 4 minutes.

### Program
Program: `programs/Q20/PreventInheritance.java`

### Output
```
class marked final cannot be extended; compile error shown in comment
```

---

## Q21. Define interface. With suitable program explain nested interface in java. [Dec2025/Jan2026 Q.5b]

### Definition
An interface (a duty list) holds method names with no bodies.
A nested interface sits inside a class or another interface.
Like a job advertisement that lists duties, not the person.

### Remember
**I-A-C-I** = Interface, Abstract, Constants, Implements.

### Points
1. **Interface** = a duty list, methods with no body.
2. **Abstract** = every method is abstract (body missing) by default.
3. **Constants** = all interface variables are `public static final`.
4. **Implements** = a class `implements` it and writes every body.
5. **Nested** = an interface inside a class or another interface.
6. **Full-name** = `Outer.Greeting`, with the outer name first.
7. **Static** = a nested interface is static by default.
8. **Access** = it can be public, protected, private or default.
9. **Many** = one class can implement several interfaces.
10. **Inner** = `outer.new Inner()` for inner, nothing for static.

### Syntax
```java
class Outer { interface Inner { void methodName(); } }
```

### Example
```java
class Outer {
    interface Greeting { void greet(); }        // nested interface
}
class Impl implements Outer.Greeting { public void greet() { } }
```

### Exam tip
Write the interface definition first, then the nested snippet. 6 marks in 6 minutes.

### Program
Program: `programs/Q21/NestedInnerClasses.java`

### Output
```
nested interface method implemented
```

---

## Q22. Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods. [June/July2024 Q.3b; Dec2024/Jan2025 Q.3a; June/July2025 Q.4b; June/July2025-Makeup Q.3c; Dec2025/Jan2026 Q.4b]

### Definition
A stack (a pile of plates) follows LIFO: last in, first out.
Push adds on top and pop removes from the top.
Like a pile of plates in a canteen.

### Remember
**C-E-P-S** = Constructor, Empty, Push, Store.

### Points
1. **Constructor** = `Stack(int n)` sets the size and `top = -1`.
2. **Empty** = an empty stack keeps `top` at -1.
3. **Push** = checks overflow first, `top == data.length - 1`.
4. **Store** = then raises `top` and saves the value.
5. **Pop** = checks underflow first, `top == -1`.
6. **Return** = otherwise gives `data[top]` and lowers `top`.
7. **Display** = prints from `top` down to 0.
8. **Private** = fields hidden, so outside code cannot break it.
9. **Fixed** = size is fixed, a growable stack needs `ArrayList`.
10. **Fast** = push and pop take O(1) time, display O(n).

### Syntax
```java
Stack(int n) { data = new int[n]; top = -1; }    int pop() { return data[top--]; }
```

### Example
```java
Stack(int n) { data = new int[n]; top = -1; }
void push(int v) { data[++top] = v; }
int pop() { return data[top--]; }
```

### Exam tip
Write the constructor and the fields first, then push, pop and display. 10 marks in 8 minutes.

### Program
Program: `programs/Q22/StackDemo.java`

### Output
```
push/pop/display stack trace
```
