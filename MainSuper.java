class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Animal: " + name);
    }
}

class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name); // Call the constructor of the parent class
        this.breed = breed;
    }

    void display() {
        super.display(); // Call the method of the parent class
        System.out.println("Breed: " + breed);
    }
}

public class MainSuper {
    public static void main(String[] args) {
        Dog dog = new Dog("Jolly", "Husky");
        dog.display();
    }
}
