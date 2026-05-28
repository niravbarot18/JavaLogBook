// Class 1: Person
class Person {
  String name;
  int age;
  
  // Constructor
  public Person(String name,int age) {
      this.name = name;
      this.age = age;           // 'this' refers to the current object's 'name' field
  }
  
  // Method to print the name
  public void print() {
      System.out.println("Name: " + this.name);
      System.out.println("Age: " + this.age);  // 'this' refers to the instance variable 'name'
  }
}

// Class 2: Main
class MyClass {
  public static void main(String[] args) {
      // Create an object of Person class
      Person person = new Person("Nirav",19);
      
      // Call method to print the name
      person.print();
  }
} 