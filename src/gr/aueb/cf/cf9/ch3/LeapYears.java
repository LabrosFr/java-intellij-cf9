package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * This class calculates if the year, given by the user is a leap year
 */
public class LeapYears {
    public static void main(String[] args) {
        //Variable Definition
        Scanner scanner = new Scanner(System.in);
        int yearInput = 0;
        boolean isLeap = false;

        //Commands
        System.out.println("Please input a year.");
        yearInput = scanner.nextInt();

        if (yearInput % 4 == 0){
            if ( yearInput % 400 == 0 || yearInput % 100 != 0){
                isLeap = true;
            }
            else { //Do I need this else statement?
                isLeap = false;
            }
        }
        else {
            isLeap = false;
        }
        if (isLeap){
            System.out.printf("The year %d is a leap year.",yearInput);
        }
        else{
            System.out.printf("The year %d is NOT a leap year.",yearInput);
        }
    }
}
