class RecursionArray {

    // Method to print elements of an array using recursion
    void printArray(int[] arr, int index) {
        if (index < arr.length) {
            System.out.println(arr[index]);
            printArray(arr, index + 1); // Recursive call with next index
        }
    }

    public static void main(String[] args) {
        RecursionArray obj = new RecursionArray();

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // Example array

        System.out.println("Array elements are:");
        obj.printArray(array, 0); // Start printing from index 0
    }
}
