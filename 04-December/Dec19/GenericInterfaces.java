// Creating a generic interface
interface Data<T> {

    void display(T value);
}

// Implementing interface for Integer
class IntegerData implements Data<Integer> {

    public void display(Integer value) {
        System.out.println("Integer Value: " + value);
    }
}

// Implementing interface for String
class StringData implements Data<String> {

    public void display(String value) {
        System.out.println("String Value: " + value);
    }
}

// Main class
public class GenericInterfaces {

    public static void main(String[] args) {

        // Creating IntegerData object
        IntegerData obj1 = new IntegerData();
        obj1.display(100);

        // Creating StringData object
        StringData obj2 = new StringData();
        obj2.display("Java Programming");

    }
}