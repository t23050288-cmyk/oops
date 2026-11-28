class Employee {
    String name;
    double salary;

    Employee() {
        this("Not Assigned", 0.0);         // use 1: call another constructor
    }

    Employee(String name, double salary) {
        this.name = name;                  // use 2: point to instance variable
        this.salary = salary;
    }

    void display() {
        System.out.println(name + "  " + salary);
    }

    void show() {
        this.display();                    // use 3: call current class method
    }

    Employee setSalary(double salary) {
        this.salary = salary;
        return this;                       // use 4: return current object
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("Ravi", 30000);
        e1.show();
        e2.show();
        e2.setSalary(35000).display();     // chaining because of return this
    }
}
