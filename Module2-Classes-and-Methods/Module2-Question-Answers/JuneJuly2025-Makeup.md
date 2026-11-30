# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3b Interpret the general form of a class with example.

### Definition
A class is a template for objects. It keeps data and the methods that work on that data. The general form is the fixed order of the parts of a class.

### Points
1. A class starts with a modifier, then the word `class`.
2. The class name starts with a capital letter.
3. The body sits inside a pair of curly braces.
4. Instance variables (object data) come first in the body.
5. Each object gets its own copy of those variables.
6. Constructors come next and set up the new object.
7. Methods come last and do the work of the object.
8. Static members (one copy per class) may also be added.
9. No plain statement can sit directly inside the body.
10. A simple class needs variables, a constructor and methods.

```java
class Box {
    double width;                        // data member
    Box(double w) { width = w; }         // constructor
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
A class is a plan for objects. An object is a real copy of that plan in memory. `new` builds it, a constructor sets it up, and garbage collection clears it.

### Points
1. Class: a template that decides the data and the methods.
2. Class: a logical idea only, so it takes no memory itself.
3. Object: a real copy with its own values for the variables.
4. Object: two objects of one class are always separate.
5. `new`: gives memory for the object on the heap (object area).
6. `new`: then calls the constructor and returns a reference.
7. Constructor: same name as the class and no return type.
8. Constructor: runs once at creation and can be overloaded.
9. Garbage collection: the JVM (Java Virtual Machine) frees unused objects.
10. So the programmer never calls `free()` as in C.

```java
class Student { String name; Student(String n) { name = n; } }
Student s = new Student("Ravi");    // new plus constructor
System.out.println(s.name);         // reference used
```

### Syntax
```java
ClassName reference = new ClassName(arguments);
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
Stacks use LIFO. LIFO means last in, first out. The class keeps an `int` array and a `top` index.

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
This class keeps its data private. Two constructors set up a full record or a blank one. A `static` counter reports how many objects exist.

### Points
1. All three fields are `private`, so outside code cannot change them.
2. The no-arg constructor calls `this(0, "Not Assigned", 0.0)`.
3. The three-arg constructor copies each argument into its field.
4. `static int count` has one copy for the whole class.
5. The count rises inside the three-arg constructor.
6. So a default object also adds one to the count.
7. `raiseSalary(percent)` adds `salary * percent / 100` to the salary.
8. `display()` prints id, name and salary in one line.
9. `showCount()` is static, so it is called as `Employee.showCount()`.
10. A static method cannot use instance variables directly.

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
`static` makes a member belong to the class. `final` makes a value fixed. `this` points to the current object, and access control limits who sees it.

### Points
1. `static` variable: one copy per class, shared by all objects.
2. `static` method: called with the class name and no `this`.
3. `static` suits constants, counters and utility methods like `main()`.
4. `final` variable: once set, the value cannot change.
5. `final` method: a subclass cannot override it.
6. `final` class: no other class can extend it.
7. `static final` makes a class level constant such as `PI`.
8. `this` points to the current object of the call.
9. Access control from narrow to wide: private, default, protected, public.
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
Overloading means one method name. The class has several methods with that name. Each copy takes a different parameter list, and the compiler picks one.

### Points
1. The parameter number, types or order must differ.
2. A different return type alone is not overloading.
3. This is compile time polymorphism (static binding).
4. Parameter names do not matter, only count and types.
5. Constructors can be overloaded in the same way.
6. `static` and `private` methods can be overloaded too.
7. `main()` can be overloaded, but the JVM calls `main(String[] args)`.
8. Java promotes types, so an `int` can go to a `double`.
9. Two equally good matches make the call ambiguous and fail.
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
Inheritance is prevented by marking the class as `final`. A final class cannot be extended by any other class. If a subclass is written anyway, the compiler reports an error.

### Points
1. `final` before `class` closes the whole class.
2. The general form is `final class ClassName { }`.
3. `class Child extends ClassName` then fails to compile.
4. Objects of a final class can still be created and used.
5. A final class can still extend another class itself.
6. All its methods become effectively final, because no one can override.
7. A `final` method is a second way: the class stays open.
8. Only `private` constructors also block extension, because `super()` fails.
9. Utility classes with only static members are often final.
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
