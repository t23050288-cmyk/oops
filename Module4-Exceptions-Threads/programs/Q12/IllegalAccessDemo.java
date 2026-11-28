public class IllegalAccessDemo {
    static void openVault(boolean isAdmin) throws IllegalAccessException {
        if (!isAdmin)
            throw new IllegalAccessException("You are not allowed to open the vault");
        System.out.println("Vault opened");
    }
    public static void main(String[] args) {
        try {
            openVault(false);
        } catch (IllegalAccessException e) {
            System.out.println("Caught: " + e);
        }
        try {
            openVault(true);
        } catch (IllegalAccessException e) {
            System.out.println("Caught: " + e);
        }
        System.out.println("main ends");
    }
}
