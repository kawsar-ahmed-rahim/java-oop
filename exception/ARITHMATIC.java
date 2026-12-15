public class Arithmatic {
    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        try {
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught!");
            e.getMessage();
            e.printStack();
        }

       finally{
         System.out.println("Program continues...");
       }
    }
}