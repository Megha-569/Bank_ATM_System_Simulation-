public class Main 
{
    public static void main(String[] args) 
    {
        SavingsAccount account = new SavingsAccount(1000,"Meghana",10000,5);
        Customer customer = new Customer("Meghana",100,"1234",account);
        ATM atm = new ATM(customer);
        atm.start();
    }
}
