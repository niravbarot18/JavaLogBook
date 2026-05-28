// Define the interface
interface Car {
    void sound();
}

class Defender implements Car {
    public void sound() {
        System.out.println("Vroom Vrommmm..");
    }
}

// Main class to run the program
public class Interface {
    public static void main(String[] args) {
        Defender defender = new Defender();
        defender.sound(); 
    }
}
