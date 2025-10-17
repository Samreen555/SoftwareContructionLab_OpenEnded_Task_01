import java.time.LocalDateTime;

// Transaction.java
public class Transaction {
    private String transactionId;
    private TransactionType type;
    private double amount;
    private LocalDateTime timestamp;
    private String accountNumber;
    private TransactionStatus status;
    private String description;

    public Transaction(String transactionId, TransactionType type, double amount,
                       String accountNumber, TransactionStatus status, String description) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.accountNumber = accountNumber;
        this.status = status;
        this.description = description;
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getAccountNumber() { return accountNumber; }
    public TransactionStatus getStatus() { return status; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return String.format("| %-12s | %-10s | %-8.2f | %-20s | %-25s | %-30s |",
                transactionId, type, amount, timestamp.toString(), status, description);
    }
}