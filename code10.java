class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class code10 {
    public static long factorial(int n) throws NegativeNumberException {
        if (n < 0) {
            throw new NegativeNumberException("Number must not be negative: " + n);
        }
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        int number = -5; // change to test different inputs

        try {
            long result = factorial(number);
            System.out.println("Factorial of " + number + " is " + result);
        } catch (NegativeNumberException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
