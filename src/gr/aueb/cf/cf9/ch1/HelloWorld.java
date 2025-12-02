package gr.aueb.cf.cf9.ch1;
/**
* The class prints "HelloWorld"
*/
public class HelloWorld {
    public static void main(String[] args) {
       int number = 0 ;
       int secondNumber;
       number = 10;
       secondNumber = 2;
       String sentence = "Labros";
        System.out.println("Hello world! "+ number+ sentence + " "+ secondNumber );

    }

    /**
     *Adds 2 numbers and prints the result.
     */
    public static class AddApp {
        public static void main(String[] args) {
            int numberOne = 0;
            int numberTwo = 0;
            int addResult = 0;
            numberOne = 10;
            numberTwo = 15;
            addResult = numberOne + numberTwo;

            System.out.println(addResult);
            System.out.printf("The result of %d and %d is %d \n", numberOne, numberTwo,addResult);
        }
    }
}
