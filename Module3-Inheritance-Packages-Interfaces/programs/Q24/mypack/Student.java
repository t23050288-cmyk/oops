package mypack;

public class Student {
    private int usn;
    private String name;

    public Student(int usn, String name) {
        this.usn = usn;
        this.name = name;
    }

    public void display() {
        System.out.println("USN: " + usn + ", Name: " + name);
    }
}
