package gr.aueb.cf.cf9.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

public class FinallyApp {
    public static void main(String[] args) {
//        Scanner userInput = new Scanner(System.in);
        int num = 0;

        //try without resources
//        try {
//            num =userInput.nextInt();
//            System.out.println("num = "+ num);
//        }catch (InputMismatchException e){
//            System.err.println("Error: " + e.getMessage());
//            e.printStackTrace();
//        }finally {
//            try {
//              if (userInput !=null){
//                  userInput.close();
//              }
//            }catch (Exception e){
//                System.err.println("Error:" + e.getMessage());
//                e.printStackTrace();
//            }
//        }
        //Try with resources
        try (Scanner scanner = new Scanner(System.in)){
            num = scanner.nextInt();
            System.out.println("num =" + num);
        }catch (InputMismatchException e){
            System.err.println("Error"+ e.getMessage());
            e.printStackTrace();
        }
    }
}
