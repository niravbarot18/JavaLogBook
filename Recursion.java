class Recursion {

    // Method to calculate factorial using recursion
    int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // Base case: 0! = 1
        } else {
            return n * factorial(n - 1); // Recursive call
        }
    }

    public static void main(String[] args) {
        Recursion obj = new Recursion();

        int number = 4; // Example number
        int result = obj.factorial(number);

        System.out.println("Factorial of " + number + " is= " + result);
    }
}
