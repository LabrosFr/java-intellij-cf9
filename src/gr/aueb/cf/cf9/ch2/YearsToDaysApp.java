package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/*
 The user inputs his age in years and the algorithm returns it to days.
 1 year is 365 for this example.
 */
public class YearsToDaysApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEAR = 365;

        System.out.println("Please insert you age");
        inputAgeInYears = scanner.nextInt();
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        System.out.printf("You are %d days old!!!",ageInDays);
    }
}
