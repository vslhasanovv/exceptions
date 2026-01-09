package task6;

public class FinallyBlockDemo {
    public static void run() {
        System.out.println("\n6) Finally Block Practice");

        try {
            int x = 5 / 0;
            System.out.println(x);
        } catch (ArithmeticException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            System.out.println("Finally always executes.");
        }
    }
}
