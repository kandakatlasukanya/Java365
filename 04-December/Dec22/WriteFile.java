
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {

        try {
            // Create a FileWriter object
            FileWriter writer = new FileWriter("myfile.txt");

            // Write data into the file
            writer.write("Hello World!\n");
            writer.write("Welcome to Java Programming.\n");
            writer.write("This is an example of file handling.");

            // Close the file
            writer.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
