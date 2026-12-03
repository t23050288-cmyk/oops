# JAVA - Module 2 College IMP Questions (with Answers)

> Module 2 covers classes. The 22 questions follow the checked order.
> Each answer has Definition, Points, Syntax, Program and Output. All programs
> are in [programs/](programs/) and were compiled and run. Some outputs are
> short, because the inventory keeps them that way.

---

## Q1. Interpret the general form of a class with example. [Dec2023/Jan2024 Q.3c; June/July2025-Makeup Q.3b]

### Definition
Think of a class as a recipe card in a kitchen. The card has the same parts every
time: name, ingredients, then steps. Java keeps that same order inside a class.
We call that order the general form.

### Points
1. A class starts with a word like `public`, then `class`.
2. The class name starts with a capital letter.
3. The body sits inside a pair of curly braces `{ }`.
4. Instance variables (the data of each object) come first.
5. Each object gets its own copy of those variables.
6. Constructors (the setup code) come next in the body.
7. Methods (the work the object does) come last.
8. `static` members (one copy for the whole class) may be added.
9. No plain statement can sit loose inside the body.
10. A simple class needs data, one constructor and some methods.

```java
class Box {
    double width;                    // data
    Box(double w) { width = w; }     // constructor
    double volume() { return width * width * width; }   // method
}
```

### Syntax
```java
class ClassName { dataType variable; ClassName(parameters) { } returnType methodName(parameters) { } }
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

---

## Q2. Define class, object, new, constructor and garbage collection in Java. [June/July2025-Makeup Q.3a]

### Definition
Think of a class as the recipe of a dish. An object is the actual dish you cook from
that recipe. `new` is the cooking. The constructor adds the ingredients. Garbage
collection throws the dish away when nobody wants it.

### Points
1. Class: the plan. It lists the data and the work.
2. Class: only a plan on paper, so it takes no memory.
3. Object: the thing built from the plan, with its own values.
4. Object: two objects from one class never share values.
5. `new`: asks the JVM (the Java machine) for memory.
6. `new`: then calls the constructor and hands back the address.
7. Constructor: a setup method, same name, no return type.
8. Constructor: runs one time only, when the object is born.
9. Garbage collection: the cleaning job of the JVM.
10. It deletes objects no name points to, so we skip `free()`.

```java
class Student { String name; Student(String n) { name = n; } }
Student s = new Student("Ravi");    // new plus constructor
System.out.println(s.name);         // address used to reach the object
```

### Syntax
```java
ClassName objectName = new ClassName(arguments);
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

---

## Q3. Develop a Java program to create a class 'Employee' with name, designation, empid, basic salary and read()/write(); read and write five employees from main(). [Dec2023/Jan2024 Q.4b]

### Definition
Imagine a shop with five customer forms on one clipboard. One name holds all five
forms, filled the same way. In Java an array of objects is that clipboard.

### Points
1. The class has four fields (data items): name, designation, id, salary.
2. `read(Scanner sc)` keeps all the typing inside the class.
3. `read()` asks in a fixed order: name, designation, id, salary.
4. `write()` prints one row, so the output looks like a table.
5. `main()` makes `Employee[] e = new Employee[5]`.
6. At first the array holds only null (empty) slots.
7. Each slot needs `new Employee()` before `read()` runs.
8. A second loop calls `write()` for all five objects.
9. `private` fields with public methods hide the data.
10. Closing the `Scanner` at the end frees the input.

```java
Employee[] e = new Employee[5];      // five empty slots
e[0] = new Employee();               // make one object
e[0].read(sc);                       // fill it
e[0].write();                        // print it
```

