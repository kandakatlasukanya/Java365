
import java.util.*;

public class PriorityQueueOperations {
    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(30);
        pq.add(10);
        pq.add(40);
        pq.add(20);

        System.out.println("Priority Queue: " + pq);

        // Peek operation
        System.out.println("Peek: " + pq.peek());

        // Remove operation
        System.out.println("Removed: " + pq.poll());

        // Display queue
        System.out.println("After deletion: " + pq);

        // Check empty
        System.out.println("Is Empty: " + pq.isEmpty());

        // Insert new element
        pq.add(5);

        System.out.println("After insertion: " + pq);

        // Remove all elements in priority order
        System.out.println("Elements in priority order:");

        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
