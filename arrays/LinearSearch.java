import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


public class LinearSearch {

    private static final int SIZE = 20;
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 30;
    private static final int NOT_FOUND = -1;

    public static void main(String[] args) {
        int[] numbers = new int[SIZE];
        fillRandom(new Random(), numbers, MIN_VALUE, MAX_VALUE);
        
        System.out.println(Arrays.toString(numbers));

        try (Scanner s = new Scanner(System.in)) {
            int target = readInt(s, "Enter a number: ");

            int index = findFirstOccurrence(numbers, target);
            if (index == NOT_FOUND) { System.out.println("the number was not found!"); return; } 

            System.out.println("First occurrence at index: " + index);

            int count = countOccurrences(numbers, target);
            int[] positions = new int[count];
            fillOccurrences(numbers, positions, target);
            printAllOccurrences(count, positions);
        }
    }

    // Returns the first position of target, or NOT_FOUND.
    private static int findFirstOccurrence(int[] values, int target) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { return i; }
        }

        return NOT_FOUND;
    }

    // Returns how many times target appears (0 if never).
    private static int countOccurrences(int[] values, int target) {
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { count++; }
        }

        return count;
    }

    // Stores int 'positions' every index where target appears (sized by the count).
    private static void fillOccurrences(int[] values, int[]positions, int target) {
        int j = 0; // Next free position of the destination array.
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { positions[j] = i; j++; }
        }
    }

    // Prints the positions as "a", "a and b" or "a, b and c".
    private static void printAllOccurrences(int count, int[] positions) {
        System.out.print("Total appearances: " + count + (count == 1 ? " time " : " times "));
        System.out.print("( at the " + (count == 1 ? " index " : " indices "));
        for (int i = 0; i < positions.length; i++) {
            System.out.print(positions[i]);
            if (i == positions.length - 2) {
                System.out.print(" and ");
            } else if (i != positions.length - 1) {
                System.out.print(", ");
            } 
        }
        System.out.println(" )");
    }

    // Asks for an integer, repeating until the input is valid.
    private static int readInt(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }

    // Fills the array with random values between min and max (both included).
    private static void fillRandom(Random r, int[] values, int min, int max) {
        for (int i = 0; i < values.length; i++) {
            values[i] = r.nextInt(max - min + 1) + min;
        }
    }
}