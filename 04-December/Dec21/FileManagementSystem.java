
import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class FileManagementSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   FILE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create File");
            System.out.println("2. Write to File");
            System.out.println("3. Read File");
            System.out.println("4. Check File");
            System.out.println("5. Display File Information");
            System.out.println("6. List Files");
            System.out.println("7. Delete File");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        createFile();
                        break;

                    case 2:
                        writeFile();
                        break;

                    case 3:
                        readFile();
                        break;

                    case 4:
                        checkFile();
                        break;

                    case 5:
                        fileInformation();
                        break;

                    case 6:
                        listFiles();
                        break;

                    case 7:
                        deleteFile();
                        break;

                    case 8:
                        System.out.println("Program closed.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
            }

        } while (choice != 8);

        sc.close();
    }

    // 1. Create File
    static void createFile() {

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        try {
            File file = new File(name);

            if (file.createNewFile()) {
                System.out.println("File created successfully!");
            } else {
                System.out.println("File already exists.");
            }

        } catch (IOException e) {
            System.out.println("Error creating file: "
                    + e.getMessage());
        }
    }

    // 2. Write to File
    static void writeFile() {

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        System.out.println("Enter content:");
        String content = sc.nextLine();

        try {
            FileWriter writer = new FileWriter(name, true);

            writer.write(content);
            writer.write(System.lineSeparator());

            writer.close();

            System.out.println("Content written successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file: "
                    + e.getMessage());
        }
    }

    // 3. Read File
    static void readFile() {

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        try {
            BufferedReader reader =
                    new BufferedReader(new FileReader(name));

            String line;

            System.out.println("\nFile Content:");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");

        } catch (IOException e) {
            System.out.println("Error reading file: "
                    + e.getMessage());
        }
    }

    // 4. Check File
    static void checkFile() {

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        File file = new File(name);

        if (file.exists()) {

            System.out.println("File exists.");

            if (file.isFile()) {
                System.out.println("It is a regular file.");
            } else if (file.isDirectory()) {
                System.out.println("It is a directory.");
            }

        } else {
            System.out.println("File does not exist.");
        }
    }

    // 5. Display File Information
    static void fileInformation() {

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        File file = new File(name);

        if (file.exists()) {

            System.out.println("\nFILE INFORMATION");
            System.out.println("-------------------------");

            System.out.println("Name: " + file.getName());
            System.out.println("Path: " + file.getAbsolutePath());
            System.out.println("Size: " + file.length() + " bytes");
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
            System.out.println("Executable: " + file.canExecute());
            System.out.println("Hidden: " + file.isHidden());

        } else {
            System.out.println("File not found!");
        }
    }

    // 6. List Files
    static void listFiles() {

        System.out.print("Enter directory path: ");
        String path = sc.nextLine();

        File directory = new File(path);

        if (directory.exists() && directory.isDirectory()) {

            String[] files = directory.list();

            System.out.println("\nFiles and Directories:");

            if (files != null && files.length > 0) {

                for (String file : files) {
                    System.out.println(file);
                }

            } else {
                System.out.println("Directory is empty.");
            }

        } else {
            System.out.println("Invalid directory!");
        }
    }

    // 7. Delete File
    static void deleteFile() {

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        File file = new File(name);

        if (file.exists() && file.isFile()) {

            System.out.print("Are you sure? (yes/no): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("yes")) {

                if (file.delete()) {
                    System.out.println("File deleted successfully!");
                } else {
                    System.out.println("Unable to delete file.");
                }

            } else {
                System.out.println("Deletion cancelled.");
            }

        } else {
            System.out.println("File does not exist or is not a file.");
        }
    }
}
