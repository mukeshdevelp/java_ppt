

public class Basics {
    public static void main(String[] args) {
        byte smallNum = 100;
        short mediumNum = 10000;
        int num  = 5;
        long bigNum = 100000L;
        float decimal = 3.50f;
        double largeDecimal = 19.99;
        
        char letter = 'A';
        String text = "Hello, Java!";
        boolean amIMad = true;
        // terniary operator
        String result = (amIMad) ? "yes" : "no";
        System.out.println(result);
        
       
       String str  = new String();
       str = "hello";
       
       System.out.println(str);
         
       // caling a function
        method();

       
        
       
    }


    public static void method(){
        System.out.println("hello from method");
    }
    
} 
