package abstraction;
// abstraction definition - Hiding complex implementation details and showing only essential features

// Abstract class with abstract method (no body)
abstract class Shape {
    // Abstract method - must be implemented by subclasses
    public abstract double area();
    
    // Concrete method - shared implementation
    public void display() {
        System.out.println("This is a shape.");
    }
}

// Concrete subclass
class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    // Implements abstract method
    public double area() {
        return Math.PI * radius * radius;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);  // Polymorphism
        
        circle.display();      // Concrete method
        System.out.println("Area: " + circle.area());  // Abstract method called
    }
}

