import java.util.Scanner;

public class TwoDayTournament {

    private static final int MIN_TEAMS = 4;
    private static final int MAX_TEAMS = 8;

    private static final int NUMBERS_OF_DAYS = 2;

    // Columns of the points matrix.
    private static final int DAY_ONE = 0;
    private static final int DAY_TWO = 1;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the number of teams: ", MIN_TEAMS, MAX_TEAMS);
            
            // Parallel structures: row i of the matrix is the same team as teams[i] and totals[i].
            String[] teams = new String[size];
            int[][] points = new int[size][NUMBERS_OF_DAYS];

            readTeam(s, teams, points);
            int[] totals = saveTotals(points);
            sortByTotalBubble(totals, teams, points);
            printClassification(teams, points, totals);
        }
    }

    // Reads the name and the points of both days for every team.
    private static void readTeam(Scanner s, String[] teams, int[][] points) {
        for (int i = 0; i < teams.length; i++) {
            teams[i] = readString(s, "Enter the name for team " + (i + 1) + ": ");
            points[i][DAY_ONE] = readInt(s, "Enter the points for the first part: ");
            points[i][DAY_TWO] = readInt(s, "Enter the points for the second part: ");
        }
    }

    // Returns the total of each team: the sum of its row.
    private static int[] saveTotals(int[][] points) {
        int[] totals = new int[points.length];
        for (int row = 0; row < points.length; row++) {
            // Reset per row: one total for each team.
            int sum = 0;
            for (int col = 0; col < points[row].length; col++) {
                sum += points[row][col];
            }
            totals[row] = sum;
        }
        return totals;
    }

    // Bubble sort, highest total first. Teams, totals and matrix rows are swapped together.
    private static void sortByTotalBubble(int[] totals, String[] teams, int[][] points) {
        for (int i = 0; i < totals.length - 1; i++) {
            for (int j = 0; j <totals.length - 1 - i; j++) {
                if (totals[j] < totals[j + 1]) {
                    int auxTotals = totals[j];
                    totals[j] = totals[j + 1];
                    totals[j + 1] = auxTotals;

                    String auxTeams = teams[j];
                    teams[j] = teams[j + 1];
                    teams[j + 1] = auxTeams;
                    
                    int auxPoints[] = points[j];
                    points[j] = points[j + 1];
                    points[j + 1] = auxPoints;
                }
            }
        }
    }

    // Prints the final ranking with the points of each day and the total.
    private static void printClassification(String[] teams, int[][] points, int[] totals) {
        System.out.println("========== TOTALS ==========");
        for (int i = 0; i < teams.length; i++) {
            int position = i + 1;
            System.out.println("Position: " + position + ", Team: " + teams[i] + ", Day 1: " + points[i][DAY_ONE] + ", Day 2: " + points[i][DAY_TWO] + ", Total: " + totals[i]);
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
            System.out.println("the value must be between " + min + " and " + max + "!");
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