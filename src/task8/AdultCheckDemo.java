package task8;

import java.util.Scanner;

public class AdultCheckDemo {
    public static void run(Scanner sc) {
        System.out.println("\n8) Custom Exception (age < 18)");

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        try {
            if (age < 18) {
                throw new InvalidAgeException("You must be 18 or older.");
            }
            System.out.println("OK (18+).");
        } catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException: " + e.getMessage());
        }
    }
}