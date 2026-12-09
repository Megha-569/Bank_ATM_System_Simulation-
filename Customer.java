public class Customer 
{
    private String customerName;
    private int customerId;
    private String pin;
    private Account account;
    public Customer(String customerName, int customerId, String pin, Account account) 
    {
        this.customerName = customerName;
        this.customerId = customerId;
        this.pin = pin;
        this.account = account;
    }
    public boolean verifyPin(String enteredPin) 
    {
        return pin.equals(enteredPin);
    }
    public String getCustomerName() 
    {
        return customerName;
    }
    public int getCustomerId() 
    {
        return customerId;
    }
    public Account getAccount() 
    {
        return account;
    }
}