### Syntax
```java
Employee[] e = new Employee[5];   e[i] = new Employee();   e[i].read(sc);   e[i].write();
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

---

## Q4. Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count. [June/July2024 Q.4b; BCS306A11 Q.4b; June/July2025-Makeup Q.4c]

### Definition
Think of a hotel register. Each guest gets one page, filled the same way. A counter
at the desk shows how many guests came in. In Java the class is that register. A
`static` (one copy for all) counter is the desk counter.

### Points
1. All three fields are `private` (hidden from outside code).
2. The no-arg constructor calls `this(0, "Not Assigned", 0.0)`.
3. The three-arg constructor copies each input into its field.
4. `static int count` has one copy for the whole class.
5. The count goes up inside the three-arg constructor.
6. So a default object also adds one to the count.
7. `raiseSalary(percent)` adds `salary * percent / 100` to the pay.
8. `display()` prints id, name and salary on one line.
9. `showCount()` is static, so we call `Employee.showCount()`.
10. A static method cannot touch instance variables (per-object data).

```java
Employee(int id, String name, double s) { this.id = id; this.name = name; salary = s; count++; }
void raiseSalary(double p) { salary = salary + salary * p / 100; }
static void showCount() { System.out.println(count); }
```

### Syntax
```java
Employee(int id, String name, double salary) { }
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

---

## Q5. Define Constructor. Explain two types of constructors with an example. [Dec2025/Jan2026 Q.3a; ModelSet1 Q.3a; Dec2023 Q.4c; BCS306A11 Q.3a]

### Definition
Think of a bus ticket counter. You can buy a ticket with no details, or give your
name and seat. Both tickets come from the same counter, only the details differ. A
constructor is that ticket code. It runs when `new` (the keyword that makes an
object) is used.

### Points
1. A constructor has the same name as its class.
2. It has no return type, not even `void` (empty).
3. `new` calls it once, and nobody calls it by name.
4. Default constructor: takes no inputs and sets fixed starting values.
5. Default constructor: the compiler adds one when you write none.
6. Parameterized constructor: takes inputs and copies them into the fields.
7. Parameterized: two objects can start with different values.
8. Many constructors in one class are overloading (same name, new inputs).
9. It cannot be `static`, `final`, `abstract` or `synchronized`.
10. A child class never inherits the constructor.

```java
Student() { name = "Unknown"; }                    // default
Student(String n, int m) { name = n; marks = m; }  // parameterized
new Student();   new Student("Rita", 85);          // two ways
```

### Syntax
```java
ClassName() { }                            // default
ClassName(dataType p1, dataType p2) { }    // parameterized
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

---

## Q6. What are constructors? Give the types and explain the properties of constructors. [Dec2024/Jan2025 Q.3b]

### Definition
Imagine a form at a bank counter. The form is filled once, when the account opens,
and never again. A constructor is like that form: it runs once, when the object is
born.

### Points
1. The constructor name must match the class name exactly.
2. A written return type turns it into an ordinary method.
3. `new` calls the constructor, not a plain statement.
4. Constructors can be overloaded (same name, different inputs).
5. A child class does not inherit constructors.
6. A constructor cannot be `static`, `final`, `abstract` or `synchronized`.
7. With no constructor written, the compiler adds an empty one.
8. With one constructor written, the compiler adds nothing.
9. `this(...)` must be the first line in the body.
10. A method cannot call a constructor by name.

```java
Account() { this(0, "Unknown", 0.0); }   // jumps to the next one
Account(int no, String name, double bal) { this.no = no; this.name = name; }
Account a = new Account();               // no-arg version runs
```

### Syntax
```java
ClassName() { this(arguments); }    // one constructor calls another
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

---

## Q7. Outline the following keywords with an example: (i) this (ii) static [Dec2023/Jan2024 Q.4a; June/July2024 Q.4a; BCS306A11 Q.3b]

### Definition
Think of a classroom with one board and one class roll. `this` is each student
pointing at themselves. `static` is the one roll that belongs to the whole class. So
a static member is shared by every object.

### Points
1. `this` works only inside a non-static method or constructor.
2. `this.name` picks the field when an input hides it.
3. `this(...)` calls another constructor of the same class.
4. `this` can be passed as an input or returned.
5. A `static` variable (one shared copy) is made once.
6. All objects share that one static variable.
7. A `static` method is called with the class name.
8. A static method cannot use `this` or object variables.
9. `static` suits counters, fixed values and helper methods.
10. The program counts objects inside the constructor.

```java
static int count = 0;                 // one copy for the class
Student(String n) { this.name = n; count++; }
System.out.println(Student.count);    // called with class name
```

