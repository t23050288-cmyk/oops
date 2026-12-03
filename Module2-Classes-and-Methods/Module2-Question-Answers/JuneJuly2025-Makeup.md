# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3b Interpret the general form of a class with example.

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

---

## Q.3a Define class, object, new, constructor and garbage collection in Java.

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

---

## Q.3c Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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

---

## Q.4c Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count.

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

---

## Q.4a Define static, final, this keywords and access control in Java.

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

---

## Q.4b Explain method overloading in Java with examples.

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

---

## Q.5b Explain with a java code snippet how inheritance can be prevented?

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

---
