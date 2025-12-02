package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/*
Java's Math class contains math functions to facilitate the use of certain mathematic calculations.
 */
public class MathApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;

        System.out.println("Please enter two integers.");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        System.out.printf("The minimum number between %d and %d is %d%n",num1,num2,Math.min(num1,num2));
        System.out.printf("The maximum number between %d and %d is %d%n",num1,num2,Math.max(num1,num2));
    }
}