### Syntax
```java
this.variable = variable;    static dataType variable;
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

---

## Q8. Explain the use of this keyword in java with an example. [Dec2025/Jan2026 Q.4c; ModelSet1 Q.4c]

### Definition
Think of a name tag that each person wears. When two people are called Ravi, the tag
shows which Ravi is meant. `this` is that tag. It points to the object that is
running the code.

### Points
1. `this` is not allowed inside a static method or block.
2. Use 1: point to a field when an input hides it.
3. Use 2: call another constructor of the same class.
4. Use 3: call a method of the same object.
5. Use 4: return the current object to chain calls.
6. Use 5: pass the current object to another method.
7. `this` is `final` (fixed), so it cannot point elsewhere.
8. The fields of that object can still change.
9. In the program `setSalary()` returns `this`, so calls chain.
10. Clear names come when fields and inputs share a name.

```java
Employee(String name) { this.name = name; }        // field vs input
Employee setSalary(double s) { this.salary = s; return this; }
e.setSalary(35000).display();                      // chaining
```

### Syntax
```java
this.field = field;    this(arguments);    return this;
```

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
Imagine a shop with a locked cash box and a fixed price list. The price list cannot
be changed, and the box opens only for the owner. `final` is the fixed price. Access
control (who may see a member) is who may open each door.

### Points
1. `static` variable: one copy per class, shared by all objects.
2. `static` method: called with the class name, and no `this`.
3. `static` suits constants, counters and helpers like `main()`.
4. `final` variable: once set, the value cannot change.
5. `final` method: a child class cannot replace it.
6. `final` class: no other class can extend it.
7. `static final` makes one class constant, such as `PI`.
8. `this` points to the object that is running the code.
9. Access order, narrow to wide: private, default, protected, public.
10. Public is open everywhere, and private stays inside the class.

```java
static final double PI = 3.14159;    // class constant
private int a;    public int b;      // narrow and wide access
this.radius = radius;                // current object field
```

### Syntax
```java
static final double PI = 3.14159;    private int a;    public int b;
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

---

## Q10. Examine Java Garbage collection mechanism by classifying the 3 generations of Java heap. [Dec2023/Jan2024 Q.3a]

### Definition
Think of a post office with three trays for letters. New letters go in the first
tray. Older ones move to the second, and the oldest go to the third. Java sorts
objects the same way.

### Points
1. An object is garbage when no reference (address) points to it.
2. The JVM (the Java machine) frees memory in groups called generations.
3. Young generation: new objects start in Eden (the first space).
4. When Eden fills up, a minor GC (small clean up) runs.
5. Live objects move to a survivor space, and dead ones go.
6. Each minor GC raises the age of a surviving object.
7. After age 15 the object moves to the old generation.
8. Old generation: long lived objects, cleaned by a slower major GC.
9. Metaspace holds class data and sits outside the heap (object memory).
10. `System.gc()` only asks for a clean up, the JVM decides.

```java
Runtime rt = Runtime.getRuntime();
long used = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
System.gc();                       // only a request
```

### Syntax
```java
System.gc();    // request only, the JVM decides when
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

---

## Q11. Explain the Garbage collection and finalize() method in Java. [June/July2025 Q.3b; Dec2025/Jan2026 Q.3c]

### Definition
Imagine a hotel checkout. The cleaner clears the room after you leave. You may also
leave a note at the desk before you go. `finalize()` is that last note.

### Points
1. An object is cleared when no reference (address) points to it.
2. Setting `ref = null` makes that object ready for clearing.
3. The JVM runs the collector when free memory gets low.
4. `System.gc()` only requests a clean up, it cannot force one.
5. `finalize()` is `protected void finalize()` from the `Object` class.
6. The collector thread calls it, not your code, and once only.
7. There is no promise that `finalize()` ever runs.
8. The call order is not fixed, so output can change.
9. Long work inside `finalize()` delays the removal of the object.
10. It is deprecated (old) from Java 9, so use `close()`.

```java
class Demo {
    protected void finalize() { System.out.println("removed"); }
}
System.gc();                       // only a request
```

### Syntax
```java
protected void finalize() { }    // called by the collector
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

---

