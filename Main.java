
/*public class Main {

    public static void main(String[] args) {

        Account account = new Account("USER101", 1234, 5000);

        System.out.println("User ID: " + account.getUserId());
        System.out.println("Initial Balance: " + account.getBalance());

        account.deposit(1000);
        System.out.println("After Deposit: " + account.getBalance());

        account.withdraw(2000);
        System.out.println("After Withdrawal: " + account.getBalance());
    }
}*/

/* public class Main {

    public static void main(String[] args) {

        // Create transaction objects
        Transaction t1 = new Transaction("Deposit", 1000);
        Transaction t2 = new Transaction("Withdrawal", 2000);

        // Display transactions
        System.out.println("TRANSACTION HISTORY");

        t1.displayTransaction();
        t2.displayTransaction();
    }
}*/


/*public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();

        // Create accounts
        Account a1 = new Account("USER101", 1234, 5000);
        Account a2 = new Account("USER102", 5678, 8000);

        // Add accounts to bank
        bank.addAccount(a1);
        bank.addAccount(a2);

        // Test login
        Account user = bank.login("USER101", 1234);

        if (user != null) {
            System.out.println("Login Successful!");
            System.out.println("Welcome " + user.getUserId());
            System.out.println("Balance: Rs." + user.getBalance());
        } else {
            System.out.println("Invalid User ID or PIN");
        }
    }
}*/


public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();

        // Create accounts
        Account a1 = new Account("USER101", 1234, 5000);
        Account a2 = new Account("USER102", 5678, 8000);

        // Add accounts
        bank.addAccount(a1);
        bank.addAccount(a2);

        // Start ATM
        ATM atm = new ATM(bank);

        atm.login();
    }
}



