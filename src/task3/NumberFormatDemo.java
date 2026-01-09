package task3;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Scanner;

public class NumberFormatDemo {

    public static void run(Scanner sc) {
        System.out.println("\n3) Number Format");

        System.out.print("Enter a number as String: ");

        String s = sc.nextLine();

        try {
            int num = Integer.parseInt(s);
            System.out.println("Converted to int: " + num);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Invalid integer format!");
        }
    }
}
