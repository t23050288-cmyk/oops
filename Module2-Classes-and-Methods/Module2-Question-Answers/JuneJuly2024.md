# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2024

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3a Explain method overloading in Java with examples.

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

---

## Q.3b Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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

---

## Q.4b Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count.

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

---

## Q.4a Outline the following keywords with an example: (i) this (ii) static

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

---
