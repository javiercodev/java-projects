import java.util.ArrayList;
import java.util.Scanner;

public class EvenNumberList {

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int n = readNonNegativeInt(s, "Enter a number: ");
            System.out.println(evenNumbersUpTo(n));
        }
        
    }

    // Asks for an integer >= 0, repeating until the input is valid.
    private static int readNonNegativeInt(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(s.nextLine().trim());
                if (value >= 0) { return value; }
                System.out.println("The number cannot be negative!");
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }

    // Returns a new list with the even numbers from 0 to n (both included).
    private static ArrayList<Integer> evenNumbersUpTo (int n) {
        ArrayList<Integer> evens = new ArrayList<>();
        // Steps by 2, so no need to test each number with % 2.
        for (int value = 0; value <= n; value += 2) {
            evens.add(value);
        }
        return evens;
    }
}