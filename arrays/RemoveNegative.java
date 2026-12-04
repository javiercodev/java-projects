import java.util.ArrayList;
import java.util.List;

public class RemoveNegative {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(List.of(4, -2, -7, 5, 0, -1, 8));
        removeNegative(numbers);
        System.out.println(numbers);

    }

    private static void removeNegative(ArrayList<Integer> numbers) {
        for (int i = numbers.size() - 1; i >= 0; i--) {
            if (numbers.get(i) < 0) { numbers.remove(i); }
        }
    }
}