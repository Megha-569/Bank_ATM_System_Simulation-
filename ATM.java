import java.util.Scanner;
public class ATM 
{
    private Customer customer;
    private Scanner sc;
    public ATM(Customer customer) 
    {
        this.customer = customer;
        this.sc = new Scanner(System.in);
    }
    public void start() 
    {
        System.out.println("\n===== WELCOME TO JAVA ATM =====");
        System.out.print("Enter your PIN: ");
        String enteredPin = sc.nextLine();
        if (!customer.verifyPin(enteredPin)) 
        {
            System.out.println("Incorrect PIN! Access Denied.");
            return;
        }
        System.out.println("\nWelcome, " + customer.getCustomerName());
        int choice;
         do 
         {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) 
            {
                case 1:
                    customer.getAccount().displayBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    customer.getAccount().deposit(deposit);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();
                    try 
                    {
                        customer.getAccount().withdraw(withdraw);
                    } 
                    catch (InsufficientFundsException e) 
                    {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    if (customer.getAccount() instanceof SavingsAccount) 
                    {
                        SavingsAccount savings = (SavingsAccount) customer.getAccount();
                        savings.calculateInterest();
                    }
                    else 
                    {
                        System.out.println("Interest is available only for Savings Account.");
                    }
                    break;
                case 5:
                    customer.getAccount().displayTransactionHistory();
                    break;
                case 6:
                    System.out.println("Thank you for using Java ATM!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } 
        while (choice != 6);
    }
}
