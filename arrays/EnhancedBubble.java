import java.util.Arrays;

public class EnhancedBubble {

    public static void main(String[] args) {
        int[] numbers = {3, 2, 1, 4, 5, 6};
        System.out.println("Start: " + Arrays.toString(numbers));
        enhancedBubbleSort(numbers);
    }

    private static void enhancedBubbleSort(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            boolean isChange = false;
            for (int j = 0; j < values.length - 1 - i; j++) {
                if (values[j] > values[j + 1]) {
                    int aux = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = aux;
                    isChange = true;
                }
            }
            if (!isChange) {
                break;        
            } 
            System.out.println("Pass " + (i + 1) + ": " + Arrays.toString(values));
        }
    }
}