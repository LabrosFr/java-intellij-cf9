package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/*
The program converts hours ,that the user gives, to minutes and seconds.
 */
public class HoursToMinSecs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int SECS_TO_HOURS = 3600;
        final  int MINUTES_TO_HOURS = 60;
        int inputHours = 0;
        int resultMins = 0;
        int resultSecs = 0;

        System.out.println("Please enter time in Hours.");
        inputHours = scanner.nextInt();
        resultMins = inputHours * MINUTES_TO_HOURS;
        resultSecs = inputHours * SECS_TO_HOURS;
        System.out.printf("%d hours are %,d minutes and %,d seconds!Good Night!", inputHours,resultMins,resultSecs);
    }
}
