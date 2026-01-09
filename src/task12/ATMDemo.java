package task12;

import java.util.Scanner;

public class ATMDemo {
    public static void run(Scanner sc) {
        System.out.println("\n12) Multiple Custom Exceptions (ATM)");

        ATM atm = new ATM(1234, 500, 300);

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter withdraw amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        try {
            atm.withdraw(pin, amount);
            System.out.println("Withdraw success. Balance: " + atm.getBalance());
        } catch (InvalidPinException e) {
            System.out.println("InvalidPinException: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("InsufficientBalanceException: " + e.getMessage());
        } catch (DailyLimitExceededException e) {
            System.out.println("DailyLimitExceededException: " + e.getMessage());
        }
    }
}
