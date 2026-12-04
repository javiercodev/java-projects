import java.util.ArrayList;
import java.util.List;

public class SeparateGrades {

    private static final int PASS_GRADE = 5;

    public static void main(String[] args) {
        ArrayList<Integer> grades = new ArrayList<>(List.of(7, 4, 9, 6, 1, 10, 4, 5, 8, 5));
        ArrayList<Integer> approved = new ArrayList<>();
        ArrayList<Integer> suspended = new ArrayList<>();

        splitGrades(grades, approved, suspended);

        System.out.println("Grades: " + grades);
        System.out.println("Approved: " + approved);
        System.out.println("Suspended: " + suspended);

    }

    // Walks the grades once and sends each one to the list it belong to.
    // The original list is not modified.
    private static void splitGrades(ArrayList<Integer> grades,
                                    ArrayList<Integer> approved,
                                    ArrayList<Integer> suspended) {
        for (int grade: grades) {
            // A grade equal to PASS_GRADE count as approved.
            if (grade >= PASS_GRADE) {
                approved.add(grade);
            } else {
                suspended.add(grade);
            }
        }
    }
}