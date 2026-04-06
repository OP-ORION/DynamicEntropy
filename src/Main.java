import java.awt.*;

public class Main {
    public static void main(String[] args) {
        EventQueue.invokeLater(()-> {
            try {
                print();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    public static void print(){
        System.out.println("Hello World!");
    }
}
