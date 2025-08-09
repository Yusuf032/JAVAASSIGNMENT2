public class code7 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        System.out.println("Using try-catch:");
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException ex) {
            System.out.println("Caught exception: " + ex);
        }

        System.out.println("\nUsing try-catch-finally:");
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException ex) {
            System.out.println("Caught exception: " + ex);
        } finally {
            System.out.println("Finally block executed.");
        }
    }
}
