import java.util.ArrayList;
public abstract class Account 
{
    protected int accountNumber;
    protected String accountHolder;
    protected double balance;
    protected ArrayList<Transaction> transactions;
    public Account(int accountNumber, String accountHolder, double balance) 
    {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }
    public abstract void withdraw(double amount) throws InsufficientFundsException;
    public void deposit(double amount) 
    {
        if (amount <= 0) 
        {
            System.out.println("Invalid deposit amount!");
            return;
        }
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, balance));
        System.out.println("Deposit successful!");
    }
    public double getBalance() 
    {
        return balance;
    }
    public int getAccountNumber() 
    {
        return accountNumber;
    }
    public String getAccountHolder() 
    {
        return accountHolder;
    }
    public void displayBalance() 
    {
        System.out.println("Current Balance: Rs. " + balance);
    }
    public void displayTransactionHistory() 
    {
        System.out.println("\n===== TRANSACTION HISTORY =====");
        if (transactions.isEmpty()) 
        {
            System.out.println("No transactions available.");
            return;
        }
        for (Transaction transaction : transactions) 
        {
        transaction.displayTransaction();
        }
    }
}
