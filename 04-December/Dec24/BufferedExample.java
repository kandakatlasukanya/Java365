
import java.io.*;

public class BufferedExample {
    public static void main(String[] args) {

        try {
            // Writing data into input.txt
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("input.txt"));

            bw.write("Hello Java");
            bw.newLine();
            bw.write("Welcome to BufferedReader and BufferedWriter");
            bw.newLine();
            bw.write("This is a Java program");

            bw.close();

            // Reading data from input.txt
            BufferedReader br = new BufferedReader(
                    new FileReader("input.txt"));

            // Writing read data into output.txt
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("output.txt"));

            String line;

            System.out.println("Reading data from file:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);

                writer.write(line);
                writer.newLine();
            }

            br.close();
            writer.close();

            System.out.println("Data copied successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