## Q12. Explain method overloading in Java with examples. [June/July2024 Q.3a; June/July2025 Q.4a; BCS306A11 Q.3c; June/July2025-Makeup Q.4b]

### Definition
Think of one word, "open". It works for a door, a box and a bottle. The word is the
same, but the action changes with the thing. Java lets one method name do the same
trick.

### Points
1. The number, types or order of inputs must differ.
2. A different return type alone is not overloading.
3. This is compile time polymorphism (the compiler picks the method).
4. Input names do not matter, only count and types.
5. Constructors can be overloaded in the same way.
6. `static` and `private` methods can be overloaded too.
7. `main()` can be overloaded, but the JVM calls `main(String[] args)`.
8. Java widens types, so an `int` can go to a `double`.
9. Two equally good matches make the call unclear and it fails.
10. One clear name for one idea is easier to read.

```java
void show(int a) { }                     // one int
void show(int a, int b) { }              // two ints
void show(double a) { }                  // one double
show(10);   show(10, 20);   show(1.5);   // compiler picks
```

### Syntax
```java
returnType methodName(int a) { }    returnType methodName(int a, int b) { }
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

---

## Q13. Develop a Java program to find area of rectangle, circle, triangle using method overloading. [Dec2023/Jan2024 Q.3b]

### Definition
Imagine one shop counter with three windows. You walk to the window that matches your
work. Java picks the `area()` method by counting the inputs.

### Points
1. One `double` means radius, so the circle formula runs.
2. Two `double` values mean length and breadth, so multiply them.
3. Three `double` values are the sides of a triangle.
4. Heron's formula first needs the half sum `s`.
5. The area is the square root of `s(s-a)(s-b)(s-c)`.
6. `Math.sqrt()` gives the square root and needs no import.
7. All three methods share one name and one return type.
8. The input count decides the method at compile time.
9. So one name replaces `areaCircle`, `areaRect` and `areaTriangle`.
10. Without an exact match, Java tries type widening first.

```java
double area(double r) { return 3.14159 * r * r; }    // circle
double area(double l, double b) { return l * b; }    // rectangle
double s = (a + b + c) / 2;                          // Heron's half sum
ar.area(5);   ar.area(8, 6);                         // compiler picks
```

### Syntax
```java
double area(double r) { }    double area(double length, double breadth) { }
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

---

## Q14. Illustrate with an example program to pass objects as arguments. [Dec2024/Jan2025 Q.4a; BCS306A11 Q.4a]

### Definition
Think of giving a friend the address of your house. The friend goes to the same house
you live in. In Java that address is a reference (the address of an object).

### Points
1. The input type is the class name, such as `Box other`.
2. Only the reference (address) is copied, not the whole object.
3. Field changes inside the method are seen by the caller.
4. Pointing the input at a new object changes nothing outside.
5. A method can take two objects and compare them.
6. A method can also give back an object of the class.
7. `isSame()` compares the volumes of two `Box` objects.
8. `bigger()` gives back the object with the larger volume.
9. `this` means the calling object, `other` means the input.
10. Linked lists and trees use this idea for their nodes.

```java
boolean isSame(Box other) { return this.volume() == other.volume(); }
Box bigger(Box other) { return this.volume() >= other.volume() ? this : other; }
System.out.println(b1.isSame(b2));      // object as input
```

### Syntax
```java
returnType methodName(ClassName other) { }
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

---

## Q15. Define class. Explain call by value and call by reference with an example program. [Dec2025/Jan2026 Q.4a; ModelSet1 Q.4a]

### Definition
Imagine photocopying a page and giving the copy away. Your own page stays the same.
Java always hands over a copy, and for an object the copy is the address.

### Points
1. A class groups data and methods, and `new` makes objects.
2. Call by value: the method gets a copy of the value.
3. Simple types such as `int` and `char` are always copied.
4. `changePrimitive(a)` changes only its copy, so `a` stays 10.
5. Java has no `&` sign and no pointers (raw addresses).
6. For an object, the copied value is a reference (address).
7. `changeObject(num)` changes `n.value`, and the caller sees 110.
8. `reassign(num)` moves the copy, so the caller is unchanged.
9. So Java is always pass by value, even for objects.
10. Arrays act like objects: items can change, the name cannot.

```java
static void changePrimitive(int x) { x = x + 100; }               // copy only
static void changeObject(Number n) { n.value = n.value + 100; }   // same object
changePrimitive(a);   changeObject(num);
```

### Syntax
```java
static void methodName(int x) { }    static void methodName(ClassName n) { }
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

