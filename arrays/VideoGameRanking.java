import java.util.Scanner;

public class VideoGameRanking {

    private static final int MIN_PLAYERS = 4;
    private static final int MAX_PLAYERS = 12;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the numbers of players: ", MIN_PLAYERS, MAX_PLAYERS);
            
            String[] players = new String[size];
            int[] points = new int[size];
            int[] games = new int[size];

            readPlayer(s, players, points, games);
            sortByPoints(players, points, games);
            printRanking(players, points, games);

            System.out.println("Top 3: " + players[2]);

            double[] average = averagePoints(points, games);
            printBetterAverage(players, average);

        }
    }

    private static void readPlayer(Scanner s, String[] players, int[] points, int[] games) {
        for (int i = 0; i < players.length; i++) {
            int index = i + 1; 
            players[i] = readString(s, "Enter the name for player " + index + ": ");
            points[i] = readNonNegativeInt(s, "Enter the points for " + players[i] + ": ");
            games[i] = readNonNegativeInt(s, "Enter the played games for " + players[i] + ": ");
        }
    }

    private static void sortByPoints(String[] players, int[] points, int[] games) {
        for (int i = 0; i < points.length - 1; i++) {
            for (int j = 0; j < players.length - 1 - i; j++) {
                if (points[j] < points[j + 1] || (points[j] == points[j + 1] && games[j] > games[j + 1])) {
                    int auxPoints = points[j];
                    points[j] = points[j + 1];
                    points[j + 1] = auxPoints;

                    int auxGames = games[j];
                    games[j] = games[j + 1];
                    games[j + 1] = auxGames;

                    String auxPlayers = players[j];
                    players[j] = players[j + 1];
                    players[j + 1] = auxPlayers;
                } 
            }
        }
    }

    private static void printRanking(String[] players, int[] points, int[] games) {
        for (int i = 0; i < players.length; i++) {
            int index = i + 1;
            double pointGames = (double) points[i] / games[i];
            System.out.print(index + ". " + players[i] + ", points: " + points[i] + ", games: " + games[i] + ", ");
            System.out.printf("points-per-game: %.2f%n", pointGames);
        }
    }

    private static double[] averagePoints(int[] points, int[] games) {
        double[] average = new double[points.length];
        for (int i = 0; i < points.length; i++) {
            average[i] = (double) points[i] / games[i]; 
        }
        return average;
    }

    private static void printBetterAverage(String[] players, double[]average) {
        double topAverage = average[0];
        int indexTop = 0;
        for (int i = 0; i < average.length; i++) {
            if (average[i] > topAverage) { topAverage = average[i]; indexTop = i;}
        }
        System.out.println("Better average per game: " + players[indexTop]);
    }

    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
            System.out.println("the input cannot be empty!");
        }
    }

    private static int readIntInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= min && value <= max) { return value; }
            System.out.println("the value must be between " + min + " and " + max + "!");
        }
    }

    private static int readNonNegativeInt(Scanner s, String prompt) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= 0) { return value; }
            System.out.println("the value cannot be negative!");
        }
    }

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