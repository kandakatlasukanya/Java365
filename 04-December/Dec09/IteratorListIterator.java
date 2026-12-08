import java.util.*;

class IteratorListIterator {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("Java");
        list.add("Python");
        list.add("C++");

        // Iterator
        System.out.println("Using Iterator:");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ListIterator
        System.out.println("\nUsing ListIterator - Forward:");

        ListIterator<String> litr = list.listIterator();

        while (litr.hasNext()) {
            System.out.println(litr.next());
        }

        System.out.println("\nUsing ListIterator - Backward:");

        while (litr.hasPrevious()) {
            System.out.println(litr.previous());
        }
    }
}