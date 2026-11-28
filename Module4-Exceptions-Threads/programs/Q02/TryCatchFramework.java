public class TryCatchFramework {
    public static void main(String[] args) {
        String text = "12a";
        try {
            int n = Integer.parseInt(text);
            System.out.println("Number is " + n);
        } catch (NumberFormatException e) {
            System.out.println("Not a number: " + text);
        } finally {
            System.out.println("finally block runs");
        }
        System.out.println("Rest of the program runs");
    }
}
