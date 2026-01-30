package inheritacne;
// inheritacne definition - mechanism where a new class inherits properties/methods from an existing class
// Parent class
class Animal {
    String name;
    
    public void eat() {
        System.out.println(name + " is eating.");
    }
}

// Child class inherits from Animal
class Dog extends Animal {
    public void bark() {
        System.out.println(name + " is barking.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.name = "Buddy";  // Inherited field
        
        myDog.eat();   // Inherited method (from Animal)
        myDog.bark();  // Child-specific method
    }
}

