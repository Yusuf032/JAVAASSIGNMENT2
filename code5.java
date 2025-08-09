import java.util.ArrayList;
import java.util.List;

public class code5 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Banana");
        names.add("Apple");
        names.add("Mango");
        names.add("Orange");

        names.sort((a, b) -> b.compareTo(a));

        System.out.println("Strings in descending order: " + names);
    }
}
