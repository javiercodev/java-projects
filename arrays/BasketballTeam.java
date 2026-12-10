import java.util.Scanner;
import java.util.Arrays;

public class BasketballTeam {

    private static final int MIN_PLAYERS = 5;
    private static final int MAX_PLAYERS = 10;

    // Heights are in centimeters; the range catches typing mistakes
    private static final int MIN_HEIGHT = 120;
    private static final int MAX_HEIGHT = 250;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int n = readIntInRange(s, "Enter the number of players: ", MIN_PLAYERS, MAX_PLAYERS);
            
            // Parallel arrays: index i is the same player in both.
            String[] players = new String[n];
            int[] heights = new int[n];

            readPlayers(s, players, heights);
            sortByHeight(players, heights);
            printTable(players, heights);
            printSummary(players, heights);
        }
    }

    // Reads the name and height of every player.
    private static void readPlayers(Scanner s, String[] players, int[] heights) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("Player " + (i + 1) + ": ");
            players[i] = readString(s, "Enter the name: ");
            heights[i] = readIntInRange(s, "Enter the height: ", MIN_HEIGHT, MAX_HEIGHT);
        }
    }

    // Bubble sort, tallest first. Both arrays are swapped together to keep each name with its height.
    private static void sortByHeight(String[] players, int[] heights) {
        for (int i = 0; i < heights.length - 1; i++) {
            for (int j = 0; j < heights.length - 1 - i; j++) {
                if (heights[j] < heights[j + 1]) {
                    int auxHeight = heights[j];
                    heights[j] = heights[j + 1];
                    heights[j + 1] = auxHeight;

                    String auxPlayers = players[j];
                    players[j] = players[j + 1];
                    players[j + 1] = auxPlayers;
                }
            }
        }
    }

    // Prints the sorted team, one player per line.
    private static void printTable(String[] players, int[] heights) {
        System.out.println("========== BASKETBALL TEAM ==========");
        for (int i = 0; i < players.length; i++) {
            System.out.println("Position " + (i + 1) + ": " + players[i] + " | Height: " + heights[i]);
        }
    }

    // Prints the tallest, the shortest and the average height.
    // It relies on the arrays being sorted: the first is the tallest and the last the shorted.
    private static void printSummary(String[] players, int[] heights) {
        int last = heights.length - 1;
        System.out.println("Tallest: " + players[0] + " with " + heights[0]);
        System.out.println("Shortest: " + players[last] + " with " + heights[last]);
        System.out.printf("Average height: %.2f%n", average(heights));
    }

    // Returns the average (cast before dividing to avoid integer division).
    private static double average(int[] values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return (double) sum / values.length; 
    }

    // Asks for a non-empty text, repeating until the user types something.
    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
            System.out.println("the value cannot be empty!");
        }
    }

    // Asks for an integer within [min, max], repeating until valid.
    private static int readIntInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= min && value <= max) { return value; }
            System.out.println("the number must be between " + min + " and " + max);
        }
    }

    // Asks for an integer, repeating until the input is valid.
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