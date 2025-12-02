package gr.aueb.cf.cf9.ch2;

public class IntApp {
    public static void main(String[] args) {
        System.out.printf("Type:int,Bytes: %,d, Size: %,d bits, Min %,d, Max %,d,\n",Integer.BYTES, Integer.SIZE,Integer.MIN_VALUE,Integer.MAX_VALUE );

        System.out.printf("Type:byte,Bytes: %,d, Size: %,d bits, Min %,d, Max %,d,\n",Byte.BYTES, Byte.SIZE,Byte.MIN_VALUE,Byte.MAX_VALUE );
        System.out.printf("Type:short,Bytes: %,d, Size: %2d bits, Min %,d, Max %,d,\n",Short.BYTES, Short.SIZE,Short.MIN_VALUE,Short.MAX_VALUE );
        System.out.printf("Type:long,Bytes: %,d, Size: %,d bits, Min %,d, Max %,d,\n",Long.BYTES, Long.SIZE,Long.MIN_VALUE,Long.MAX_VALUE );

    }
}
