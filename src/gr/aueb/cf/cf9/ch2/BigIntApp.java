package gr.aueb.cf.cf9.ch2;

import java.math.BigInteger;

public class BigIntApp {
    public static void main(String[] args) {
        BigInteger bigNum = new BigInteger("1209332932456564553");
        BigInteger bigNum2 = new BigInteger("1234455532587908653");
        BigInteger bigResult;

        bigResult = bigNum.add(bigNum2);
        System.out.printf("Result %,d", bigResult);
    }
}
