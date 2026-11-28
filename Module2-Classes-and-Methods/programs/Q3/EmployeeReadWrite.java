import java.util.Scanner;

class Employee {
    String name;
    String designation;
    int empid;
    double basicSalary;

    void read(Scanner sc) {                 // read() method
        name = sc.next();
        designation = sc.next();
        empid = sc.nextInt();
        basicSalary = sc.nextDouble();
    }

    void write() {                          // write() method
        System.out.println(empid + "  " + name + "  " + designation + "  " + basicSalary);
    }
}

public class EmployeeReadWrite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] e = new Employee[5];      // five employee objects

        for (int i = 0; i < 5; i++) {
            e[i] = new Employee();
            e[i].read(sc);
        }

        System.out.println("EmpID  Name   Designation  BasicSalary");
        for (int i = 0; i < 5; i++) {
            e[i].write();
        }
        sc.close();
    }
}
