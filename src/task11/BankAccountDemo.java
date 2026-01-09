package task11;

import java.util.Scanner;

public class BankAccountDemo {
    public static void run(Scanner sc) {
        System.out.println("\n11) Bank Account Simulation");

        BankAccount acc = new BankAccount(100);

        System.out.print("Enter withdraw amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        try {
            acc.withdraw(amount);
            System.out.println("Withdraw success. New balance: " + acc.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("InsufficientFundsException: " + e.getMessage());
        }
    }
}
