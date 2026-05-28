class Fruit {
    Fruit() { // Constructor for Fruit
        System.out.println("Apple is good for health");
    }
}

class Guava extends Fruit {
    Guava() { // Constructor for Mango
        System.out.println("Guava is Beneficial for Digestion & Immunity");
    }
}

class Inheritance {
    public static void main(String[] args) {
        new Guava();
    }
}
