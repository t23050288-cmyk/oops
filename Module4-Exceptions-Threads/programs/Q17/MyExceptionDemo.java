class MyException extends Exception {
    private int marks;
    MyException(int marks) {
        super("Invalid marks: " + marks);
        this.marks = marks;
    }
    MyException(String msg) {
        super(msg);
    }
    int getMarks() { return marks; }
}
public class MyExceptionDemo {
    static void checkMarks(int marks) throws MyException {
        if (marks < 0 || marks > 100)
            throw new MyException(marks);
        System.out.println("valid marks " + marks);
    }
    public static void main(String[] args) {
        try {
            checkMarks(75);
            checkMarks(150);
        } catch (MyException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("bad value was " + e.getMarks());
        }
        System.out.println("main ends");
    }
}
