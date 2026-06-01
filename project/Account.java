// Account.java - Represents a bank account
public class Account {
    private String accountNumber;
    private Customer customer;
    private double balance;
    private String accountType; // "Savings" or "Checking"
    
    // Constructor
    public Account(String accountNumber, Customer customer, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
        this.accountType = accountType;
    }
    
    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✓ Deposit successful! Amount: " + amount);
            System.out.println("  New Balance: " + balance);
        } else {
            System.out.println("✗ Invalid amount! Amount must be greater than 0");
        }
    }
    
    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✓ Withdrawal successful! Amount: " + amount);
            System.out.println("  New Balance: " + balance);
            return true;
        } else if (amount > balance) {
            System.out.println("✗ Insufficient balance! Your balance: " + balance);
            return false;
        } else {
            System.out.println("✗ Invalid amount!");
            return false;
        }
    }
    
    // Check balance
    public void checkBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + customer.getName());
        System.out.println("Account Type: " + accountType);
        System.out.println("Current Balance: " + balance);
    }
    
    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", customer=" + customer.getName() +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
