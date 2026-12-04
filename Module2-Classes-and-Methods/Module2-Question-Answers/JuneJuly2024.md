# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2024

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3a Explain method overloading in Java with examples.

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

## Q.3b Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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

## Q.4b Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count.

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

## Q.4a Outline the following keywords with an example: (i) this (ii) static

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

---
