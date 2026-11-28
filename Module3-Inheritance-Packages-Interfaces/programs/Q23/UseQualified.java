public class UseQualified {    // no import statement at all
    public static void main(String[] args) {
        pack.Addition a = new pack.Addition(5, 7);       // fully qualified name
        a.sum();
        pack.Subtraction s = new pack.Subtraction(9, 4);
        s.difference();
    }
}
