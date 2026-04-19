import java.util.*;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Collection {
    public static void main(String[] args) {

        // ArrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");

        System.out.println("ArrayList: " + list);

        // HashMap
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Vinay");
        map.put(2, "Rahul");

        System.out.println("HashMap: " + map);

        // Exception Handling
        try {
            int age = -5;
            if(age < 0) {
                throw new InvalidAgeException("Age cannot be negative");
            }
        } catch(Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}