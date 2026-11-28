# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2025-Makeup

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3b Interpret the general form of a class with example.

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

---

## Q.3a Define class, object, new, constructor and garbage collection in Java.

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

---

## Q.3c Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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

## Q.4c Design a class "Employee" with ID, Name, Salary, suitable constructors, raise-salary method, static method showing object count.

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

## Q.4a Define static, final, this keywords and access control in Java.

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

---

## Q.4b Explain method overloading in Java with examples.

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

## Q.5b Explain with a java code snippet how inheritance can be prevented?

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

---
