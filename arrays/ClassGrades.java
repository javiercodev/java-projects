import java.util.ArrayList;
import java.util.Scanner;

public class ClassGrades {

    private static final int MIN_GRADE = 0;
    private static final int MAX_GRADE = 10;
    private static final int GRADES_COUNT = 5;

    public static void main(String[] args) {
        ArrayList<Integer> grades = new ArrayList<>();
        try (Scanner s = new Scanner(System.in)) {
            readGrades(s, GRADES_COUNT, grades);
            statistics(grades);
        }
    }

    // Asks for a grade between MIN_GRADE and MAX_GRADE, repeating until valid.
    private static int readGrade(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int grade = Integer.parseInt(s.nextLine().trim());
                if (grade >= MIN_GRADE && grade <= MAX_GRADE) { return grade; }
                System.out.println("enter a grade between " + MIN_GRADE + " and " + MAX_GRADE + "!");
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }

    // Reads 'times' valid grades and adds them to the list.
    private static void readGrades(Scanner s, int times, ArrayList<Integer> grades) {
        for (int i = 0; i < times; i++) {
            grades.add(readGrade(s, "Enter grade " + (i + 1) + ": "));
        }
    }

    // Prints the average, the maximun and the minimun grade.
    private static void statistics(ArrayList<Integer> grades) {
        int max = grades.get(0), min = grades.get(0), sum = 0;
        for (int i = 0; i < grades.size(); i++) {
            if (grades.get(i) > max) { max = grades.get(i); }
            if (grades.get(i) < min) { min = grades.get(i); }
            sum += grades.get(i);
        }
        double average = (double) sum / grades.size();
        System.out.printf("Average %.2f%n", average);
        System.out.println("Max grade: " + max);
        System.out.println("Min grade: " + min);
    }
}