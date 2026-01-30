class Person {
    String name;
    int age;
    // belongs to class
    int  numOfPersons = 0;
    Person(String name, int age) {
        // kon sa object ko intiatiate kr rhe hai
        this.name = name;
        this.age = age; 
        numOfPersons++;
    } 
    
    // taking the input
    // assigning the value
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
        System.out.println(numOfPersons);
    }
}

public class StaticKey {

    public static void main(String[] args) {
        Person pr = new Person("mukesh", 25);
        
        System.out.println(pr.name +  pr.age);
        pr.display();
        Person pr2 = new Person("john", 30);
        pr2.display();
        System.out.println("Total number of persons: " + pr2.numOfPersons);
    }
   
}



