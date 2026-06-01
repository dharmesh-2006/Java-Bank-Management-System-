// Bank.java - Represents the bank and manages all operations
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private List<Customer> customers;
    private List<Account> accounts;
    
    // Constructor
    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = new ArrayList<>();
        this.accounts = new ArrayList<>();
    }
    
    // Add a new customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("✓ Customer registered: " + customer.getName());
    }
    
    // Create a new account
    public void createAccount(String accountNumber, Customer customer, 
                             double initialBalance, String accountType) {
        Account account = new Account(accountNumber, customer, initialBalance, accountType);
        accounts.add(account);
        System.out.println("✓ Account created successfully!");
        System.out.println("  Account Number: " + accountNumber);
        System.out.println("  Initial Balance: " + initialBalance);
    }
    
    // Find account by account number
    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        System.out.println("✗ Account not found!");
        return null;
    }
    
    // Find customer by customer ID
    public Customer findCustomer(int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }
        System.out.println("✗ Customer not found!");
        return null;
    }
    
    // Display all customers
    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered yet.");
            return;
        }
        System.out.println("\n===== All Customers =====");
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
    
    // Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts created yet.");
            return;
        }
        System.out.println("\n===== All Accounts =====");
        for (Account account : accounts) {
            System.out.println(account);
        }
    }
    
    // Transfer money between accounts
    public void transferMoney(String fromAccountNumber, String toAccountNumber, double amount) {
        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);
        
        if (fromAccount != null && toAccount != null) {
            if (fromAccount.withdraw(amount)) {
                toAccount.deposit(amount);
                System.out.println("✓ Transfer completed from " + fromAccountNumber + 
                                 " to " + toAccountNumber);
            } else {
                System.out.println("✗ Transfer failed!");
            }
        }
    }
    
    // Get bank name
    public String getBankName() {
        return bankName;
    }
}
