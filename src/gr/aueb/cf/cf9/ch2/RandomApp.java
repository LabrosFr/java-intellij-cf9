package gr.aueb.cf.cf9.ch2;
/*
Generates a random integer between 1-6 to simulate the functionality of a die.
 */
public class RandomApp {
    public static void main(String[] args) {
        int die = 0;

        die = (int)(Math.random()*6)+1;
        System.out.println("Die result:"+die);
    }
}
