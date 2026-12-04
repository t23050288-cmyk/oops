# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2025

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3b Explain the Garbage collection and finalize() method in Java.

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

---

## Q.3a Explain different access specifiers in Java with example program.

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

---

## Q.4a Explain method overloading in Java with examples.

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

## Q.4b Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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
