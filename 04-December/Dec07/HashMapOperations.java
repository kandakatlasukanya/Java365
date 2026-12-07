
import java.util.HashMap;
import java.util.Map;

public class HashMapOperations {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // 1. Insert elements
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");
        System.out.println("HashMap: " + map);

        // 2. Access element
        System.out.println("Value of key 2: " + map.get(2));

        // 3. Update element
        map.put(2, "Orange");
        System.out.println("After Update: " + map);

        // 4. Remove element
        map.remove(3);
        System.out.println("After Remove: " + map);

        // 5. Check key
        System.out.println("Contains key 1: " + map.containsKey(1));

        // 6. Check value
        System.out.println("Contains Apple: " + map.containsValue("Apple"));

        // 7. Find size
        System.out.println("Size: " + map.size());

        // 8. Traverse HashMap
        System.out.println("HashMap Elements:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 9. Check empty
        System.out.println("Is Empty: " + map.isEmpty());

        // 10. Clear HashMap
        map.clear();
        System.out.println("After Clear: " + map);
    }
}
