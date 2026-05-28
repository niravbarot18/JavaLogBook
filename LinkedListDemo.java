import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        // Create a LinkedList of String type
        LinkedList<String> cities = new LinkedList<>();

        // Add elements to the LinkedList
        cities.add("New York");
        cities.add("London");
        cities.add("Paris");
        cities.add("Tokyo");

        // Display the LinkedList
        System.out.println("Cities: " + cities);

        // Add elements at specific positions
        cities.addFirst("Sydney");
        cities.addLast("Berlin");
        System.out.println("After adding at first and last: " + cities);

        // Access elements
        System.out.println("First city: " + cities.getFirst());
        System.out.println("Last city: " + cities.getLast());

        // Remove elements
        cities.removeFirst(); // Removes the first element
        cities.removeLast();  // Removes the last element
        System.out.println("After removing first and last: " + cities);

        // Check if an element exists
        if (cities.contains("London")) {
            System.out.println("London is in the list!");
        }

        // Iterate through the LinkedList
        System.out.println("Iterating through the list:");
        for (String city : cities) {
            System.out.println(city);
        }

        // Clear the LinkedList
        cities.clear();
        System.out.println("After clearing, list size: " + cities.size());
    }
}
