# Module 2 — Introducing Classes, Methods and Classes
## Paper: JuneJuly2025

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3b Explain the Garbage collection and finalize() method in Java.

### Definition
Garbage collection frees unused objects. `finalize()` is a method of `Object` that runs once before removal. It is a last chance to close resources.

### Points
1. An object can be collected when no reference points to it.
2. Setting `ref = null` makes that object eligible for collection.
3. The JVM runs the collector when free memory gets low.
4. `System.gc()` only requests a collection, it cannot force one.
5. `finalize()` is `protected void finalize()` from the `Object` class.
6. The collector thread calls it, not the program, and only once.
7. There is no promise that `finalize()` ever runs.
8. The call order is not fixed, so the output can change.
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

---

## Q.3a Explain different access specifiers in Java with example program.

### Definition
Access specifiers control who sees a member. Java has four: `private`, default, `protected` and `public`. Default means no keyword, and it stays inside one package (a class group).

### Points
1. `private` works only inside the same class and is the strictest.
2. Default (no keyword) works only inside the same package.
3. `protected` adds subclasses in other packages.
4. `public` works everywhere and is the loosest level.
5. A top level class can be only `public` or default.
6. Members inside a class can use all four levels.
7. A `private` member is hidden even from a subclass.
8. Getter and setter methods give safe access to private data.
9. Narrow to wide: private, default, protected, public.
10. In the program `showAll()` prints the private field from inside.

```java
private int pri = 4;        // same class only
int def = 3;                // same package
protected int pro = 2;      // package and subclasses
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

---

## Q.4a Explain method overloading in Java with examples.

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

## Q.4b Design a stack class to hold maximum of N numbers with a constructor, push, POP and Display methods.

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
