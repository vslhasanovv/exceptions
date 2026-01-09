package task9;

public class PropagationDemo {
    public static void run() {
        System.out.println("\n9) Exception Propagation");
        method1();
    }

    static void method1() {
        try {
            method2();
        } catch (Exception e) {
            System.out.println("Handled in method1(): " + e.getMessage());
        }
    }

    static void method2() {
        method3();
    }

    static void method3() {
        throw new RuntimeException("Exception thrown in method3()");
    }
}
