package encapsulation;
// encapsulation definition - Encapsulation means combining data and the functions that work on that data into a single unit, like a class.
class Person {
    // Private fields
    private String name;
    private int age;
    
    // Constructor
    public Person(String name, int age) {
        this.name = name;
        setAge(age);  // Use setter for validation
    }
    
    // Getter for name
    public String getName() {
        return name;
    }
    
    // Setter for name
    public void setName(String name) {
        this.name = name;
    }
    
    // Getter for age
    public int getAge() {
        return age;
    }
    
    // Setter for age (with validation)
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Alice", 25);
        
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        
        // Direct access prevented - must use methods
        // person.age = -5;  // ERROR! Private field
        
        person.setAge(26);
        System.out.println("Updated Age: " + person.getAge());
    }
}

