
import java.util.*;

public class UnboundedWildcard {

    // Accepts any type of list
    public static void display(List<?> list) {

        for (Object value : list) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30);

        List<String> names = Arrays.asList("Amar", "Rahul", "Ravi");

        List<Double> marks = Arrays.asList(85.5, 90.5, 95.5);

        System.out.println("Integer List:");
        display(numbers);

        System.out.println("String List:");
        display(names);

        System.out.println("Double List:");
        display(marks);
    }
}
