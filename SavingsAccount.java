public class SavingsAccount extends Account 
{
    private double interestRate;
    public SavingsAccount(int accountNumber, String accountHolder,double balance, double interestRate) 
    {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }
    @Override
    public void withdraw(double amount) throws InsufficientFundsException 
    {
        if (amount <= 0) 
        {
            System.out.println("Invalid withdrawal amount!");
            return;
        }
        if (amount > balance) 
        {
            throw new InsufficientFundsException("Insufficient balance!");
        }
        balance -= amount;
        transactions.add(new Transaction("Withdrawal", amount, balance));
        System.out.println("Withdrawal successful!");
    }
    public void calculateInterest() 
    {
        double interest = balance * interestRate / 100;
        balance += interest;
        transactions.add(new Transaction("Interest", interest, balance));
        System.out.println("Interest added: Rs. " + interest);
    }
}
