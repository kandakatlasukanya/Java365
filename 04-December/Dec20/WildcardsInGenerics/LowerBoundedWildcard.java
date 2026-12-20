
import java.util.*;

public class LowerBoundedWildcard {

    // Accepts Integer or its parent classes
    public static void addNumbers(List<? super Integer> list) {

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("List Elements:");

        for (Object value : list) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        List<Integer> integers = new ArrayList<>();

        List<Number> numbers = new ArrayList<>();

        List<Object> objects = new ArrayList<>();

        System.out.println("Integer List:");
        addNumbers(integers);

        System.out.println("Number List:");
        addNumbers(numbers);

        System.out.println("Object List:");
        addNumbers(objects);
    }
}
