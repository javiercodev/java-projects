import java.util.Random;
import java.util.Arrays;

public class EvenPositionsVsEvenValues {

    private static final int SIZE = 20;
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 100;

    public static void main(String[] args) {
        int[] numbers = new int[SIZE];
        fillRandom(new Random(), numbers, MIN_VALUE, MAX_VALUE);
        System.out.println(Arrays.toString(numbers));
        printEvenPositions(numbers);
        printEvenValues(numbers);
    }
    
    private static void fillRandom(Random r, int[] values, int min, int max) {
        for (int i = 0; i < values.length; i++) {
            values[i] = r.nextInt(max - min + 1) + min;
        }
    }

    private static void printEvenPositions(int[] values) {
        for (int i = 0; i < values.length; i += 2) {
            System.out.print(values[i] + " ");
        }
        System.out.println();
    }

    private static void printEvenValues(int[] values) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] % 2 == 0) { System.out.print(values[i] + " ");}
        }
        System.out.println();
    }
}