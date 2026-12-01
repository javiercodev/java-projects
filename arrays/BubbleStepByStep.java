import java.util.Arrays;

public class BubbleStepByStep {

    public static void main(String[] args) {
        int[] numbers = {5, 1, 4, 2, 8, 7, 3, 6};
        System.out.println("Start: " + Arrays.toString(numbers));

        bubbleSort(numbers);
    }

    private static void bubbleSort(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            for (int j = 0; j < values.length - 1 - i; j++) {
                if (values[j] > values[j + 1]) {
                    int aux = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = aux;
                }
            }
            System.out.println("Pass " + (i + 1) + " :" + Arrays.toString(values));
        }
    }
}