---

## Q16. Define Recursion. Write a recursive program to find factorial. [Dec2025/Jan2026 Q.3b]

### Definition
Think of two mirrors facing each other. Each mirror shows a smaller copy of you,
until the copies get too small. A recursive method calls itself on a smaller input.
It stops at the base case (the stop point).

### Points
1. A recursive method needs a base case, or it never stops.
2. So `n!` is `n` times `(n-1)!`.
3. The base case returns 1 for 0 and 1.
4. Each call keeps its own input on the call stack.
5. The stack unwinds when the base case returns 1.
6. `fact(5)` calls `fact(4)`, then `fact(3)`, down to `fact(1)`.
7. Then 2*1, 3*2, 4*6 and 5*24 give 120.
8. The code stays short and close to the maths.
9. Every waiting call uses memory on the stack.
10. A missing base case throws `StackOverflowError`, so use `long`.

```java
static long fact(int n) {
    if (n <= 1) return 1;          // base case
    return n * fact(n - 1);        // recursive case
}
```

### Syntax
```java
static long fact(int n) { if (n <= 1) return 1; return n * fact(n - 1); }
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

---

## Q17. Define recursion. Write a recursive program to find nth Fibonacci number. [ModelSet1 Q.3b]

### Definition
Imagine a family tree. Each person is the sum of the two above. You walk down the
tree until you reach the two starting people. That is how `fib(n)` works.

### Points
1. Two base cases are needed, since the series has two starts.
2. `fib(0) = 0` and `fib(1) = 1` stop the calls.
3. Each other value is the sum of the two before it.
4. Two recursive calls make a tree, not a straight line.
5. `fib(4)` calls `fib(3)` and `fib(2)`, and each calls more.
6. The same small sums are added again and again.
7. So the time grows about as O(2^n), which is slow.
8. A simple loop does the same job in O(n) time.
9. Memory use is O(n), because of the call stack depth.
10. `int` is fine only for small n, so use `long`.

```java
static int fib(int n) {
    if (n == 0) return 0;               // base case 1
    if (n == 1) return 1;               // base case 2
    return fib(n - 1) + fib(n - 2);     // two calls
}
```

### Syntax
```java
static int fib(int n) { return (n < 2) ? n : fib(n - 1) + fib(n - 2); }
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

---

## Q18. Explain different access specifiers in Java with example program. [Dec2024/Jan2025 Q.4b; June/July2025 Q.3a; ModelSet1 Q.3c]

### Definition
Think of a house with four places. The bedroom, the hall, the garden and the street
let in different people. Access specifiers (who may see a member) are those doors.

### Points
1. `private` works only inside the same class and is strictest.
2. Default (no keyword) works only inside the same package.
3. `protected` adds child classes in other packages.
4. `public` works everywhere and is the loosest level.
5. A top level class can be only `public` or default.
6. Members inside a class can use all four levels.
7. A `private` member is hidden even from a child class.
8. Getter and setter methods give safe access to private data.
9. Narrow to wide: private, default, protected, public.
10. In the program `showAll()` prints the private field from inside.

```java
private int pri = 4;        // same class only
int def = 3;                // same package
protected int pro = 2;      // package and child classes
public int pub = 1;         // everywhere
```

