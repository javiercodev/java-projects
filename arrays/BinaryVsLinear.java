import java.util.Arrays;
import java.util.Scanner;

public class BinaryVsLinear {

    public static void main(String[] args) {
        int[] numbers = new int[100];
        fillMultiplesThree(numbers);

        System.out.println("numbers: " + Arrays.toString(numbers));

        try (Scanner s = new Scanner(System.in)) {
            int target = readInt(s, "Enter a number: ");

            // Same search with both algorithms to compare their iterations.
            int index = indexOf(numbers, target);
            System.out.println(index == -1
                    ? "Number not found!"
                    : "Number found at position: " + index + "."
            );

            index = binarySearch(numbers, target);
            System.out.println(index == -1
                    ? "Number not found!"
                    : "Number found at position: " + index + "."
            );
        }
    }

    // Fills the array with 0, 3, 6, 9... (sorted, which binary search requires).
    private static void fillMultiplesThree(int[] values) {
        for (int i = 0; i < values.length; i++) {
            values[i] = i * 3;
        }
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

    // Linear search: returns the first position of target, or -1. Prints its iterations.
    private static int indexOf(int[] values, int target) {
        int iterations = 0;
        for (int i = 0; i < values.length; i++) {
            iterations++;
            if (values[i] == target) { System.out.println("Iterations: " + iterations); return i; }
        }
        return -1;
    }

    // Binary search: (sorted array only): returns a position of target, or -1. Prints its iterations.
    private static int binarySearch(int[] values, int target) {
        int iterations = 0;
        int low = 0;
        int high = values.length - 1;
        while (low <= high) {
            iterations++;
            int mid = low + (high - low) / 2; // Avoids overflow with huge arrays.
            if (values[mid] == target) { System.out.println("Iterations: " + iterations); return mid; }
            // Discards the half where the target cannot be.
            if (values[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}