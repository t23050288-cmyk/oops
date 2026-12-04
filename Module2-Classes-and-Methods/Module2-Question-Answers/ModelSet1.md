# Module 2 — Introducing Classes, Methods and Classes
## Paper: ModelSet1

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3a Define Constructor. Explain two types of constructors with an example.

### Definition
A constructor (setup code) runs when `new` (the making keyword) builds an object.
It gives the fresh object its first values.
Like a bus ticket counter: one ticket with no details, one with name and seat.

### Remember
**N-R-O-D** = Name, Return, Once, Default.

### Points
1. **Name** = same as the class, exactly.
2. **Return** = none, not even `void` (empty).
3. **Once** = `new` calls it one time only.
4. **Default** = no inputs, fixed starting values.
5. **Compiler** = adds the default one when you write none.
6. **Parameterized** = takes inputs, copies them into fields.
7. **Different** = two objects can start with other values.
8. **Overloading** = many constructors, same name, new inputs.
9. **Banned** = cannot be `static`, `final`, `abstract` or `synchronized`.
10. **Inherit** = a child class never gets the parent constructor.

### Syntax
```java
ClassName() { }    ClassName(dataType p1, dataType p2) { }
```

### Example
```java
Student() { name = "Unknown"; }                    // default
Student(String n, int m) { name = n; marks = m; }  // parameterized
Student a = new Student();
Student b = new Student("Rita", 85);
```

### Exam tip
Write the definition and the two types first, then the 4-line example. 8 marks in 6 minutes.

### Program
Program: `programs/Q5/ConstructorTypes.java`

### Output
```
Default constructor called
Parameterized constructor called
Unknown 0
Rita 85
```

---

---

## Q.3b Define recursion. Write a recursive program to find nth Fibonacci number.

### Definition
Recursion (a method calling itself) solves a small copy of the same problem.
Each answer is the sum of two smaller answers.
Like a family tree: each person is the sum of the two above.

### Remember
**R-T-S-T** = Recursion, Two-base, Sum, Tree.

### Points
1. **Recursion** = a method that calls itself.
2. **Two-base** = two stops, `fib(0)=0` and `fib(1)=1`.
3. **Sum** = each other value is the sum of the two before.
4. **Tree** = two calls make a tree, not a straight line.
5. **Repeat** = the same small sums are added again and again.
6. **Slow** = time grows about O(2^n), which doubles the work.
7. **Loop** = a simple loop does the same job in O(n).
8. **Memory** = O(n) stack depth, from the waiting calls.
9. **Type** = `int` is fine only for small n, so use `long`.
10. **Trace** = `fib(4)` calls `fib(3)` and `fib(2)`, and each calls more.

### Syntax
```java
static int fib(int n) { return (n < 2) ? n : fib(n - 1) + fib(n - 2); }
```

### Example
```java
static int fib(int n) {
    if (n == 0) return 0;               // base case 1
    if (n == 1) return 1;               // base case 2
    return fib(n - 1) + fib(n - 2);     // two calls
}
```

### Exam tip
Write the definition and the two base cases first, then the method. 6 marks in 5 minutes.

### Program
Program: `programs/Q17/RecursionFibonacci.java`

```java
public class RecursionFibonacci {
    static int fib(int n) {
        if (n == 0) return 0;            // base case 1
        if (n == 1) return 1;            // base case 2
        return fib(n - 1) + fib(n - 2);  // two recursive calls
    }

    public static void main(String[] args) {
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
        System.out.println("fib(8) = " + fib(8));
    }
}
```

### Output
```
Fibonacci series: 0 1 1 2 3 5 8 13 21 34
fib(8) = 21
```

---

---

## Q.3c Explain different access specifiers in Java with example program.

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

## Q.4c Explain the use of this keyword in java with an example.

### Definition
`this` (the current object) points at the object running the code.
It lets an object talk about itself.
Like a name tag: two people named Ravi, one tag each.

### Remember
**T-S-F-C** = This, Static-ban, Field, Chain.

### Points
1. **This** = the object that is running the code.
2. **Static-ban** = `this` is not allowed in a static method.
3. **Field** = `this.name` separates the field from the input.
4. **Chain** = `this(...)` calls another constructor.
5. **Method** = `this.show()` calls a method of the same object.
6. **Return** = `return this` gives back the object.
7. **Pass** = `this` can be an input to another method.
8. **Fixed** = `this` is `final` (fixed), so it cannot move.
9. **Fields-change** = the object's fields can still change.
10. **Chaining** = `setSalary()` returns `this`, so calls chain.

### Syntax
```java
this.field = field;    this(arguments);    return this;
```

### Example
```java
Employee(String name) { this.name = name; }        // field vs input
Employee setSalary(double s) { this.salary = s; return this; }
e.setSalary(35000).display();                      // chaining
```

### Exam tip
Write the five uses as a numbered list first, then the chaining example. 6 marks in 5 minutes.

### Program
Program: `programs/Q8/ThisKeywordDemo.java`

### Output
```
Not Assigned 0.0
Ravi 30000.0
Ravi 35000.0
```

---

---

## Q.4a Define class. Explain call by value and call by reference with an example program.

### Definition
A class (a plan) groups data and methods, and `new` builds objects from it.
Java always passes a copy of the value.
Like photocopying a page: your own page never changes.

### Remember
**C-C-S-N** = Class, Copy, Simple, No-pointers.

### Points
1. **Class** = groups data and methods, `new` makes objects.
2. **Copy** = the method always gets a copy of the value.
3. **Simple** = `int` and `char` are copied, so the caller keeps 10.
4. **No-pointers** = Java has no `&` sign and no raw addresses.
5. **Reference** = for an object, the copied value is the address.
6. **Object-change** = `changeObject(num)` changes `n.value`, the caller sees 110.
7. **Repoint** = `reassign(num)` moves the copy only.
8. **Always-value** = Java is always pass by value, even for objects.
9. **Arrays** = act like objects, items change but the name cannot.
10. **Swap** = a method cannot swap two caller variables.

### Syntax
```java
static void methodName(int x) { }    static void methodName(ClassName n) { }
```

### Example
```java
static void changePrimitive(int x) { x = x + 100; }              // copy only
static void changeObject(Number n) { n.value = n.value + 100; }  // same object
changePrimitive(a);        // a stays 10
changeObject(num);         // num.value becomes 110
```

### Exam tip
Write the class definition first, then the two cases with outputs. 10 marks in 8 minutes.

### Program
Program: `programs/Q15/CallByValueReference.java`

### Output
```
Inside method, x = 110
After method, a = 10
After changeObject, value = 110
After reassign, value = 110
```

---

---
