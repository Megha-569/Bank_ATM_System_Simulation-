import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Transaction 
{
    private String transactionType;
    private double amount;
    private double resultingBalance;
    private LocalDateTime timestamp;
    public Transaction(String transactionType, double amount,double resultingBalance) 
    {
        this.transactionType = transactionType;
        this.amount = amount;
        this.resultingBalance = resultingBalance;
        this.timestamp = LocalDateTime.now();
    }
    public void displayTransaction() 
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("Type: " + transactionType);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Balance: Rs. " + resultingBalance);
        System.out.println("Date & Time: " + timestamp.format(formatter));
        System.out.println("--------------------------");
    }
}
