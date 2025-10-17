import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class BankAccount {
    private static final AtomicInteger accountCounter = new AtomicInteger(1000);

    protected String accountNumber;
    protected double balance;
    protected String customerId;
    protected AccountStatus status;
    protected ArrayList<Transaction> transactionHistory;

    public BankAccount(String customerId, double initialBalance) {
        this.accountNumber = "ACC" + accountCounter.getAndIncrement();
        this.balance = initialBalance;
        this.customerId = customerId;
        this.status = AccountStatus.ACTIVE;
        this.transactionHistory = new ArrayList<>();

        // Log initial deposit
        logTransaction(TransactionType.DEPOSIT, initialBalance,
                TransactionStatus.SUCCESS, "Initial deposit");
    }

    // Abstract methods to be implemented by subclasses
    public abstract boolean canWithdraw(double amount);
    public abstract String getAccountType();

    // Common methods
    public void deposit(double amount) throws BankException {
        if (amount <= 0) {
            logTransaction(TransactionType.DEPOSIT, amount,
                    TransactionStatus.FAILED_INVALID_AMOUNT,
                    "Invalid deposit amount");
            throw new InvalidAmountException("Deposit amount must be positive");
        }

        if (status == AccountStatus.BLOCKED) {
            logTransaction(TransactionType.DEPOSIT, amount,
                    TransactionStatus.FAILED_ACCOUNT_BLOCKED,
                    "Account is blocked");
            throw new AccountBlockedException("Account is blocked");
        }

        balance += amount;
        logTransaction(TransactionType.DEPOSIT, amount,
                TransactionStatus.SUCCESS, "Deposit successful");
    }

    public void withdraw(double amount) throws BankException {
        if (amount <= 0) {
            logTransaction(TransactionType.WITHDRAWAL, amount,
                    TransactionStatus.FAILED_INVALID_AMOUNT,
                    "Invalid withdrawal amount");
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }

        if (status == AccountStatus.BLOCKED) {
            logTransaction(TransactionType.WITHDRAWAL, amount,
                    TransactionStatus.FAILED_ACCOUNT_BLOCKED,
                    "Account is blocked");
            throw new AccountBlockedException("Account is blocked");
        }

        if (!canWithdraw(amount)) {
            logTransaction(TransactionType.WITHDRAWAL, amount,
                    TransactionStatus.FAILED_INSUFFICIENT_FUNDS,
                    "Insufficient funds");
            throw new InsufficientFundsException("Insufficient funds for withdrawal");
        }

        balance -= amount;
        logTransaction(TransactionType.WITHDRAWAL, amount,
                TransactionStatus.SUCCESS, "Withdrawal successful");
    }

    protected void logTransaction(TransactionType type, double amount,
                                  TransactionStatus status, String description) {
        String transactionId = "TXN" + System.currentTimeMillis() +
                (int)(Math.random() * 1000);
        Transaction transaction = new Transaction(transactionId, type, amount,
                accountNumber, status, description);
        transactionHistory.add(transaction);
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public String getCustomerId() { return customerId; }
    public AccountStatus getStatus() { return status; }
    public ArrayList<Transaction> getTransactionHistory() { return transactionHistory; }

    public void setStatus(AccountStatus status) { this.status = status; }

    public void printTransactionHistory() {
        System.out.println("\n=== Transaction History for Account: " + accountNumber + " ===");
        System.out.println("| Transaction | Type       | Amount   | Date Time            | Status                    | Description               |");
        System.out.println("|-------------|------------|----------|----------------------|---------------------------|---------------------------|");

        for (Transaction transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}