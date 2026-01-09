package task12;

public class ATM {
    private final int correctPin;
    private double balance;
    private final double dailyLimit;
    private double withdrawnToday;

    public ATM(int correctPin, double balance, double dailyLimit) {
        this.correctPin = correctPin;
        this.balance = balance;
        this.dailyLimit = dailyLimit;
        this.withdrawnToday = 0;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(int pin, double amount)
            throws InvalidPinException, InsufficientBalanceException, DailyLimitExceededException {

        if (pin != correctPin) {
            throw new InvalidPinException("Wrong PIN.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Not enough balance.");
        }
        if (withdrawnToday + amount > dailyLimit) {
            throw new DailyLimitExceededException("Daily limit exceeded.");
        }

        balance -= amount;
        withdrawnToday += amount;
    }
}
