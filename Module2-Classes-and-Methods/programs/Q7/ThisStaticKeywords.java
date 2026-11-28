class Student {
    String name;
    static int count = 0;                  // static variable, one copy for the class

    Student(String name) {
        this.name = name;                  // this -> current object's variable
        count++;                           // static variable increased for every object
    }

    void show() {
        System.out.println("Name = " + this.name);
    }

    static void total() {                  // static method, called with class name
        System.out.println("Total students = " + count);
    }
}

public class ThisStaticKeywords {
    public static void main(String[] args) {
        Student s1 = new Student("Ravi");
        Student s2 = new Student("Anita");
        s1.show();
        s2.show();
        Student.total();                   // no object needed
        System.out.println("count using class name = " + Student.count);
    }
}
