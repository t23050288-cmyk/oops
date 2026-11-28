# Module 2 — Introducing Classes, Methods and Classes
## Paper: ModelSet1

Questions from this paper that belong to Module 2, with full answers.

---

## Q.3a Define Constructor. Explain two types of constructors with an example.

### Definition
A constructor is a special method that is called automatically when an object is
created with `new`. Its job is to put the object into a valid starting state. The
two common types are the default (no-argument) constructor and the parameterized
constructor.

### Points
1. A constructor has the same name as the class.
2. It has no return type, not even `void`.
3. It is called once, automatically, by the `new` operator. It is never called by name like a normal method.
4. Default constructor: takes no arguments and sets fixed starting values.
5. Default constructor: if the programmer writes no constructor at all, the compiler adds an empty one.
6. Parameterized constructor: takes arguments and copies them into the instance variables.
7. Parameterized constructor: lets different objects start with different values.
8. A class can have many constructors. This is constructor overloading, and the call is matched by the argument list.
9. A constructor cannot be `static`, `final`, `abstract` or `synchronized`, and it is not inherited by subclasses.
10. `this(...)` can call another constructor of the same class, and it must be the first statement in the body.

### Syntax
```java
ClassName() { }                            // default constructor
ClassName(dataType p1, dataType p2) { }    // parameterized constructor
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

### Conclusion
The default constructor gives safe starting values and the parameterized
constructor gives the values the programmer wants at creation.

---

---

## Q.3b Define recursion. Write a recursive program to find nth Fibonacci number.

### Definition
Recursion is a method calling itself on a smaller input. The nth Fibonacci number
is the sum of the two numbers before it, so `fib(n) = fib(n-1) + fib(n-2)`, with
`fib(0) = 0` and `fib(1) = 1`.

### Points
1. Two base cases are needed here, because the series starts with two fixed values.
2. `fib(0) = 0` and `fib(1) = 1`. Every other value is the sum of the two before it.
3. The method makes two recursive calls, so the calls form a tree and not a straight line.
4. `fib(4)` calls `fib(3)` and `fib(2)`, and each of those calls two more.
5. This repeats work. `fib(2)` is computed again and again, so the time grows very fast.
6. The time complexity is about O(2^n), which is why plain recursion is slow for large n.
7. A simple loop does the same job in O(n) time and is used when the whole series is needed.
8. Recursion is still useful, because the code matches the definition in one line.
9. Memory use is O(n), because of the depth of the call stack.
10. The values grow quickly, so `int` is fine only for small n. `long` or `BigInteger` is needed for bigger values.

### Syntax
```java
static int fib(int n) {
    if (n == 0) return 0;
    if (n == 1) return 1;
    return fib(n - 1) + fib(n - 2);
}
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

### Conclusion
The recursive Fibonacci method is short and correct but slow, because it solves
the same small problems many times.

---

---

## Q.3c Explain different access specifiers in Java with example program.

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

## Q.4c Explain the use of this keyword in java with an example.

### Definition
`this` is a keyword that holds the reference of the current object. It is used
inside a method or a constructor when the code has to talk about the object that
called it.

### Points
1. `this` is available only in a non-static context. A static method has no current object, so `this` cannot be used there.
2. Use 1, to refer to an instance variable when a parameter hides it: `this.salary = salary;`
3. Use 2, to call another constructor of the same class: `this("Not Assigned", 0.0);` and it must be the first line.
4. Use 3, to call a method of the same object: `this.display();`
5. Use 4, to return the current object from a method, which allows method chaining: `return this;`
6. Use 5, to pass the current object as an argument to another method: `obj.compare(this);`
7. `this` is a final reference. It cannot be pointed to another object, but the fields of that object can be changed.
8. `this` cannot be used inside a static block either, for the same reason as a static method.
9. In the program `setSalary()` returns `this`, so `e2.setSalary(35000).display()` works in one line.
10. Using `this` keeps the code clear when field names and parameter names are the same.

### Syntax
```java
this.field = field;     this(arguments);     return this;
```

### Program
Program: `programs/Q8/ThisKeywordDemo.java`

### Output
```
Not Assigned 0.0
Ravi 30000.0
Ravi 35000.0
```

### Conclusion
`this` removes the confusion between fields and parameters, links constructors,
and makes chaining possible.

---

---

## Q.4a Define class. Explain call by value and call by reference with an example program.

### Definition
A class is a blueprint for objects. Java always passes arguments by value, which
means a copy of the variable is given to the method. When that variable is an
object, the copy is a copy of the reference, so the method can change the object
but not the caller's reference.

### Points
1. A class groups data and methods. An object is created from it with `new`.
2. Call by value: the method receives a copy of the actual value, so changing the copy does not touch the original.
3. Call by value is used for all primitive types such as `int`, `double`, `char` and `boolean`.
4. In the program `changePrimitive(a)` makes `x = 110` inside the method, but `a` is still 10 after the call.
5. Call by reference in the C sense does not exist in Java. There is no `&` operator and no pointer.
6. For an object, the reference is copied. Now the caller and the method both point to one object.
7. `changeObject(num)` changes `n.value`, and the caller sees 110 because it is the same object.
8. `reassign(num)` makes `n` point to a new `Number(999)`. The caller's `num` still points to the old object, so it prints 110.
9. So Java is pass by value of the reference. The contents of the object can change, the reference cannot.
10. Arrays behave like objects. A method can change the elements, but it cannot make the caller's array name point elsewhere.

### Syntax
```java
static void changePrimitive(int x) { x = x + 100; }
static void changeObject(Number n) { n.value = n.value + 100; }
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

### Conclusion
Java is always call by value. For objects the value is a reference, so the object
changes but the caller's reference does not.

---

---
