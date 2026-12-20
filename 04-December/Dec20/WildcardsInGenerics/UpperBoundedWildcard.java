
import java.util.*;

public class UpperBoundedWildcard {

    // Accepts Number and its subclasses
    public static void displayNumbers(List<? extends Number> list) {

        for (Number num : list) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {

        List<Integer> integers = Arrays.asList(10, 20, 30);

        List<Double> doubles = Arrays.asList(10.5, 20.5, 30.5);

        List<Float> floats = Arrays.asList(1.5f, 2.5f, 3.5f);

        System.out.println("Integer Values:");
        displayNumbers(integers);

        System.out.println("Double Values:");
        displayNumbers(doubles);

        System.out.println("Float Values:");
        displayNumbers(floats);
    }
}
