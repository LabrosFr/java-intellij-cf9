package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

/**
 * The exception (@link java.u)Happens when the (@link java.util.Scanner)
 * fails to read the correct data type.
 */
public class InputExceptionMismatch {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        int num = 0;

        System.out.println("Please enter one int: ");
        while (!userInput.hasNextInt()){
            System.out.println("Invalid input inserted. Please give a valid number");
            userInput.nextLine();
        }
        System.out.println("Num: " + num);
    }
}
