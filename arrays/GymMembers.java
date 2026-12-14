import java.util.Scanner;

public class GymMembers {

    private static final int EXIT = 0;
    private static final int NOT_FOUND = -1;

    public static void main(String[] args) {
        // Parallel arrays: names[i] belongs to codes[i].
        // Codes must stay sorted in ascending order, because binary search requires it.
        int[] codes = {112, 156, 220, 267, 305, 391, 433, 478};
        String[] names = {"Luis", "Javier", "Pablo", "Carlos", "Ana", "Elena", "Lucía", "Marta"};

        printPartners(codes, names);
        try (Scanner s = new Scanner(System.in)) {
            processEntry(s, codes, names);
        }
    }

    // Prints every partner with its code and name.
    private static void printPartners(int[] codes, String[] names) {
        System.out.println("========= GYM PARTNERS =========");
        for (int i = 0; i < codes.length; i++) {
            System.out.println("partner_id: " + codes[i] + ", names: " + names[i]);
        }
    }

    // Asks for partner codes until EXIT, welcoming each partner and counting who enters and who does not.
    private static void processEntry(Scanner s, int[] codes, String[] names) {
        int found = 0, notFound = 0;
        while (true) {
            int target = readInt(s, "Enter your partner code: ");
            if (target == EXIT) { break; }
            int index = binarySearch(codes, target);

            if (index == NOT_FOUND) {
                notFound++;
                System.out.println("not a partner!");
            } else {
                found++;
                System.out.println("Welcome " + names[index] + ".");
            }
        }
        System.out.println("Enter: " + found);
        System.out.println("Not enter: " + notFound);
    }

    // Binary search (sorted array only): returns the position of target, or NOT_FOUND.
    private static int binarySearch(int[] values, int target) {
        int low = 0, high = values.length - 1;
        while (low <= high) {
            // low + (high - low) / 2 avoids overflow with huge arrays.
            int mid = low + (high - low) / 2;
            if (values[mid] == target) { return mid; }
            if (values[mid] < target) {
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
                System.out.println("invalid input");
            }
        }
    }
}