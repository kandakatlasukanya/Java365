
import java.util.*;

class Student implements Comparable<Student> {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    // Overriding compareTo() method
    public int compareTo(Student s) {
        return Integer.compare(this.marks, s.marks);
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(85));
        list.add(new Student(65));
        list.add(new Student(95));
        list.add(new Student(75));

        // Sorting
        Collections.sort(list);

        // Displaying sorted marks
        for (Student s : list) {
            System.out.println(s.marks);
        }
    }
}
