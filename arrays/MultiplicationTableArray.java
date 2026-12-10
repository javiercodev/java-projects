import java.util.Scanner;

public class MultiplicationTableArray {

    private static final int SIZE = 10;
    private static final int MIN_NUM = 1;
    private static final int MAX_NUM = 10;

    public static void main(String[] args) {
        int[] table = new int[SIZE];
        try (Scanner s = new Scanner(System.in)) {
            int multiplicand = readIntInRange(s, "Enter the multiplicand: ", MIN_NUM, MAX_NUM);
            fillResults(table, multiplicand);
            printTable(table, multiplicand);
        }
        
    }

    private static void fillResults(int[] table, int multiplicand) {
        for (int i = 0; i < table.length; i++) {
            table[i] = multiplicand * (i + 1);
        }
    }

    private static void printTable(int[] table, int multiplicand) {
        for (int i = 0; i < table.length; i++) {
            System.out.println(multiplicand + " x " + (i + 1) + " = " + table[i]);
        }
    }

    private static int readIntInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(s.nextLine().trim());
                if (value >= min && value <= max) { return value; }
                System.out.println("the number must be between " + min + " and " + max + "!");
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }
}