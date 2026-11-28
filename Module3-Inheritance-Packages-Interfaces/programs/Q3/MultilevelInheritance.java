class Person {
    String name;
    int age;
    Person(String name, int age) { this.name = name; this.age = age; }
    void showPerson() { System.out.println("Name: " + name + ", Age: " + age); }
}

class Student extends Person {
    int usn;
    Student(String name, int age, int usn) {
        super(name, age);
        this.usn = usn;
    }
    void showStudent() { System.out.println("USN: " + usn); }
}

class GraduateStudent extends Student {
    String specialisation;
    GraduateStudent(String name, int age, int usn, String specialisation) {
        super(name, age, usn);
        this.specialisation = specialisation;
    }
    void showGraduate() { System.out.println("Specialisation: " + specialisation); }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        GraduateStudent g = new GraduateStudent("Ravi", 21, 101, "Java");
        g.showPerson();
        g.showStudent();
        g.showGraduate();
    }
}
