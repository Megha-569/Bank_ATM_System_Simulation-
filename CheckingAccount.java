public class CheckingAccount extends Account 
{
    private double overdraftLimit;
    public CheckingAccount(int accountNumber, String accountHolder,double balance, double overdraftLimit) 
    {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }
    @Override
    public void withdraw(double amount) throws InsufficientFundsException 
    {
        if (amount <= 0) 
        {
            System.out.println("Invalid withdrawal amount!");
            return;
        }
        if (amount > balance + overdraftLimit) 
        {
            throw new InsufficientFundsException("Overdraft limit exceeded!");
        }
        balance -= amount;
        transactions.add(new Transaction("Withdrawal", amount, balance));
        System.out.println("Withdrawal successful!");
    }
    public double getOverdraftLimit() 
    {
        return overdraftLimit;
    }
}
