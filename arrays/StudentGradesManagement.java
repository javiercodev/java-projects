import java.util.Scanner;
import java.util.Arrays;

public class StudentGradesManagement {

    private static final String[] TEXT_MODULES = {"Programming", "Databases", "Markup Languages", "Systems"};
    private static final int MODULES = TEXT_MODULES.length;
   

    private static final int MIN_GRADE = 0;
    private static final int MAX_GRADE = 10;

    // Minimun grade to pass a module.
    private static final int APPROVED = 5;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int students = readPositiveInt(s, "Enter the number of students: ");

            String[] names = new String[students];
            double[][] grades = new double[students][MODULES];

            readNamesAndGrades(s, students, names, grades);

            double[] average = new double[students];
            averageStudentGrades(grades, average);

            printAverageModuleGrades(grades);
            printApprovedPercentage(grades);
            printStudentsSuspended(grades, names);    
            sortStudentsByAverage(students, average, names, grades);
            printRanking(average, names);
            searchStudent(s, names, grades);

        }
    }

    // Reads the name and the grade of every module for each student.
    private static void readNamesAndGrades(Scanner s, int students, String[] names, double[][] grades) {
        for (int i = 0; i < students; i++) {
            names[i] = readString(s, "Enter the name for the student " + (i + 1) + ": ");
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = readGrades(s, "Enter the grade for " + TEXT_MODULES[j] + ": ");
            }
        }
    }

    // Fills average with the average grade of each student.
    private static void averageStudentGrades(double[][] grades, double[] average){
        for (int i = 0; i < grades.length; i++) {
            double sum = 0;
            for (int j = 0; j < grades[i].length; j++) {
                sum += grades[i][j];
            }
            average[i] = sum / grades[i].length;
        }
    }

    // Prints the average grade of each module (all the students).
    private static void printAverageModuleGrades(double[][] grades) {
        for (int i = 0; i < MODULES; i++) {
            double sum = 0;
            for (int j = 0; j < grades.length; j++) {
                sum += grades[j][i];
            }
            double average = sum / grades.length;
            System.out.printf("Average grade in " + TEXT_MODULES[i] + ": %.2f%n", average);
        }
    }

    // Prints the percentage of students who passed each module.
    private static void printApprovedPercentage(double[][] grades) {
        for (int i = 0; i < MODULES; i++) {
            double sum = 0;
            for (int j = 0; j < grades.length; j++) {
                if (grades[j][i] >= APPROVED) { sum++; }
            }
            double percentage = (sum / grades.length) * 100; 
            System.out.printf("Percentage approved in " + TEXT_MODULES[i] + ": %.2f", percentage);
            System.out.println("%");
        }
    }

    // Prints the students with at least one failed module.
    private static void printStudentsSuspended(double[][] grades, String[] names) {
        System.out.println("Students Suspended: ");
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                if (grades[i][j] < APPROVED) {
                    System.out.println(names[i]);
                    break;
                }
            }
        }
    }

    // Sorts students by average (highest first) with selection sort, moving names and grades together.
    private static void sortStudentsByAverage(int students, double[] average, String[] names, double[][] grades) {
        for (int i = 0; i < average.length - 1; i++) {
            int posMax = i;
            for (int j = i + 1; j < average.length; j++) {
                if (average[j] > average[posMax]) { posMax = j;}
            }

            double auxAverage = average[i];
            average[i] = average[posMax];
            average[posMax] = auxAverage; 

            String auxNames = names[i];
            names[i] = names[posMax];
            names[posMax] = auxNames;

            // Swapping the whole row moves all the grades of student at once.
            double[] auxGrades = grades[i];
            grades[i] = grades[posMax];
            grades[posMax] = auxGrades;
        }
    }

    // Prints the ranking of students with their average (list must be already sorted).
    private static void printRanking(double[] average, String[] names) {
        System.out.println("Ranking: ");
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i] + " - " + average[i]);
        }
    }

    // Asks for a name and prints the student's ranking position and grades, if found.
    private static void searchStudent(Scanner s, String[] names, double[][] grades) {
        String name = readString(s, "Enter the name of the student to search: ");
        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                System.out.println("Position in the ranking: " + (i + 1));
                for (int j = 0; j < grades[i].length; j++) {
                    System.out.println(TEXT_MODULES[j] + ": " + grades[i][j]);
                }
                return ;
            }
        }
        System.out.println("The student does not exist.");
    }

    // Asks for a non-empty text, repeating until valid.
    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
            System.out.println("the value cannot be empty!");
        }
    }

    // Asks for a grade between MIN_GRADE and MAX_GRADE, repeating until valid.
    private static double readGrades(Scanner s, String prompt) {
        while (true) {
            double value = readDouble(s, prompt);
            if (value >= MIN_GRADE && value <= MAX_GRADE) { return value; }
            System.out.println("the grade must be between " + MIN_GRADE + " and " + MAX_GRADE + "!");
        }
    }

    // Asks for an integer greater than zero, repeating until valid
    private static int readPositiveInt(Scanner s, String prompt) {
        while (true) {
            int value = readInt(s, prompt);
            if (value > 0) { return value; }
            System.out.println("the number cannot be negative or zero!");
        }
    }

    // Asks for a decimal number, repeating until it can be parsed.
    private static double readDouble(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("invalid input");
            }
        }
    }

    // Asks for an integer, repeating until it can be parsed.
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