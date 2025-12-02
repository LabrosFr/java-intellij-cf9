package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * This class runs until it finds all the leap years from 0  up to the one given
 * by the user.
 */
public class LeapYearsRepeat {
    public static void main(String[] args) {
        //Variable Definition
        Scanner scanner = new Scanner(System.in);
        int yearInput = 0;
        int i = 0;
        int leapYearsCount = 0;
        boolean isLeap = false;

        //Commands
        System.out.println("Please input a year, up to which the leap years you want to be calculated.");
        yearInput = scanner.nextInt();
        while (i < yearInput) {
            if (i % 4 == 0) {
                if (i % 400 == 0 || i % 100 != 0) {
                    isLeap = true;
                    System.out.printf("The year %d is a leap year.%n", i);
                    leapYearsCount++;
                }
                else {
                isLeap = false;
                }
            }
            i++;
        }
        System.out.printf("The leap years from year 0 to %d year are %d years.",yearInput,leapYearsCount);
    }
}