package gr.aueb.cf.cf9.ch2;
/*
Calculates the weight in grams from a value in Kilos given by use input.
 */
import java.util.Scanner;

public class KilosToGramsApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        final int GRAMS_TO_KILO = 1000;
        int inputKilos = 0;
        int gramResults = 0;

        System.out.println("Please give a quantity in kilos");
        inputKilos = scanner.nextInt();
        gramResults = inputKilos*GRAMS_TO_KILO;
        System.out.printf("%d kilos are %d grams", inputKilos,gramResults);
    }
}
