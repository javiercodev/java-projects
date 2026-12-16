import java.util.Scanner;

public class StudentGradesBi {

    private static final int TERMS = 3;
    private static final int TERM_1 = 0;
    private static final int TERM_2 = 1;
    private static final int TERM_3 = 2;

    private static final int MIN_STUDENTS = 3;
    private static final int MAX_STUDENTS = 15;

    private static final int MIN_GRADE = 0;
    private static final int MAX_GRADE = 10;

    private static final int APPROVED = 5;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the number of students: ", MIN_STUDENTS, MAX_STUDENTS);
            
            String[] names = new String[size];
            double[][] grades = new double[size][TERMS];

            readStudentGrades(s, names, grades);
            double[] averageStudent = averageGrades(grades);
            sortByAverageSelection(names, grades, averageStudent);
            printTable(names, grades, averageStudent);
            printSummary(names, averageStudent);

        }
    }

    private static void readStudentGrades(Scanner s, String[] names, double[][] grades) {
        for (int i = 0; i < names.length; i++) {
            int index = i + 1;
            names[i] = readString(s, "Enter the name for student " + index + ": ");
            for (int j = 0; j < grades[i].length; j++) {
                int term = j + 1;
                grades[i][j] = readDoubleInRange(s, "Enter the grade for term " + term + ":" , MIN_GRADE, MAX_GRADE);
            }
        }
    }

    private static double[] averageGrades(double[][] grades) {
        double[] average = new double[grades.length];
        for (int i = 0; i < grades.length; i++) {
            double sum = 0;
            for (int j = 0; j < grades[i].length; j++) {
                sum += grades[i][j];
            }
            average[i] = sum / TERMS;
        }
        return average;
    }

    private static void sortByAverageSelection(String[] names, double[][] grades, double[] average) {
        for (int i = 0; i < average.length - 1; i++) {
            int maxIndex = i;

            for (int j = i + 1; j < average.length; j++) {
                if (average[j] > average[maxIndex]) { maxIndex = j; }
            }

            if (maxIndex != i) {
                double auxAverage = average[i];
                average[i] = average[maxIndex];
                average[maxIndex] = auxAverage;

                double[] auxGrades = grades[i];
                grades[i] = grades[maxIndex];
                grades[maxIndex] = auxGrades;

                String auxNames = names[i];
                names[i] = names[maxIndex];
                names[maxIndex] = auxNames;
            }
        }
    }

    private static void printTable(String[] names, double[][] grades, double[] average) {
        System.out.println("========== STUDENT GRADES ==========");
        for (int i = 0; i < grades.length; i++) {
            int index = i + 1;
            System.out.println(index + ". " + names[i] + ", T1: " + grades[i][TERM_1] + " T2: " + grades[i][TERM_2] + " T3: " + grades[i][TERM_3] + ", average: " + average[i]);
        }
    }

    private static void printSummary(String[] names, double[] average) {
        int failed = 0;
        int aboveAverage = 0;
        double groupAverage = totalAverage(average);
        for (int i = 0; i < average.length; i++) {
            if (average[i] < APPROVED) { failed++; }
            if (average[i] > groupAverage) { aboveAverage++; }
        }
        System.out.println("Failed: " + failed);
        System.out.println("Above average: " + aboveAverage);
    }

    private static double totalAverage(double[] average) {
        double sum = 0;
        for (int i = 0; i < average.length; i++) {
            sum += average[i];
        }
        return sum / average.length;
    }

    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
        }
    }

    private static double readDoubleInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            double value = readDouble(s, prompt);
            if (value >= min && value <= max) { return value; }
            System.out.println("the input must be between " + min + " and " + max);
        }
    }

    private static double readDouble(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }   
    }

    private static int readIntInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= min && value <= max) { return value; }
            System.out.println("the input must be between " + min + " and " + max);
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