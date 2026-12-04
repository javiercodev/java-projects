import java.util.ArrayList;
import java.util.Scanner;

public class RemoveDuplicates {

    public static void main(String[] args) {
        // The list only keeps different numbers, so it can end up with fewer than 8.
        ArrayList<Integer> numbers = new ArrayList<>();
        try (Scanner s = new Scanner(System.in)) {
            removeDuplicates(s, 8, numbers);
            System.out.println(numbers);
        }
    }

    // Asks for an integer, repeating until the input is valid.
    private static int readInt(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(s.nextLine().trim());
            } catch (NumberFormatException e ) {
                System.out.println("invalid input!");
            }
        }
    }

    // Reads 'times' numbers and adds each one only if the list does not contain it yet.
    private static void removeDuplicates(Scanner s, int times, ArrayList<Integer> values) {
        for (int i = 0; i < times; i++) {
            int value = readInt(s, "Enter a number: ");
            // contains() scans the list, so each check cost up to size() steps.
            if (!values.contains(value)) {
                values.add(value);
            }
        }
    }
}