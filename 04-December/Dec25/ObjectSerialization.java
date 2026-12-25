import java.io.*;

// Class must implement Serializable
class Student implements Serializable {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class ObjectSerialization {
    public static void main(String[] args) {
        try {
            // Create object
            Student s = new Student(101, "Rahul");

            // Serialization
            FileOutputStream fos =
                new FileOutputStream("student.txt");

            ObjectOutputStream oos =
                new ObjectOutputStream(fos);

            oos.writeObject(s);
            oos.close();
            fos.close();

            System.out.println("Object serialized successfully!");

            // Deserialization
            FileInputStream fis =
                new FileInputStream("student.txt");

            ObjectInputStream ois =
                new ObjectInputStream(fis);

            Student obj = (Student) ois.readObject();

            ois.close();
            fis.close();

            System.out.println("Object deserialized successfully!");
            System.out.println("ID: " + obj.id);
            System.out.println("Name: " + obj.name);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}