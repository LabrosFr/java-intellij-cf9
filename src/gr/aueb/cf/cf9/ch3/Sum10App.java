package gr.aueb.cf.cf9.ch3;
/**
 * Calculates the sum of 1 - 10.
 */
public class Sum10App {
    public static void main(String[] args) {
        int i=1;
        int sum = 0;
        while (i<=10){
            sum = sum+i; // or sum += i
            i++;
        }
        System.out.printf("The sum is %d", sum);
    }
}
