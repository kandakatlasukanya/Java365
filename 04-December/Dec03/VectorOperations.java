
import java.util.*;

public class VectorOperations {
    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>();

        // Add elements
        v.add(10);
        v.add(20);
        v.add(30);
        v.add(40);

        System.out.println("Vector: " + v);

        // Add element at specific position
        v.add(2, 25);
        System.out.println("After Insertion: " + v);

        // Access element
        System.out.println("Element at index 1: " + v.get(1));

        // Update element
        v.set(1, 15);
        System.out.println("After Updating: " + v);

        // Remove element
        v.remove(2);
        System.out.println("After Removal: " + v);

        // Search element
        System.out.println("Contains 30: " + v.contains(30));

        // Size of vector
        System.out.println("Size: " + v.size());

        // Display elements
        System.out.println("Vector Elements:");
        for (int i = 0; i < v.size(); i++) {
            System.out.println(v.get(i));
        }

        // Check whether vector is empty
        System.out.println("Is Empty: " + v.isEmpty());

        // Clear vector
        v.clear();
        System.out.println("After Clearing: " + v);
    }
}
