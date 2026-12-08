
import java.util.*;

public class TreeMapOperations {
    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();

        // 1. Add elements
        map.put(3, "Java");
        map.put(1, "Python");
        map.put(2, "C++");
        System.out.println("TreeMap: " + map);

        // 2. Access an element
        System.out.println("Value of key 2: " + map.get(2));

        // 3. Remove an element
        map.remove(3);
        System.out.println("After removing: " + map);

        // 4. Check key
        System.out.println("Contains key 1: " + map.containsKey(1));

        // 5. Check value
        System.out.println("Contains value Java: " + map.containsValue("Java"));

        // 6. First key
        System.out.println("First key: " + map.firstKey());

        // 7. Last key
        System.out.println("Last key: " + map.lastKey());

        // 8. Display all elements
        System.out.println("All elements: " + map);

        // 9. Size
        System.out.println("Size: " + map.size());

        // 10. Clear
        map.clear();
        System.out.println("After clear: " + map);
    }
}
