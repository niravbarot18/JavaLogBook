import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {
        // Creating an ArrayList of Strings
        ArrayList<String> cars = new ArrayList<>();

        // Adding elements to the ArrayList
        cars.add("Defender");
        cars.add("Audi");
        cars.add("Porche");
        cars.add("Mustang");

        // Displaying the ArrayList
        System.out.println("Original ArrayList: " + cars);

        // Accessing an element by index
        System.out.println("Element at index 2: " + cars.get(2));

        // Updating an element
        cars.set(1, "Rolls Royce"); 
        System.out.println("After update: " + cars);

        // Removing an element
        cars.remove("Mustang");
        System.out.println("After removing Mustang: " + cars);

        // Sorting the ArrayList
        Collections.sort(cars);
        System.out.println("Sorted ArrayList: " + cars);

        // Checking if an element exists
        if (cars.contains("Defender")) {
            System.out.println("Defender is in the list");
        }

        // Iterating through the ArrayList using a for-each loop
        System.out.println("Iterating using for-each loop:");
        for (String car : cars) {
            System.out.println(car);
        }

        // Iterating using a lambda expression
        System.out.println("Iterating using lambda expression:");
        cars.forEach(car -> System.out.println(car));

        // Size of the ArrayList
        System.out.println("Size of the ArrayList: " + cars.size());

        // Clearing the ArrayList
        cars.clear();
        System.out.println("ArrayList after clearing: " + cars);
    }
}
