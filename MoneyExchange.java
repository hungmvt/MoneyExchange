import java.util.Scanner;

public class MoneyExchange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the amount in USD: ");
        double amountInUSD = scanner.nextDouble();
        if(amountInUSD < 0) {
             System.out.println("Invalid input. Please enter a positive value.");
            return;
        }
        
        double exchangeRate = 23000; // Example exchange rate to VND
        double amountInVND = amountInUSD * exchangeRate;
        System.out.println(amountInUSD + " USD is equal to " + amountInVND + " VND.");
    }
}