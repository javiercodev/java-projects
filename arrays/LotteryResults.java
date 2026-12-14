import java.util.Scanner;

public class LotteryResults {

    private static final int NOT_FOUND = -1;
    private static final int EXIT = - 1;

    public static void main(String[] args) {
        // Parallel arrays: awards[i] belongs to winners[i].
        // Winners must stay sorted in ascending order, because binary search requires it.
        int[] winners = {1507, 8745, 25664, 48213, 70031, 93820};
        int[] awards = {125000, 6000, 20000, 400000, 20000, 50000};

        printWinners(winners, awards);  
        try (Scanner s = new Scanner(System.in)) {
            searchTicket(s, winners, awards);
        }  
    }

    // Prints every winning ticket (5 digits, with leading zeros) and its award.
    private static void printWinners(int[] winners, int[] awards) {
        System.out.println("======== AWARDS ========");
        for (int i = 0; i < winners.length; i++) {
            System.out.printf("winner: %05d, award: %d%n", winners[i], awards[i]);
        }
    }

    // Asks for tickets until EXIT, showing each prize and accumulating the winners and the total awarded.
    private static void searchTicket(Scanner s, int[] winner, int[] awards) {
        int winners = 0, totalAward = 0;
        while (true) {
            int target = readInt(s, "Enter the ticket: ");
            if (target == EXIT) { break; }
            int index = binarySearch(winner, target);

            System.out.println(index == NOT_FOUND
                    ? "not winner!"
                    : "Prize: " + awards[index]
            );

            if (index != NOT_FOUND) { winners++; totalAward += awards[index]; }
        }
        System.out.println("Ticket winners: " + winners);
        System.out.println("Total awards: " + totalAward);
    }

    // Binary search (sorted array only): returns the position of target, or NOT_FOUND.
    private static int binarySearch(int[] winner, int target) {
        int low = 0, high = winner.length - 1;
        while (low <= high) {
            // low + (high - low) / 2 avoids overflow with huge arrays.
            int mid = low + (high - low) / 2;
            if (winner[mid] == target) { return mid; }
            if (winner[mid] < target) {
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