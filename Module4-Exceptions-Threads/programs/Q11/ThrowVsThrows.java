public class ThrowVsThrows {
    static void validate(int marks) {                    // no throws needed
        if (marks < 0 || marks > 100)
            throw new IllegalArgumentException("marks out of range: " + marks);
        System.out.println("marks accepted: " + marks);
    }
    static void readFile(String name) throws java.io.IOException {   // throws
        if (!name.endsWith(".txt"))
            throw new java.io.IOException("only .txt files allowed");
        System.out.println("file ok: " + name);
    }
    public static void main(String[] args) {
        try {
            validate(80);
            validate(120);
        } catch (IllegalArgumentException e) {
            System.out.println("throw caught: " + e.getMessage());
        }
        try {
            readFile("notes.txt");
            readFile("notes.pdf");
        } catch (java.io.IOException e) {
            System.out.println("throws caught: " + e.getMessage());
        }
        System.out.println("main ends");
    }
}
