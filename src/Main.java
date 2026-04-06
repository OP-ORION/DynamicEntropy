import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text files

public class Main {

    public static int i = 0;
    public static void main(String[] args) {
        EventQueue.invokeLater(()-> {
            try {
                print();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    public static void print() throws InterruptedException, FileNotFoundException {
        System.out.println(System.currentTimeMillis());
        System.out.println("Working Directory = " + System.getProperty("user.dir"));
        File myObj = new File("/Desktop/DynamicEntropy/src/filename.txt");
        System.out.println(myObj);

        Scanner myReader = new Scanner(myObj);
        System.out.println(myReader.nextLine());

    }
}
