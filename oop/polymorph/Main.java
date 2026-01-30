package polymorph;
// polymorphism definiton - ability of objects to take on many forms

// Parent class
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

// Child classes override the method
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof!");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Cat meows: Meow!");
    }
}

public class Main {
    public static void main(String[] args) {
        // Polymorphic array - same type, different behaviors
        Animal[] animals = { new Dog(), new Cat(), new Animal() };
        // for each loop
        for (Animal animal : animals) {
            animal.makeSound();  // Calls overridden method based on actual type
        }
    }
}

