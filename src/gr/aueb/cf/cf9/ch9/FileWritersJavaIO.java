package gr.aueb.cf.cf9.ch9;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWritersJavaIO {
    public static void main(String[] args) {

    }
    public static void fileWriter (String file) throws IOException{
        try (FileWriter fw = new FileWriter(file)){
            fw.write("Hello world!");
            fw.flush();
        }catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
    public static void bufferedWriter(String file) throws IOException{

    }
}
