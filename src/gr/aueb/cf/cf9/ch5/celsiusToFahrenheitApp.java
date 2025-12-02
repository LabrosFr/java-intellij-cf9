package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

/**
 * This app converts a user input from Celsius To Fahrenheit.
 */
public class celsiusToFahrenheitApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float outFahrenheit = 0;
        System.out.println("Enter the value in Celsius you would like to convert to Fahrenheit:");
        outFahrenheit = celsiusToFahrenheit(scanner.nextFloat());
        System.out.printf("These Celsius degrees equal %f degrees in Fahrenheit", outFahrenheit);

    }

    public static float celsiusToFahrenheit(float userInputCelsius){
        float toFahrenheit = (userInputCelsius * 9/5) +32;
        return  toFahrenheit;
    }
}
