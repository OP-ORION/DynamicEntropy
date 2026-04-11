import javax.swing.*;
import java.awt.*;
import java.io.File;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;             // Import the Scanner class to read text files

public class Main {

    public static int i = 0;
    public static void main(String[] args) {
        EventQueue.invokeLater(()-> {
            try {
                new ConstructFrame(1000,1000);
                print();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    public static void print() throws InterruptedException, IOException {
        long t = System.currentTimeMillis();
        File myObj = new File("/home/pl4nno0rd3r/Desktop/DynamicEntropy/filename.txt");

        Scanner myReader = new Scanner(myObj);
        long last = myReader.nextLong();

        myReader.close();

        FileWriter fileWriter = new FileWriter(myObj);

        System.out.println(t-last);

        String toWrite = "" + t;
        fileWriter.write(toWrite,0,(toWrite).length());

        fileWriter.close();


    }
}
