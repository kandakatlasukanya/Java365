
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparatorInterface {
    public static void main(String[] args) {

        // Creating an ArrayList
        ArrayList<Integer> numbers = new ArrayList<>();

        // Adding elements
        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Original List: " + numbers);

        // Comparator for ascending order
        Comparator<Integer> ascending = new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a.compareTo(b);
            }
        };

        // Sorting in ascending order
        Collections.sort(numbers, ascending);

        System.out.println("Ascending Order: " + numbers);

        // Comparator for descending order
        Comparator<Integer> descending = new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return b.compareTo(a);
            }
        };

        // Sorting in descending order
        Collections.sort(numbers, descending);

        System.out.println("Descending Order: " + numbers);
    }
}
