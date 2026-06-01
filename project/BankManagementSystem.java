// BankManagementSystem.java - Main program with interactive menu
import java.util.Scanner;

public class BankManagementSystem {
    private static Bank bank;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        bank = new Bank("National Bank of India");
        scanner = new Scanner(System.in);
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   WELCOME TO BANK MANAGEMENT SYSTEM    ║");
        System.out.println("║        National Bank of India          ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    registerNewCustomer();
                    break;
                case 2:
                    createNewAccount();
                    break;
                case 3:
                    depositMoney();
                    break;
                case 4:
                    withdrawMoney();
                    break;
                case 5:
                    checkAccountBalance();
                    break;
                case 6:
                    transferMoney();
                    break;
                case 7:
                    bank.displayAllCustomers();
                    break;
                case 8:
                    bank.displayAllAccounts();
                    break;
                case 9:
                    System.out.println("\n✓ Thank you for using our banking service!");
                    System.out.println("  Have a great day!");
                    running = false;
                    break;
                default:
                    System.out.println("✗ Invalid choice! Please try again.\n");
            }
        }
        scanner.close();
    }
    
    // Display main menu
    private static void displayMenu() {
      System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║           MAIN MENU                    ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1. Register New Customer               ║");
        System.out.println("║ 2. Create New Account                  ║");
        System.out.println("║ 3. Deposit Money                       ║");
        System.out.println("║ 4. Withdraw Money                      ║");
        System.out.println("║ 5. Check Account Balance               ║");
        System.out.println("║ 6. Transfer Money                      ║");
        System.out.println("║ 7. View All Customers                  ║");
        System.out.println("║ 8. View All Accounts                   ║");
        System.out.println("║ 9. Exit                                ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Enter your choice: ");
    }
    
    // Get user input as integer
    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    // Register new customer
    private static void registerNewCustomer() {
        System.out.println("\n===== Register New Customer =====");
        
        System.out.print("Enter Customer ID: ");
        int customerId = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phoneNumber = scanner.nextLine();
        
        Customer customer = new Customer(customerId, name, email, phoneNumber);
        bank.addCustomer(customer);
    }
    
    // Create new account
    private static void createNewAccount() {
        System.out.println("\n===== Create New Account =====");
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter Customer ID: ");
        int customerId = Integer.parseInt(scanner.nextLine());
        
        Customer customer = bank.findCustomer(customerId);
        if (customer == null) return;
        
        System.out.print("Enter Initial Balance: ");
        double initialBalance = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Enter Account Type (Savings/Checking): ");
        String accountType = scanner.nextLine();
        
        bank.createAccount(accountNumber, customer, initialBalance, accountType);
    }
    
    // Deposit money
    private static void depositMoney() {
        System.out.println("\n===== Deposit Money =====");
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = bank.findAccount(accountNumber);
        if (account == null) return;
        
        System.out.print("Enter Amount to Deposit: ");
        double amount = Double.parseDouble(scanner.nextLine());
        
        account.deposit(amount);
    }
    
    // Withdraw money
    private static void withdrawMoney() {
        System.out.println("\n===== Withdraw Money =====");
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = bank.findAccount(accountNumber);
        if (account == null) return;
        
        System.out.print("Enter Amount to Withdraw: ");
        double amount = Double.parseDouble(scanner.nextLine());
        
        account.withdraw(amount);
    }
    
    // Check account balance
    private static void checkAccountBalance() {
        System.out.println("\n===== Check Balance =====");
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = bank.findAccount(accountNumber);
        if (account == null) return;
        
        System.out.println();
        account.checkBalance();
    }
    
    // Transfer money
    private static void transferMoney() {
        System.out.println("\n===== Transfer Money =====");
        
        System.out.print("Enter From Account Number: ");
        String fromAccount = scanner.nextLine();
        
        System.out.print("Enter To Account Number: ");
        String toAccount = scanner.nextLine();
        
        System.out.print("Enter Amount to Transfer: ");
        double amount = Double.parseDouble(scanner.nextLine());
        
        System.out.println();
        bank.transferMoney(fromAccount, toAccount, amount);
    }
}
