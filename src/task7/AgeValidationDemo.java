package task7;

import java.util.Scanner;

public class AgeValidationDemo {
    public static void run(Scanner sc) {
        System.out.println("\n7) Input Validation (Age 0..120)");

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        try {
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age must be between 0 and 120.");
            }
            System.out.println("Valid age: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid age: " + e.getMessage());
        }
    }
}