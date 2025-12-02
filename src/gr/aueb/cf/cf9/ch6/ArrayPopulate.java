package gr.aueb.cf.cf9.ch6;

public class ArrayPopulate {
    public static void main(String[] args) {
        int[] ages = new int[5];

        ages[0] = 2;
        ages[1] = 6;
        ages[2] = 5;
        ages[3] = 8;
        ages[4] = 17;

        for (int i = 0; i<ages.length; i++){
            System.out.println(ages[i] +",");
        }
    }
}
