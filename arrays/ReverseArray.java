import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

    public static void main(String[] args) {
        int[] array = new int[5];
        try (Scanner s = new Scanner(System.in)) {
            fillArray(s, "Enter a value: ", array);
            System.out.println("Array: " + Arrays.toString(array));
            reverseArray(array);
            System.out.println("Reversed: " + Arrays.toString(array));
        }
    }

    private static void reverseArray(int[] values) {
        for (int i = 0; i < values.length - i; i++) {
            int aux = values[i];
            values[i] = values[values.length - i - 1];
            values[values.length - i - 1] = aux;
        }
    }

    private static void fillArray(Scanner s, String prompt, int[] values) {
        for (int i = 0; i < values.length; i++) {
            values[i] = readInt(s, prompt);
        }
    }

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
}