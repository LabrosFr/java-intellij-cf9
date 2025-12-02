package gr.aueb.cf.cf9.ch8;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * The (@link BankApp) provides only one service,
 * the deposit service.
 */
public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double amount = 0.0;
        try{
            System.out.println("Please enter an amount to deposit: ");
        amount = scanner.nextDouble();
        deposit(amount);
        }catch (Exception e){
            System.out.println("Cannot deposit a negative value");

        }
    }

    /**
     * Deposits an amount of money
     * @param amount    The amount to deposit.
     * @throws Exception if the amount is negative.
     */
    public static void deposit(double amount) throws Exception{
        try {
            if (amount < 0) throw new Exception("Amount cannot be negative");
            balance += amount;
            System.out.println("The amount deposited is" + amount);
            System.out.println("Account balance is" + balance);
        }catch (Exception e){
            System.err.println(LocalDateTime.now()+ "\n" + e.getMessage());
            throw e; //re-throwing exception
        }
    }
}
