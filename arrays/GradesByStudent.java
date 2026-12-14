import java.util.Scanner;

public class GradesByStudent {

    private static final int EXIT = 0;
    private static final int NOT_FOUND = -1;

    private static final int APPROVED = 5;


    public static void main(String[] args) {
        // Parallel arrays: grades[i] belongs to expedients[i].
        // Expedients must stay sorted in ascending order, because binary search requires it.
        int[] expedients = {1003, 1011, 1018, 1024, 1032, 1047, 1055, 1060};
        double[] grades = {6.5, 4.0, 8.25, 5.0, 3.5, 9.0, 7.75, 4.5};

        printList(expedients, grades);

        try (Scanner s = new Scanner(System.in)) {
            searchExpedient(s, expedients, grades);
        }
    }

    // Prints every expedient with its grade.
    private static void printList(int[] expedients, double[] grades) {
        System.out.println("========= LIST ========");
        for (int i = 0; i < expedients.length; i++) {
            System.out.println("expedient: " + expedients[i] + ", grades: " + grades[i]);
        }
    }

    // Asks for expedient numbers until EXIT, showing each grade and counting queries and passes.
    private static void searchExpedient(Scanner s, int[] expedients, double[] grades) {
        int total = 0, approved = 0;
        while (true) {
            int target = readInt(s, "Enter the number of expedient: ");
            if (target == EXIT) { break; }
            int index = binarySearch(expedients, target);
            if (index == NOT_FOUND) {
                System.out.println("expedient not found!");
            } else {
                System.out.println("Grade: " + grades[index]);
                if (grades[index] >= APPROVED) { 
                    approved++;
                    System.out.println("APPROVED");
                } else {
                    System.out.println("FAILED");
                }
            }
            total++;
        }
        System.out.println("Total queries: " + total);
        System.out.println("Approved: " + approved);
    }

    // Binary search (sorted array only): returns the position of target, or NOT_FOUND.
    private static int binarySearch(int[] expedients, int target) {
        int low = 0, high = expedients.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (expedients[mid] == target) { return mid; }
            if (expedients[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return NOT_FOUND;
    }

    // Asks for an integer, repeating until the format is valid.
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