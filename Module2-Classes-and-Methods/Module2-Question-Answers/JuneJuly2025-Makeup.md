# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3b Interpret the general form of a class with example.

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

---

## Q.3a Define class, object, new, constructor and garbage collection in Java.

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

---

## Q.3c Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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

---

## Q.4c Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count.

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

---

## Q.4a Define static, final, this keywords and access control in Java.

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

---

## Q.4b Explain method overloading in Java with examples.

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

---

## Q.5b Explain with a java code snippet how inheritance can be prevented?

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

---
