
public class Account {

    private String userId;
    private int pin;
    private double balance;

    // Constructor
    public Account(String userId, int pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    // Get user ID
    public String getUserId() {
        return userId;
    }

    // Verify PIN
    public boolean checkPin(int enteredPin) {
        return pin == enteredPin;
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }

        return false;
    }
    public void transfer(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}
