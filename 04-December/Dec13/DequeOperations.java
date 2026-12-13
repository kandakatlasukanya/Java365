
import java.util.*;

public class DequeOperations {
    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();

        // Insert elements
        dq.addFirst(10);
        dq.addLast(20);
        dq.addFirst(5);
        dq.addLast(30);

        System.out.println("Deque: " + dq);

        // Access elements
        System.out.println("First: " + dq.getFirst());
        System.out.println("Last: " + dq.getLast());

        // Delete elements
        dq.removeFirst();
        dq.removeLast();

        System.out.println("After deletion: " + dq);

        // Check size
        System.out.println("Size: " + dq.size());

        // Check empty
        System.out.println("Is Empty: " + dq.isEmpty());
    }
}
