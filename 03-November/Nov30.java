
import java.io.*;
import java.util.Scanner;

class Nov30 {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        // Writing student records into file
        FileWriter fw = new FileWriter("students.txt", true);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        fw.write("Name: " + name + "\n");
        fw.write("Roll Number: " + roll + "\n");
        fw.write("Marks: " + marks + "\n");
        fw.write("-------------------\n");

        fw.close();

        System.out.println("\nStudent Record Saved Successfully!");

        // Reading student records from file
        FileReader fr = new FileReader("students.txt");
        BufferedReader br = new BufferedReader(fr);

        String line;

        System.out.println("\nStudent Records:");

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
        sc.close();
    }
}
