package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * Converts a given value of USD to Euro currency.
 * The user gives an input in the type of int and the app outputs to the console the calculated value in
 * United States dollars.
 */
public class EuroToUSDConverterApp {
    public static void main(String[] args) {

        //Declarations
        final int CENTS_TO_DOLLARS = 100;
        final int EUROS_TO_CENTS = 99;
        Scanner scanner = new Scanner(System.in);
        int euroTotal = 0;
        int dollarsTotal = 0;
        int centsTotal = 0;
        int remainingCents = 0;

        System.out.println("Please insert a value in EUROs-->");
        euroTotal = scanner.nextInt();
        centsTotal = euroTotal * EUROS_TO_CENTS;
        dollarsTotal = (euroTotal * EUROS_TO_CENTS)/ CENTS_TO_DOLLARS;
        remainingCents = centsTotal % CENTS_TO_DOLLARS;

        System.out.printf("%d EUROS equal %d USD and %d cents",euroTotal,dollarsTotal,remainingCents);
    }
}
