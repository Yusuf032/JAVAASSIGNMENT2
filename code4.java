@FunctionalInterface
interface Calculator {
    int compute(int a, int b);
}

public class code4{
    public static void main(String[] args) {
        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        Calculator multiplication = (a, b) -> a * b;

        int x = 10, y = 5;

        System.out.println("Addition: " + addition.compute(x, y));
        System.out.println("Subtraction: " + subtraction.compute(x, y));
        System.out.println("Multiplication: " + multiplication.compute(x, y));
    }
}
