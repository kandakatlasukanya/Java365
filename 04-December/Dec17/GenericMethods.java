
class GenericMethods {

    // Generic method to display any data type
    public static <T> void display(T value) {
        System.out.println("Value: " + value);
    }

    // Generic method with two parameters
    public static <T> void printTwo(T a, T b) {
        System.out.println("First value: " + a);
        System.out.println("Second value: " + b);
    }

    // Generic method to return a value
    public static <T> T getValue(T value) {
        return value;
    }

    // Generic method to display an array
    public static <T> void printArray(T[] arr) {
        for (T element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Display different data types
        display(100);
        display("Java Programming");
        display(25.5);
        display(true);

        System.out.println("----------------");

        // Two parameters
        printTwo(10, 20);
        printTwo("Hello", "World");

        System.out.println("----------------");

        // Return value
        int num = getValue(500);
        String name = getValue("Generic Method");

        System.out.println(num);
        System.out.println(name);

        System.out.println("----------------");

        // Array
        Integer[] numbers = {10, 20, 30, 40};
        String[] names = {"Java", "Python", "C++"};

        printArray(numbers);
        printArray(names);
    }
}
