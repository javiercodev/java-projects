import java.util.Scanner;

public class TopScorers {

    private static final int MIN_PLAYERS = 5;
    private static final int MAX_PLAYERS = 15;

    private static final int MIN_GOALS = 0;
    private static final int MAX_GOALS = 1500;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the number of players: ", MIN_PLAYERS, MAX_PLAYERS);
           
            // Parallel arrays: index i is the same player in both.
            String[] players = new String[size];
            int[] goals = new int[size];

            readPlayer(s, players, goals);
            sortByGoalsSelection(players, goals);
            printClasification(players, goals);
            printSummary(players, goals);
        }
    }
    
    // Reads the name and goals of every player.
    private static void readPlayer(Scanner s, String[] players, int[] goals) {
        for (int i = 0; i < players.length; i++) {
            players[i] = readString(s, "Enter the name for player " + (i + 1) + ": ");
            goals[i] = readIntInRange(s, "Enter the goals for " + players[i] + ": ", MIN_GOALS, MAX_GOALS);
        }
    }

    // Selection sort, most goals first: finds the maximum of the unsorted part and swaps it into position i.
    private static void sortByGoalsSelection(String[] players, int[] goals) {
        for (int i = 0; i < goals.length - 1; i++) {
            // Only the position is remembered; the swap happens once, after the inner loop.
            int maxIndex = i;
            for (int j = i + 1; j < goals.length; j++) {
                if (goals[j] > goals[maxIndex]) { maxIndex = j; }
            }
            if (maxIndex != i) {
                // Both arrays are swapped together to keep each name with its goals.
                int auxGoals = goals[i];
                goals[i] = goals[maxIndex];
                goals[maxIndex] = auxGoals;

                String auxPlayers = players[i];
                players[i] = players[maxIndex];
                players[maxIndex] = auxPlayers;
            }
        }
    }

    // Prints the ranking, one player per line, numbered from 1.
    private static void printClasification(String[] players, int[] goals) {
        System.out.println("========= CLASIFICATION =========");
        for (int i = 0; i < players.length; i++) {
            int index = i + 1;
            System.out.println(index + ". " + players[i] + " = " + goals[i]);
        }
    }

    // Prints the top scorer, the players without goals and the total of goals.
    // The top scorer is position 0 because the arrays are already sorted.
    private static void printSummary(String[] players, int[] goals) {
        System.out.println("Top scorer: " + players[0] + " with " + goals[0]);
        System.out.println("Players with no goals: ");
        int totalGoals = 0, playerZeroGoals = 0;
        for (int i = 0; i < goals.length; i++) {
            totalGoals += goals[i];
            if (goals[i] == 0) { 
                playerZeroGoals++;
                System.out.print(players[i] + " ");
            }
        }
        System.out.println("Total: " + playerZeroGoals);
        System.out.println("Total goals: " + totalGoals);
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
            System.out.println("the input must be betwen " + min + " and " + max + "!");
        }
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