class Student {
    String name;
    int marks;

    Student() {                            // 1. default constructor
        name = "Unknown";
        marks = 0;
        System.out.println("Default constructor called");
    }

    Student(String n, int m) {             // 2. parameterized constructor
        name = n;
        marks = m;
        System.out.println("Parameterized constructor called");
    }

    void display() {
        System.out.println(name + "  " + marks);
    }
}

public class ConstructorTypes {
    public static void main(String[] args) {
        Student s1 = new Student();              // calls default constructor
        Student s2 = new Student("Rita", 85);    // calls parameterized constructor
        s1.display();
        s2.display();
    }
}
