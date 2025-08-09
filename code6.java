interface SquareCalculator {
    int calculate(int x);
}

public class code6 {
    public static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        SquareCalculator calc = code6::square;
        int number = 7;
        int result = calc.calculate(number);
        System.out.println("Square of " + number + " is: " + result);
    }
}
