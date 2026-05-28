import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        // Create a TreeSet of Integer type
        TreeSet<Integer> numbers = new TreeSet<>();

        // Add elements to the TreeSet
        numbers.add(50);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);
        numbers.add(40);

        // Display the TreeSet (elements will be sorted)
        System.out.println("TreeSet: " + numbers);

        // Access the first and last elements
        System.out.println("First Element: " + numbers.first());
        System.out.println("Last Element: " + numbers.last());

        // Remove an element
        numbers.remove(20);
        System.out.println("After removing 20: " + numbers);

        // Check if an element exists
        System.out.println("Does 30 exist? " + numbers.contains(30));

        // Iterate through the TreeSet
        System.out.println("Iterating through TreeSet:");
        for (Integer num : numbers) {
            System.out.println(num);
        }

        // Perform subset operations
        System.out.println("Subset between 10 and 40: " + numbers.subSet(10, 40));

        // Clear the TreeSet
        numbers.clear();
        System.out.println("TreeSet after clearing: " + numbers);
    }
}
