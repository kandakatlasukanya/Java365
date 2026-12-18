
class Calculator<T extends Number> {

    T num1;
    T num2;

    Calculator(T num1, T num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    double add() {
        return num1.doubleValue() + num2.doubleValue();
    }

    double multiply() {
        return num1.doubleValue() * num2.doubleValue();
    }
}

public class BoundedTypeParameters {
    public static void main(String[] args) {

        Calculator<Integer> obj1 =
            new Calculator<>(10, 20);

        System.out.println("Integer Addition: " + obj1.add());
        System.out.println("Integer Multiplication: " + obj1.multiply());

        Calculator<Double> obj2 =
            new Calculator<>(10.5, 20.5);

        System.out.println("Double Addition: " + obj2.add());
        System.out.println("Double Multiplication: " + obj2.multiply());

        // Not allowed
        // Calculator<String> obj3 =
        //     new Calculator<>("Hello", "Java");
    }
}
