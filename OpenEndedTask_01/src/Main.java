// Main.java
public class Main {
    public static void main(String[] args) {
        try {
            // Initialize the bank system
            Bank bank = new Bank();

            // Create and start the ATM
            ATM atm = new ATM(bank);

            // Start the ATM interface
            atm.start();

        } catch (Exception e) {
            System.out.println("System error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}