import pack.*;                 // import the whole package

public class UsePack {
    public static void main(String[] args) {
        Addition a = new Addition(10, 15);
        a.sum();
        Subtraction s = new Subtraction(20, 15);
        s.difference();
    }
}
