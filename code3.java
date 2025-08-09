import java.util.ArrayList;

public class code3 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("List of integers: " + numbers);

        System.out.println("Integers:");
        for (Integer num : numbers) {
            System.out.println(num);
        }
    }
}
