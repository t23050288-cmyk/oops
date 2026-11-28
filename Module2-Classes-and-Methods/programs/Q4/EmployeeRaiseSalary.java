class Employee {
    private int id;
    private String name;
    private double salary;
    static int count = 0;                  // one copy shared by all objects

    Employee() {                           // default constructor
        this(0, "Not Assigned", 0.0);
    }

    Employee(int id, String name, double salary) {   // parameterized constructor
        this.id = id;
        this.name = name;
        this.salary = salary;
        count++;
    }

    void raiseSalary(double percent) {      // method to raise salary
        salary = salary + (salary * percent / 100);
    }

    void display() {
        System.out.println(id + "  " + name + "  " + salary);
    }

    static void showCount() {               // static method
        System.out.println("Number of Employee objects = " + count);
    }
}

public class EmployeeRaiseSalary {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Ravi", 30000);
        Employee e2 = new Employee(102, "Anita", 40000);
        Employee e3 = new Employee();

        System.out.println("ID   Name   Salary");
        e1.display();
        e2.display();
        e3.display();

        e1.raiseSalary(10);
        e2.raiseSalary(20);
        System.out.println("After salary raise");
        e1.display();
        e2.display();

        Employee.showCount();
    }
}
