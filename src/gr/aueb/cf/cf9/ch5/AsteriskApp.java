package gr.aueb.cf.cf9.ch5;

import java.nio.file.FileSystemNotFoundException;
import java.util.Scanner;

public class AsteriskApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int userChoice = 0;
        int userStarsCount = 0;

        do {
            System.out.println("Please select an number option from the ones below:");
            System.out.println("1.Print n * horizontally");
            System.out.println("2.Print n * vertically");
            System.out.println("3.Print n lines with n *");
            System.out.println("4.Print n lines with 1 to n *");
            System.out.println("5.Print n lines with n to 1 *");
            System.out.println("6.Exit program");
            userChoice = scanner.nextInt();
            if (userChoice != 6){
                System.out.println("Please insert a number of stars to be printed");
                userStarsCount = scanner.nextInt();
            }

            switch (userChoice){
                case 1 -> drawHorizontal(userStarsCount);
                case 2 -> drawVertical(userStarsCount);
                case 3 -> drawNxN(userStarsCount);
                case 4 -> draw1XN(userStarsCount);
                case 5 -> drawNX1(userStarsCount);
            }
        }while(userChoice !=6);
        System.out.println("Thank you for using our Asterisk App. See you!");
    }

    public static void drawHorizontal(int n){
        for(int i = 1 ; i <=n ; i++){
            System.out.print("* ");
        }
        System.out.println();
    }

    public static void drawVertical(int n){
        for(int i = 1 ; i <=n ; i++){
            System.out.println("* ");
        }
        System.out.println();
    }

    public static void drawNxN(int n){
        for(int i = 1 ; i <=n ; i++){
            drawHorizontal(n);
        }
    }

    public static void draw1XN(int n){
        for(int i = 1 ; i <=n ; i++){
            for (int j = 1 ; j<=i; j++){
                System.out.print("* ");
            }

            System.out.println();
        }
        System.out.println();
    }

    public static void drawNX1(int n){
        for(int i = 1 ; i <=n ; i++){
            for (int j = n ; j>=i; j--){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
