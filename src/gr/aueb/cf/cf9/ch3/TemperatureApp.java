package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * The user inputs a value of temperature in the console.
 * The console returns if the weather is cold or else the weather is false.
 */
public class TemperatureApp {
    public static void main(String[] args) {

        //Declaration
        Scanner scanner = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.println("PLease insert the current temperature--->");
        temperature = scanner.nextInt();
        isTempBelowZero = temperature < 0;
        System.out.printf("The temperature is below zero: %b", isTempBelowZero);
    }
}