import java.util.Scanner;

public class ExamGrades {

    private static final int MIN_STUDENTS = 3;
    private static final int MAX_STUDENTS = 15;

    private static final int MIN_GRADE = 0;
    private static final int MAX_GRADE = 10;
    private static final int PASS_GRADE = 5;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the number of students: ", MIN_STUDENTS, MAX_STUDENTS);
            
            // Parallel arrays: index i is the same student in both
            String[] names = new String[size];
            double[] grades = new double[size];

            readStudentGrade(s, names, grades);
            sortByGradesBubble(names, grades);
            printList(names, grades);
            printSummary(names, grades);
        }
    }

    // Reads the name and grade of every student.
    private static void readStudentGrade(Scanner s, String[] names, double[] grades) {
        for (int i = 0; i < names.length; i++) {
            names[i] = readString(s, "Enter the name for student " + (i + 1) + ": ");
            grades[i] = readGrade(s, "Enter the grade for " + names[i] + ": ");
        }
    }

    // Bubble sort, highest grade first. Both arrays are swapped together to keep each name with its grade.
    private static void sortByGradesBubble(String[] names, double[] grades) {
        for (int i = 0; i < grades.length - 1; i++) {
            for (int j = 0; j < grades.length - 1 - i; j++) {
                if (grades[j] < grades[j + 1]) {
                    double auxGrades = grades[j];
                    grades[j] = grades[j + 1];
                    grades[j + 1] = auxGrades;

                    String auxNames = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = auxNames;
                }
            }
        }
    }

    // Prints every student with the grade and whether they passed.
    private static void printList(String[] names, double[] grades) {
        System.out.println("========== LIST =========");
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + ", " + grades[i] + ": ");
            System.out.println(grades[i] >= PASS_GRADE
                    ? "APPROVED."
                    : "FAILED."
            );
        }
    }

    // Prints how many students passed and who has the highest grade.
    private static void printSummary(String[] names, double[] grades) {
        int total = 0;
        int maxIndex = 0;
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] >= PASS_GRADE) { total++; }
            if (grades[i] > grades[maxIndex]) { maxIndex = i; }
        }
        System.out.println("Total approved: " + total);
        System.out.println("Max grade: " + names[maxIndex] + " with " + grades[maxIndex]);
    }

    // Asks for a grade within [MIN_GRADE, MAX_GRADE], repeating until valid.
    private static double readGrade(Scanner s, String prompt) {
        while (true) {
            double value = readDouble(s, prompt);
            if (value >= MIN_GRADE && value <= MAX_GRADE) { return value; }
            System.out.println("the grade must be between " + MIN_GRADE + " and " + MAX_GRADE + "!");
        }
    }

    // Asks for a decimal number, repeating until the format is valid.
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

    // Asks for a non-empty text, repeating until the user types something.
    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
            System.out.println("the input cannot be empty!");
        }
    }

    // Asks for an integer within [min, max], repeating until valid.
    private static int readIntInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= min && value <= max) { return value; }
            System.out.println("the input must be between " + min + " and " + max + "!");
        }
    }

    // Asks for an integer, repeating until the format is valid.
    private static int readInt(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(s.nextLine().trim());
            } catch (NumberFormatException e ) {
                System.out.println("invalid input!");
            }
        }
    }
}