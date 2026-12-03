# Module 2 — Introducing Classes, Methods and Classes
## Paper: ModelSet1

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3a Define Constructor. Explain two types of constructors with an example.

### Definition
Think of a bus ticket counter. You can buy a ticket with no details, or give your
name and seat. Both tickets come from the same counter, only the details differ. A
constructor is that ticket code. It runs when `new` (the keyword that makes an
object) is used.

### Points
1. A constructor has the same name as its class.
2. It has no return type, not even `void` (empty).
3. `new` calls it once, and nobody calls it by name.
4. Default constructor: takes no inputs and sets fixed starting values.
5. Default constructor: the compiler adds one when you write none.
6. Parameterized constructor: takes inputs and copies them into the fields.
7. Parameterized: two objects can start with different values.
8. Many constructors in one class are overloading (same name, new inputs).
9. It cannot be `static`, `final`, `abstract` or `synchronized`.
10. A child class never inherits the constructor.

```java
Student() { name = "Unknown"; }                    // default
Student(String n, int m) { name = n; marks = m; }  // parameterized
new Student();   new Student("Rita", 85);          // two ways
```

### Syntax
```java
ClassName() { }                            // default
ClassName(dataType p1, dataType p2) { }    // parameterized
```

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
Imagine a family tree. Each person is the sum of the two above. You walk down the
tree until you reach the two starting people. That is how `fib(n)` works.

### Points
1. Two base cases are needed, since the series has two starts.
2. `fib(0) = 0` and `fib(1) = 1` stop the calls.
3. Each other value is the sum of the two before it.
4. Two recursive calls make a tree, not a straight line.
5. `fib(4)` calls `fib(3)` and `fib(2)`, and each calls more.
6. The same small sums are added again and again.
7. So the time grows about as O(2^n), which is slow.
8. A simple loop does the same job in O(n) time.
9. Memory use is O(n), because of the call stack depth.
10. `int` is fine only for small n, so use `long`.

```java
static int fib(int n) {
    if (n == 0) return 0;               // base case 1
    if (n == 1) return 1;               // base case 2
    return fib(n - 1) + fib(n - 2);     // two calls
}
```

### Syntax
```java
static int fib(int n) { return (n < 2) ? n : fib(n - 1) + fib(n - 2); }
```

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
Think of a house with four places. The bedroom, the hall, the garden and the street
let in different people. Access specifiers (who may see a member) are those doors.

### Points
1. `private` works only inside the same class and is strictest.
2. Default (no keyword) works only inside the same package.
3. `protected` adds child classes in other packages.
4. `public` works everywhere and is the loosest level.
5. A top level class can be only `public` or default.
6. Members inside a class can use all four levels.
7. A `private` member is hidden even from a child class.
8. Getter and setter methods give safe access to private data.
9. Narrow to wide: private, default, protected, public.
10. In the program `showAll()` prints the private field from inside.

```java
private int pri = 4;        // same class only
int def = 3;                // same package
protected int pro = 2;      // package and child classes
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

## Q.4c Explain the use of this keyword in java with an example.

### Definition
Think of a name tag that each person wears. When two people are called Ravi, the tag
shows which Ravi is meant. `this` is that tag. It points to the object that is
running the code.

### Points
1. `this` is not allowed inside a static method or block.
2. Use 1: point to a field when an input hides it.
3. Use 2: call another constructor of the same class.
4. Use 3: call a method of the same object.
5. Use 4: return the current object to chain calls.
6. Use 5: pass the current object to another method.
7. `this` is `final` (fixed), so it cannot point elsewhere.
8. The fields of that object can still change.
9. In the program `setSalary()` returns `this`, so calls chain.
10. Clear names come when fields and inputs share a name.

```java
Employee(String name) { this.name = name; }        // field vs input
Employee setSalary(double s) { this.salary = s; return this; }
e.setSalary(35000).display();                      // chaining
```

### Syntax
```java
this.field = field;    this(arguments);    return this;
```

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
Imagine photocopying a page and giving the copy away. Your own page stays the same.
Java always hands over a copy, and for an object the copy is the address.

### Points
1. A class groups data and methods, and `new` makes objects.
2. Call by value: the method gets a copy of the value.
3. Simple types such as `int` and `char` are always copied.
4. `changePrimitive(a)` changes only its copy, so `a` stays 10.
5. Java has no `&` sign and no pointers (raw addresses).
6. For an object, the copied value is a reference (address).
7. `changeObject(num)` changes `n.value`, and the caller sees 110.
8. `reassign(num)` moves the copy, so the caller is unchanged.
9. So Java is always pass by value, even for objects.
10. Arrays act like objects: items can change, the name cannot.

```java
static void changePrimitive(int x) { x = x + 100; }               // copy only
static void changeObject(Number n) { n.value = n.value + 100; }   // same object
changePrimitive(a);   changeObject(num);
```

### Syntax
```java
static void methodName(int x) { }    static void methodName(ClassName n) { }
```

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
