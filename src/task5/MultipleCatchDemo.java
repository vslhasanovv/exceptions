package task5;

public class MultipleCatchDemo {
    public static void run() {
        System.out.println("\n5) Multiple Catch Blocks");

        try {
            int x = 10 / 0; // ArithmeticException
            System.out.println(x);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
    }
}