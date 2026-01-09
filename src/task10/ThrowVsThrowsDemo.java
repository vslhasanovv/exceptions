package task10;

public class ThrowVsThrowsDemo {
    public static void run() {
        System.out.println("\n10) Throw vs Throws");

        try {
            checkPositive(-1); // uses throw
        } catch (IllegalArgumentException e) {
            System.out.println("throw caught: " + e.getMessage());
        }

        try {
            riskyMethod(); // uses throws
        } catch (Exception e) {
            System.out.println("throws caught: " + e.getMessage());
        }
    }

    static void checkPositive(int n) {
        if (n < 0) throw new IllegalArgumentException("Number must be positive.");
    }

    static void riskyMethod() throws Exception {
        throw new Exception("Checked exception declared with throws.");
    }
}
