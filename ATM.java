import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class ATM {

    // Helper class for the Bank Account (Requirement 4)
    private static class BankAccount {
        private double balance;

        // Constructor
        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        // Getter method (Requirement 5)
        public double getBalance() {
            return balance;
        }

        // Method to add funds (Part of Requirement 3)
        public void deposit(double amount) {
            this.balance += amount;
        }

        // Method to subtract funds (Part of Requirement 3)
        public void withdraw(double amount) {
            this.balance -= amount;
        }
    }
    
    // ATM Class Implementation (Requirement 1)
    private BankAccount account;
    private Scanner scanner;
    // Formats currency for clear display (Requirement 7)
    private NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);

    // ATM Constructor (Requirement 5)
    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    // Method for checking the balance (Requirement 3)
    public void checkBalance() {
        System.out.println("\n💰 Your current balance is: " + currencyFormatter.format(account.getBalance()));
    }

    // Method for depositing (Requirement 3)
    public void deposit(double amount) {
        // Input validation (Requirement 6)
        if (amount <= 0) {
            System.out.println("\n❌ Deposit amount must be positive.");
            return;
        }

        account.deposit(amount);
        // Success message (Requirement 7)
        System.out.println("\n✅ Successfully deposited: " + currencyFormatter.format(amount));
        checkBalance();
    }

    // Method for withdrawing (Requirement 3 & 6)
    public void withdraw(double amount) {
        // Input validation (Requirement 6)
        if (amount <= 0) {
            System.out.println("\n❌ Withdrawal amount must be positive.");
            return;
        }

        double currentBalance = account.getBalance();

        // Validate sufficient balance (Requirement 6)
        if (amount > currentBalance) {
            System.out.println("\n❌ Transaction failed: Insufficient balance.");
            System.out.println("   Available balance: " + currencyFormatter.format(currentBalance)); // Requirement 7
        } else {
            account.withdraw(amount);
            // Success message (Requirement 7)
            System.out.println("\n✅ Successfully withdrew: " + currencyFormatter.format(amount));
            checkBalance();
        }
    }

    // Displays the main menu (Requirement 2)
    public void displayMenu() {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("    Welcome to the ATM Interface");
        System.out.println("=".repeat(30));
        System.out.println("1. 💸 Withdraw");
        System.out.println("2. 💳 Deposit");
        System.out.println("3. 💰 Check Balance");
        System.out.println("4. 🚪 Exit");
        System.out.println("=".repeat(30));
    }

    // Main execution loop
    public void run() {
        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice (1-4): ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                
                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter amount to withdraw: $");
                            double withdrawAmount = scanner.nextDouble();
                            withdraw(withdrawAmount);
                            break;
                        case 2:
                            System.out.print("Enter amount to deposit: $");
                            double depositAmount = scanner.nextDouble();
                            deposit(depositAmount);
                            break;
                        case 3:
                            checkBalance();
                            break;
                        case 4:
                            System.out.println("\n👋 Thank you for using the ATM. Goodbye!");
                            break;
                        default:
                            System.out.println("\n❌ Invalid choice. Please select 1, 2, 3, or 4.");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("\n⚠️ Invalid input. Please enter a valid number for the amount.");
                    scanner.next(); // Consume the invalid input
                }

            } else {
                System.out.println("\n❌ Invalid choice. Please enter a number.");
                scanner.next(); // Consume the invalid input
                choice = 0; // Loop again
            }

        } while (choice != 4);
        
        scanner.close();
    }

    // Main method to start the program
    public static void main(String[] args) {
        // Initialize account with a starting balance
        BankAccount userAccount = new BankAccount(500.00);

        // Create and run the ATM
        ATM atmMachine = new ATM(userAccount);
        atmMachine.run();
    }
}