import java.util.Scanner;

public class PositiveNegativeAndZeros {

    private static final int SIZE = 10;

    public static void main(String[] args) {
        int[] numbers = new int[SIZE];
        try (Scanner s = new Scanner(System.in)) {
            fillArray(s, numbers);
        }
        printResults(numbers);
    }

    private static void fillArray(Scanner s, int[] values) {
        for (int i = 0; i < values.length; i++) {
            values[i] = readInt(s, "Enter a number for position " + (i + 1) + ": ");
        }
    }

    private static void printResults(int[] values) {
        int positive = 0, negative = 0, zero = 0;
        int sumPositive = 0, sumNegative = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] > 0) {
                 positive++; sumPositive += values[i];
            } else if (values[i] < 0) { 
                negative++; sumNegative += values[i];
             } else { 
                zero++;
            }
        }
        System.out.println("Positives: " + positive + " Sum: " + sumPositive);
        System.out.println("Negatives: " + negative + " Sum: " + sumNegative);
        System.out.println("Zeros: " + zero);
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