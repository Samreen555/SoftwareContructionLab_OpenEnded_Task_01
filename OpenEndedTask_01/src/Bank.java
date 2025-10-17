import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

// Bank.java
public class Bank {
    private HashMap<String, Customer> customers;
    private HashMap<String, BankAccount> accounts;
    private static final AtomicInteger customerCounter = new AtomicInteger(1000);

    public Bank() {
        this.customers = new HashMap<>();
        this.accounts = new HashMap<>();
        initializeSampleData();
    }

    private void initializeSampleData() {
        try {
            // Create sample customers
            Customer customer1 = registerCustomer("John Doe", "1234");
            Customer customer2 = registerCustomer("Jane Smith", "5678");

            // Create sample accounts
            SavingsAccount savings1 = new SavingsAccount(customer1.getCustomerId(), 1000.0);
            CheckingAccount checking1 = new CheckingAccount(customer1.getCustomerId(), 500.0);

            SavingsAccount savings2 = new SavingsAccount(customer2.getCustomerId(), 2000.0);
            CheckingAccount checking2 = new CheckingAccount(customer2.getCustomerId(), 1000.0);

            // Add accounts to customers and bank
            addAccountToCustomer(customer1.getCustomerId(), savings1);
            addAccountToCustomer(customer1.getCustomerId(), checking1);
            addAccountToCustomer(customer2.getCustomerId(), savings2);
            addAccountToCustomer(customer2.getCustomerId(), checking2);

            System.out.println("Sample data initialized successfully.");

        } catch (BankException e) {
            System.out.println("Error initializing sample data: " + e.getMessage());
        }
    }

    public Customer registerCustomer(String name, String pin) {
        String customerId = "CUST" + customerCounter.getAndIncrement();
        Customer customer = new Customer(customerId, name, pin);
        customers.put(customerId, customer);
        return customer;
    }

    public void addAccountToCustomer(String customerId, BankAccount account) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            customer.addAccount(account);
            accounts.put(account.getAccountNumber(), account);
        }
    }

    public Customer authenticateCustomer(String customerId, String pin) {
        Customer customer = customers.get(customerId);
        if (customer != null && customer.verifyPin(pin)) {
            return customer;
        }
        return null;
    }

    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    // Getters for testing and debugging
    public HashMap<String, Customer> getCustomers() { return customers; }
    public HashMap<String, BankAccount> getAccounts() { return accounts; }
}