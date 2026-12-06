import java.util.*;

public class TreeSetOperations {
    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(50);
        set.add(20);
        set.add(40);
        set.add(10);
        set.add(30);

        System.out.println("TreeSet: " + set);
        set.remove(20);
        System.out.println("After remove: " + set);
        System.out.println(set.contains(30));

        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());

        System.out.println("Size: " + set.size());
        System.out.println("Descending: " + set.descendingSet());
        set.pollFirst();
        System.out.println("After pollFirst: " + set);

        set.clear();
        System.out.println("After clear: " + set);
    }
}