### Syntax
```java
private int a;    int b;    protected int c;    public int d;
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

---

## Q19. List the different uses of final and demonstrate each with the help of code snippets. [Dec2024/Jan2025 Q.6b]

### Definition
Think of a sealed bottle of medicine. Once the seal is on, the content cannot change.
`final` puts that seal on a variable, a method or a class.

### Points
1. `final` variable: once a value is given, it cannot change.
2. A final local variable needs a value before use.
3. A final field is set at declaration or in a constructor.
4. `final` method: a child class cannot override it.
5. `final` class: no other class can extend it.
6. `String` and `Integer` are final for safety.
7. `final` input: the method cannot give it a new value.
8. `static final` is one class constant, such as `PI`.
9. A final reference cannot move, but its object can change.
10. Fixed values also help the compiler and the JVM.

```java
final int MAX = 100;                 // constant
final void show() { }                // cannot be replaced
final class Locked { }               // cannot be extended
```

### Syntax
```java
final int MAX = 100;    final void methodName() { }    final class ClassName { }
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

---

## Q20. Explain with a java code snippet how inheritance can be prevented? [June/July2025-Makeup Q.5b]

### Definition
Imagine a club that gives no membership to new branches. The main club stays alone,
and nobody can open a branch. A `final` class is that club.

### Points
1. `final` before `class` closes the whole class.
2. The general form is `final class ClassName { }`.
3. `class Child extends ClassName` then fails to compile.
4. Objects of a final class can still be made and used.
5. A final class can still extend another class itself.
6. Its methods become fixed, because no one can override them.
7. A `final` method is a second way: the class stays open.
8. Only `private` constructors also block extension, because `super()` fails.
9. Helper classes with only static members are often final.
10. `String` and the wrapper classes are final for safety.

```java
final class Locked { }              // cannot be a parent
// class Child extends Locked { }   // compile error
Locked l = new Locked();            // objects still work
```

### Syntax
```java
final class ClassName { }    // class Child extends ClassName { } fails
```

### Program
Program: `programs/Q20/PreventInheritance.java`

### Output
```
class marked final cannot be extended; compile error shown in comment
```

---

## Q21. Define interface. With suitable program explain nested interface in java. [Dec2025/Jan2026 Q.5b]

### Definition
Think of a job advertisement. It lists the duties, not the person. Any worker who can
do the duties can apply. An interface is that list, and a nested interface sits
inside another list.

### Points
1. The keyword `interface` declares it. Its methods are abstract (no body).
2. All interface variables are `public static final`.
3. A class `implements` the interface and gives every method a body.
4. A nested interface sits inside a class or another interface.
5. Its full name is `Outer.Greeting`, with the outer name first.
6. A nested interface is `static` by default, so skip the object.
7. It can be `public`, `protected`, `private` or default.
8. `class GreetImpl implements Outer.Greeting` uses it.
9. One class can implement several interfaces at once.
10. An inner class needs `outer.new Inner()`, a static one does not.

```java
class Outer {
    interface Greeting { void greet(); }        // nested interface
}
class Impl implements Outer.Greeting { public void greet() { } }
```

### Syntax
```java
class Outer { interface Inner { void methodName(); } }
```

### Program
Program: `programs/Q21/NestedInnerClasses.java`

### Output
```
nested interface method implemented
```

---

## Q22. Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods. [June/July2024 Q.3b; Dec2024/Jan2025 Q.3a; June/July2025 Q.4b; June/July2025-Makeup Q.3c; Dec2025/Jan2026 Q.4b]

### Definition
Think of a plate stack. You add a plate on top and take one from the top. That is
LIFO (last in, first out). A stack class keeps its numbers in that same order.

### Points
1. The constructor `Stack(int n)` sets the size and `top = -1`.
2. An empty stack keeps `top` at -1.
3. `push()` checks overflow first, that is `top == data.length - 1`.
4. Then it raises `top` and stores the value.
5. `pop()` checks underflow, that is `top == -1`.
6. Otherwise it returns `data[top]` and lowers `top`.
7. `display()` prints from `top` down to 0.
8. `private` fields stop outside code from breaking the stack.
9. The size is fixed, so a growable stack needs an `ArrayList`.
10. Push and pop take O(1) time, and display takes O(n).

```java
Stack(int n) { data = new int[n]; top = -1; }
void push(int v) { data[++top] = v; }
int pop() { return data[top--]; }
```

### Syntax
```java
Stack(int n) { data = new int[n]; top = -1; }    int pop() { return data[top--]; }
```

### Program
Program: `programs/Q22/StackDemo.java`

### Output
```
push/pop/display stack trace
```
