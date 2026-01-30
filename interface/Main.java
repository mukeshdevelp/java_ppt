
// Interface declaration
interface Drawable {
    void draw();  // Public abstract method 
    
    // Constant (public static final implicit)
    int MAX_COLORS = 256;
}

// Class implementing interface
class Circle implements Drawable {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle implements Drawable {
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

public class Main {
    public static void main(String[] args) {
        
        Drawable[] shapes = {new Circle(), new Rectangle()};
        
        for (Drawable shape : shapes) {
            shape.draw();  // Polymorphism
            System.out.println("Max colors: " + Drawable.MAX_COLORS);
        }
    }
}
