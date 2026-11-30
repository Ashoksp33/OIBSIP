
import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner sc;
    private ArrayList<Transaction> history;

    public ATM(Bank bank) {
        this.bank = bank;
        this.sc = new Scanner(System.in);
        this.history = new ArrayList<>();
    }

    // Login
    public void login() {

        int attempts = 0;
        Account user = null;

        while (attempts < 3) {

            System.out.print("Enter User ID: ");
            String userId = sc.nextLine();

            System.out.print("Enter PIN: ");
            int pin;

            try {
                pin = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid PIN format!");
                attempts++;
                continue;
            }

            user = bank.login(userId, pin);

            if (user != null) {
                System.out.println("\nLogin Successful!");
                menu(user);
                return;
            }

            attempts++;
            System.out.println("Invalid credentials!");

            System.out.println("Attempts left: " + (3 - attempts));
        }

        System.out.println("Access Denied! Too many attempts.");
    }

    // Main menu
    public void menu(Account user) {

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid menu number!");
                continue;
            }

            switch (choice) {

                case 1:
                    showHistory();
                    break;

                case 2:
                    withdraw(user);
                    break;

                case 3:
                    deposit(user);
                    break;

                case 4:
                    transfer(user);
                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Deposit
    private void deposit(Account user) {

        System.out.print("Enter deposit amount: ");
        double amount = readAmount();

        if (amount > 0) {
            user.deposit(amount);
            history.add(new Transaction("Deposit", amount));

            System.out.println("Deposit Successful!");
            System.out.println("Balance: Rs." + user.getBalance());
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw
    private void withdraw(Account user) {

        System.out.print("Enter withdrawal amount: ");
        double amount = readAmount();

        if (user.withdraw(amount)) {
            history.add(new Transaction("Withdrawal", amount));

            System.out.println("Withdrawal Successful!");
            System.out.println("Balance: Rs." + user.getBalance());
        } else {
            System.out.println("Insufficient Funds or Invalid Amount!");
        }
    }

    // Transfer
    private void transfer(Account user) {

        System.out.print("Enter recipient User ID: ");
        String recipientId = sc.nextLine();

        Account recipient = bank.findAccount(recipientId);

        if (recipient == null || recipient == user) {
            System.out.println("Invalid recipient!");
            return;
        }

        System.out.print("Enter transfer amount: ");
        double amount = readAmount();

        if (amount > 0 && user.withdraw(amount)) {

            recipient.deposit(amount);

            history.add(new Transaction("Transfer to " + recipientId, amount));

            System.out.println("Transfer Successful!");
            System.out.println("Balance: Rs." + user.getBalance());

        } else {
            System.out.println("Insufficient Funds or Invalid Amount!");
        }
    }

    // Transaction history
    private void showHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction transaction : history) {
            transaction.displayTransaction();
        }
    }

    // Read amount safely
    private double readAmount() {

        try {
            return Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
