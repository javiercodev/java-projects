import java.util.Scanner;

public class GradesSumAndAverage {

    private static final int MIN_SIZE = 1;    
    private static final int MIN_GRADE = 0;
    private static final int MAX_GRADE = 10;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int n = readPositiveInt(s, "Enter the number of grades: ");
            double[] grades = new double[n];
            fillGrades(s, grades);
            sumAndAverage(grades);
        }
    }

    private static void fillGrades(Scanner s, double[] grades) {
        for (int i = 0; i < grades.length; i++) {
            grades[i] = readGrades(s, "Enter the grade for position " + (i + 1) + ": ");
        }
    }

    private static void sumAndAverage(double[] grades) {
        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        System.out.printf("The total sum: %.2f%n", sum);
        System.out.printf("The average is %.2f%n", sum / grades.length);
    }

    private static double readGrades(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(s.nextLine().trim());
                if (value >= MIN_GRADE && value <= MAX_GRADE) { return value; }
                System.out.println("the value must be between " + MIN_GRADE + " and " + MAX_GRADE + "!");
            } catch ( NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }

    private static int readPositiveInt(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(s.nextLine().trim());
                if (value >= MIN_SIZE) { return value; }
                System.out.println("the value cannot be negative or zero!");
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }
}