import mypack.Student;         // import one class from the package

public class UseMyPack {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Ravi");
        Student s2 = new Student(102, "Anu");
        s1.display();
        s2.display();
    }
}
