import java.util.ArrayList;
import java.util.HashMap;

// Customer.java
public class Customer {
    private String customerId;
    private String name;
    private String pin;
    private HashMap<String, BankAccount> accounts;
    private int failedLoginAttempts;
    private boolean atmAccessBlocked;

    public Customer(String customerId, String name, String pin) {
        this.customerId = customerId;
        this.name = name;
        this.pin = pin;
        this.accounts = new HashMap<>();
        this.failedLoginAttempts = 0;
        this.atmAccessBlocked = false;
    }

    public boolean verifyPin(String inputPin) {
        if (atmAccessBlocked) {
            return false;
        }

        if (this.pin.equals(inputPin)) {
            failedLoginAttempts = 0; // Reset on successful login
            return true;
        } else {
            failedLoginAttempts++;
            if (failedLoginAttempts >= 3) {
                atmAccessBlocked = true;
                System.out.println("ATM access blocked due to 3 failed login attempts.");
            }
            return false;
        }
    }

    public void addAccount(BankAccount account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public void unblockATMaccess() {
        atmAccessBlocked = false;
        failedLoginAttempts = 0;
    }

    // Getters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public HashMap<String, BankAccount> getAccounts() { return accounts; }
    public boolean isAtmAccessBlocked() { return atmAccessBlocked; }

    public ArrayList<BankAccount> getAccountsList() {
        return new ArrayList<>(accounts.values());
    }

    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void printAccountSummary() {
        System.out.println("\n=== Accounts for " + name + " ===");
        System.out.println("| Account Number | Type            | Balance  | Status |");
        System.out.println("|----------------|-----------------|----------|--------|");

        for (BankAccount account : accounts.values()) {
            System.out.printf("| %-14s | %-15s | $%-7.2f | %-6s |\n",
                    account.getAccountNumber(),
                    account.getAccountType(),
                    account.getBalance(),
                    account.getStatus());
        }
    }
}