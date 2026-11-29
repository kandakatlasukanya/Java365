
import java.io.*;

public class Nov29 {
    public static void main(String[] args) {
        try {
            FileInputStream fis =
                new FileInputStream("input.txt");

            FileOutputStream fos =
                new FileOutputStream("output.txt");

            int data;

            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            fis.close();
            fos.close();

            System.out.println("File copied successfully!");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
