package task1;

import java.util.Scanner;

public class DivideByZero {
    public static void run(Scanner sc) {
        System.out.println("\n1) Divide by Zero");

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        sc.nextLine();

        try {
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: cannot divide by zero.");
        }
    }
}
