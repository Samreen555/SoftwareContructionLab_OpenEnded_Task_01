// SavingsAccount.java
public class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 100.0;
    private static final double INTEREST_RATE = 0.02; // 2% annual interest

    public SavingsAccount(String customerId, double initialBalance) throws BankException {
        super(customerId, initialBalance);
        if (initialBalance < MINIMUM_BALANCE) {
            throw new InvalidAmountException("Initial balance must be at least $" + MINIMUM_BALANCE);
        }
    }

    @Override
    public boolean canWithdraw(double amount) {
        return (balance - amount) >= MINIMUM_BALANCE;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    public void applyInterest() throws BankException {
        double interest = balance * INTEREST_RATE / 12; // Monthly interest
        deposit(interest);
    }

    public double getMinimumBalance() {
        return MINIMUM_BALANCE;
    }
}