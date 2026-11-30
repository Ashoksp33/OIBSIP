
import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    // Add account
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Find account using User ID
    public Account findAccount(String userId) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)) {
                return account;
            }
        }

        return null;
    }

    // Check login credentials
    public Account login(String userId, int pin) {

        Account account = findAccount(userId);

        if (account != null && account.checkPin(pin)) {
            return account;
        }

        return null;
    }
}
