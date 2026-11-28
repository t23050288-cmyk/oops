class Student {
    String name;
    int marks;

    Student(String n, int m) {          // constructor
        name = n;
        marks = m;
        System.out.println("Constructor called for " + name);
    }

    void display() {                    // method
        System.out.println(name + " scored " + marks);
    }
}

public class ClassObjectDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Ravi", 85);    // class -> object using new
        Student s2 = new Student("Anita", 92);
        s1.display();
        s2.display();

        s1 = null;      // object of Ravi has no reference now -> garbage
        s2 = null;
        System.out.println("Both references are null, objects are garbage");
    }
}
