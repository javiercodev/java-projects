import java.util.Random;
import java.util.Arrays;

public class MaxMinWithPosition {

    private static final int SIZE = 15;
    private static final int MIN_VALUE = -50;
    private static final int MAX_VALUE = 50;

    public static void main(String[] args) {
        int[] random = new int[SIZE];
        fillRandom(new Random(), random, MIN_VALUE, MAX_VALUE);
        System.out.println(Arrays.toString(random));
        printMaxMinWithPosition(random);
    }

    private static void printMaxMinWithPosition(int[] values) {
        int max = values[0], indexMax = 0;
        int min = values[0], indexMin = 0; 
        for (int i = 0; i < values.length; i++) {
            if (values[i] > max) { max = values[i]; indexMax = i; }
            if (values[i] < min) { min = values[i]; indexMin = i; }
        }
        System.out.println("Max value: " + max + " with position " + indexMax);
        System.out.println("Min value: " + min + " with position " + indexMin);
    }

    private static void fillRandom(Random r, int[] values, int min, int max) {
        for (int i = 0; i < values.length; i++) {
            values[i] = r.nextInt(max - min + 1) + min;
        }
    }
}