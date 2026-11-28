class DatabaseException extends Exception {
    DatabaseException(String msg, Throwable cause) {
        super(msg, cause);                 // pass the cause up
    }
}
class ServiceException extends Exception {
    ServiceException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
public class ChainedMechanicsDemo {
    static void readTable() throws DatabaseException {
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            throw new DatabaseException("table read failed", e);
        }
    }
    static void getStudent() throws ServiceException {
        try {
            readTable();
        } catch (DatabaseException e) {
            throw new ServiceException("student service failed", e);
        }
    }
    public static void main(String[] args) {
        try {
            getStudent();
        } catch (ServiceException e) {
            System.out.println("Top message : " + e.getMessage());
            Throwable c1 = e.getCause();
            System.out.println("Cause 1     : " + c1);
            Throwable c2 = c1.getCause();
            System.out.println("Root cause  : " + c2);
        }
    }
}
