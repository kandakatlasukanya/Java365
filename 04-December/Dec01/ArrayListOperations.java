
import java.util.ArrayList;

public class ArrayListOperations {
    public static void main(String[] args) {

        // Create an ArrayList
        ArrayList<String> students = new ArrayList<>();

        // Add elements
        students.add("Amarnath");
        students.add("Rahul");
        students.add("Suresh");
        students.add("Priya");

        // Display ArrayList
        System.out.println("Student List: " + students);

        // Add element at a specific position
        students.add(1, "Kiran");

        System.out.println("After Adding: " + students);

        // Remove an element
        students.remove("Rahul");

        System.out.println("After Removing: " + students);

        // Access an element
        System.out.println("First Student: " + students.get(0));

        // Display size
        System.out.println("Total Students: " + students.size());

        // Traverse ArrayList
        System.out.println("All Students:");

        for (String student : students) {
            System.out.println(student);
        }
    }
}
