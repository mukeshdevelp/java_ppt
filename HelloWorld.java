// LINE 1: JDK usage - Compiled with javac (JDK tool, not in JRE)
// Command: javac HelloWorld.java  (requires JDK)

public class HelloWorld {
    public static void main(String args[]) {
        // LINE 2: JRE usage - System.out is from JRE libraries
        // JRE provides println() implementation + supporting files
        System.out.println("Hello from JDK/JRE/JVM!"); 

        // LINE 3: JVM usage - main() entrypoint executed by JVM
        // JVM loads/verifies bytecode, runs it

        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Sum of array elements: " + sum);

        // while loop
        int sumOfArray = 0;
        int ptr = 0;
        while (ptr < arr.length) {
            
            
            sumOfArray += arr[ptr];
            ptr++;
        }
        System.out.println("Sum calculated using while loop: " + sumOfArray);


        if (sum == 15) {
            System.out.println("The sum is 15!");
        }else if(sum > 15){
            System.out.println("The sum is greater than 15!");
        }else{
            System.out.println("The sum is less than 15!"); 
        }


        // switch case
        switch (sum) {
            case 10:
                System.out.println("Sum is 10");
                break;
            case 15:
                System.out.println("Sum is 15");
                break;
            case 20:
                System.out.println("Sum is 20");        
                break;
            default:
                System.out.println("Sum is neither 10, 15, nor 20");
                break;
        }
    }
}

