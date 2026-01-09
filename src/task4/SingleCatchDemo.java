package task4;


public class SingleCatchDemo {
    public static void run() {
        System.out.println("\n4) Single Catch Block");

        try {
            String s = null;
            System.out.println(s.length());

            int x = 10 / 0;
            System.out.println(x);

        } catch (Exception e) {
            System.out.println("Caught with Exception: " + e.getClass().getSimpleName());
        }
    }
}