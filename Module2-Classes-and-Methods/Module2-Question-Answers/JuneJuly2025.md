# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2025

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3b Explain the Garbage collection and finalize() method in Java.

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

---

## Q.3a Explain different access specifiers in Java with example program.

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

---

## Q.4a Explain method overloading in Java with examples.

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

## Q.4b Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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
