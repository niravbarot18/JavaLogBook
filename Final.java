final class Constants {
    // Final variable
    static final double PI = 3.14159;

    // Final method
    final void display() {
        System.out.println("The value of PI is: " + PI);
    }
}

public class Final {
    public static void main(String[] args) {
        Constants constants = new Constants();
        constants.display();
    }
}
