class AgeCheck {
    static void check(int age) throws IllegalArgumentException {   // throws
        if (age < 18)
            throw new IllegalArgumentException("Age " + age + " is below 18");  // throw
        System.out.println("Allowed, age " + age);
    }
}
public class FiveKeywordsDemo {
    public static void main(String[] args) {
        int[] ages = {20, 15};
        for (int age : ages) {
            try {                              // try
                AgeCheck.check(age);
            } catch (IllegalArgumentException e) {   // catch
                System.out.println("Caught: " + e.getMessage());
            } finally {                        // finally
                System.out.println("checked age " + age);
            }
        }
    }
}
