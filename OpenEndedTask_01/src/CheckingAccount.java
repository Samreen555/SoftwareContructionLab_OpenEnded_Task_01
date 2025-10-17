// CheckingAccount.java
public class CheckingAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 500.0;
    private static final double TRANSACTION_FEE = 1.5;

    public CheckingAccount(String customerId, double initialBalance) {
        super(customerId, initialBalance);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return (balance - amount) >= -OVERDRAFT_LIMIT;
    }

    @Override
    public String getAccountType() {
        return "Checking Account";
    }

    @Override
    public void withdraw(double amount) throws BankException {
        double totalAmount = amount;

        // Apply transaction fee if balance goes below zero
        if (balance - amount < 0) {
            totalAmount += TRANSACTION_FEE;
        }

        if (!canWithdraw(totalAmount)) {
            logTransaction(TransactionType.WITHDRAWAL, amount,
                    TransactionStatus.FAILED_INSUFFICIENT_FUNDS,
                    "Exceeds overdraft limit");
            throw new InsufficientFundsException("Withdrawal exceeds overdraft limit");
        }

        balance -= totalAmount;
        String description = "Withdrawal successful";
        if (totalAmount > amount) {
            description += " (including $" + TRANSACTION_FEE + " overdraft fee)";
        }

        logTransaction(TransactionType.WITHDRAWAL, amount,
                TransactionStatus.SUCCESS, description);
    }

    public double getOverdraftLimit() {
        return OVERDRAFT_LIMIT;
    }
}