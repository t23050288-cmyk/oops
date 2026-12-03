# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2024

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3a Explain method overloading in Java with examples.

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

## Q.3b Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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

## Q.4b Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count.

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

## Q.4a Outline the following keywords with an example: (i) this (ii) static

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

---
