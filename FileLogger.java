
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

// Custom Exception
class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class FileLogger {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 5000;

        try {

            System.out.println("Initial Balance: " + balance);

            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid amount!");
            }

            if (amount > balance) {
                throw new InsufficientBalanceException(
                    "Insufficient Balance!"
                );
            }

            balance = balance - amount;

            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance: " + balance);

            String log = "Withdrawn: " + amount
                    + ", Remaining Balance: " + balance
                    + System.lineSeparator();

            // Write audit log into text file
            Files.writeString(
                Path.of("audit.txt"),
                log,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

        }
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}
