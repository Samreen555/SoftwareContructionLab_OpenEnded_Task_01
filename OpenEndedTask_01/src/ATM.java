import java.util.Scanner;
import java.util.ArrayList;

public class ATM {
    private Bank bank;
    private Scanner scanner;
    private Customer currentCustomer;
    private BankAccount currentAccount;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Welcome to Java Bank ATM ===");

        while (true) {
            if (currentCustomer == null) {
                showMainMenu();
            } else if (currentAccount == null) {
                showAccountSelectionMenu();
            } else {
                showAccountOperationsMenu();
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Login");
        System.out.println("2. Register New Customer");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                registerCustomer();
                break;
            case 3:
                System.out.println("Thank you for using Java Bank ATM. Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private void registerCustomer() {
        System.out.println("\n=== Customer Registration ===");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Set your 4-digit PIN: ");
        String pin = scanner.nextLine();

        if (pin.length() != 4 || !pin.matches("\\d+")) {
            System.out.println("PIN must be exactly 4 digits. Registration failed.");
            return;
        }

        Customer newCustomer = bank.registerCustomer(name, pin);
        System.out.println("Registration successful! Your Customer ID is: " + newCustomer.getCustomerId());

        // Automatically create accounts for new customer
        try {
            SavingsAccount savings = new SavingsAccount(newCustomer.getCustomerId(), 100.0);
            CheckingAccount checking = new CheckingAccount(newCustomer.getCustomerId(), 50.0);

            bank.addAccountToCustomer(newCustomer.getCustomerId(), savings);
            bank.addAccountToCustomer(newCustomer.getCustomerId(), checking);

            System.out.println("A Savings Account and Checking Account have been created for you.");
            System.out.println("Savings Account: " + savings.getAccountNumber() + " (Minimum balance: $100)");
            System.out.println("Checking Account: " + checking.getAccountNumber() + " (Overdraft limit: $500)");

        } catch (BankException e) {
            System.out.println("Error creating accounts: " + e.getMessage());
        }
    }

    private void login() {
        System.out.println("\n=== Login ===");
        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        currentCustomer = bank.authenticateCustomer(customerId, pin);

        if (currentCustomer != null) {
            System.out.println("Login successful! Welcome, " + currentCustomer.getName());
            currentCustomer.printAccountSummary();
        } else {
            System.out.println("Login failed. Invalid Customer ID or PIN, or account is blocked.");
            currentCustomer = null;
        }
    }

    private void showAccountSelectionMenu() {
        System.out.println("\n=== Account Selection ===");
        ArrayList<BankAccount> customerAccounts = currentCustomer.getAccountsList();

        for (int i = 0; i < customerAccounts.size(); i++) {
            BankAccount account = customerAccounts.get(i);
            System.out.printf("%d. %s (%s) - Balance: $%.2f\n",
                    i + 1,
                    account.getAccountNumber(),
                    account.getAccountType(),
                    account.getBalance());
        }
        System.out.println((customerAccounts.size() + 1) + ". Logout");
        System.out.print("Select an account: ");

        int choice = getIntInput();

        if (choice >= 1 && choice <= customerAccounts.size()) {
            currentAccount = customerAccounts.get(choice - 1);
            System.out.println("Selected account: " + currentAccount.getAccountNumber());
        } else if (choice == customerAccounts.size() + 1) {
            logout();
        } else {
            System.out.println("Invalid selection.");
        }
    }

    private void showAccountOperationsMenu() {
        System.out.println("\n=== Account Operations ===");
        System.out.println("Account: " + currentAccount.getAccountNumber() +
                " (" + currentAccount.getAccountType() + ")");
        System.out.printf("Balance: $%.2f\n", currentAccount.getBalance());
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Funds");
        System.out.println("3. Withdraw Funds");
        System.out.println("4. View Transaction History");
        System.out.println("5. Print Receipt");
        System.out.println("6. Switch Account");
        System.out.println("7. Logout");
        System.out.print("Choose an option: ");

        int choice = getIntInput();

        try {
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositFunds();
                    break;
                case 3:
                    withdrawFunds();
                    break;
                case 4:
                    viewTransactionHistory();
                    break;
                case 5:
                    printReceipt();
                    break;
                case 6:
                    switchAccount();
                    break;
                case 7:
                    logout();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (BankException e) {
            System.out.println("Operation failed: " + e.getMessage());
        }
    }

    private void checkBalance() {
        System.out.printf("\nCurrent Balance: $%.2f\n", currentAccount.getBalance());
        currentAccount.logTransaction(TransactionType.BALANCE_INQUIRY, 0,
                TransactionStatus.SUCCESS, "Balance inquiry");
    }

    private void depositFunds() throws BankException {
        System.out.print("Enter deposit amount: $");
        double amount = getDoubleInput();

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        currentAccount.deposit(amount);
        System.out.printf("Deposit successful! New balance: $%.2f\n", currentAccount.getBalance());
    }

    private void withdrawFunds() throws BankException {
        System.out.print("Enter withdrawal amount: $");
        double amount = getDoubleInput();

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        currentAccount.withdraw(amount);
        System.out.printf("Withdrawal successful! New balance: $%.2f\n", currentAccount.getBalance());
    }

    private void viewTransactionHistory() {
        currentAccount.printTransactionHistory();
    }

    private void printReceipt() {
        System.out.println("\n=== Transaction Receipt ===");
        System.out.println("Customer: " + currentCustomer.getName());
        System.out.println("Account: " + currentAccount.getAccountNumber());
        System.out.println("Account Type: " + currentAccount.getAccountType());
        System.out.printf("Current Balance: $%.2f\n", currentAccount.getBalance());
        System.out.println("Date: " + java.time.LocalDateTime.now());
        System.out.println("Thank you for banking with us!");
    }

    private void switchAccount() {
        currentAccount = null;
    }

    private void logout() {
        currentCustomer = null;
        currentAccount = null;
        System.out.println("Logged out successfully.");
    }

    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    private double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid amount: ");
            }
        }
    }
}