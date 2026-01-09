package task13;

public class ExceptionLoggingDemo {
    public static void run() {
        System.out.println("\n13) Exception Logging");

        try {
            String s = null;
            s.length();
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
            System.out.println("Stack trace:");
            e.printStackTrace(System.out);
        }
    }
}
