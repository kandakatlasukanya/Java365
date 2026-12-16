class Box<T> {
    T value;

    // Constructor
    Box(T value) {
        this.value = value;
    }

    // Display method
    void display() {
        System.out.println("Value: " + value);
    }
}

public class GenericClass {
    public static void main(String[] args) {

        // Integer type
        Box<Integer> b1 = new Box<>(100);
        b1.display();

        // String type
        Box<String> b2 = new Box<>("Java");
        b2.display();

        // Double type
        Box<Double> b3 = new Box<>(25.5);
        b3.display();
    }
}