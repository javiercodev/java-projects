import java.util.Random;
import java.util.Scanner;

public class WeeklyTemperatureAnalysis {

    private static final int WEEKS = 4;
    private static final int DAYS = 7;

    // Temperature range in tenths of a degree (5.0 to 35.0).
    private static final int MIN_TENTHS = 50;
    private static final int MAX_TENTHS = 350;  

    private static final String[] DAY_NAMES = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};

    public static void main(String[] args) {
        double[][] temp = new double[WEEKS][DAYS];
        fillRandomDouble(new Random(), temp, MIN_TENTHS, MAX_TENTHS);

        printTable(temp);

        double[] averageWeek = averageWeek(temp);
        double[] averageDay = averageDay(temp);
        printAverages(averageWeek, averageDay);

        printHottestDay(temp);

        try (Scanner s = new Scanner(System.in)) {
            showDaysAbove(s, temp);
        }

        int[] weekOrder = sortWeeks(averageWeek);
        printSortedWeeks(weekOrder, averageWeek);


    }

    // Fills the matrix with random temperatures between min and max tenths (one decimal).
    private static void fillRandomDouble(Random r, double[][] values, int min, int max) {
        for (int i = 0; i < values.length; i++) {
            for (int j = 0; j < values[i].length; j++) {
                values[i][j] = (r.nextInt(max - min + 1) + min) / 10.0;
            }
        }
    }

    // Prints the table with the day names as header and one row per week.
    private static void printTable(double[][] values) {
        System.out.print("        ");
        for (int j = 0; j < DAY_NAMES.length; j++) {
            System.out.print(DAY_NAMES[j] + " ");
            if (j != DAY_NAMES.length - 1) { System.out.print(" | "); }
        }
        System.out.println();

        for (int i = 0; i < values.length; i++) {
            System.out.print("Week " + (i + 1) + ": ");
            for (int j = 0; j < values[i].length; j++) {
                if (values[i][j] < 10) { System.out.print(" "); } // Keeps the columns aligned.
                System.out.print(values[i][j]);
                if (j != values[i].length - 1) { System.out.print(" | "); }
            }
            System.out.println();
        }
    }

    // Returns the average temperature of each week.
    private static double[] averageWeek(double[][] values){
        double[] average = new double[WEEKS];
        for (int week = 0; week < values.length; week++) {
            double sum = 0;
            for (int day = 0; day < values[week].length; day++) {
                sum += values[week][day];
            }
            average[week] = sum / DAYS;
        }
        return average;
    }

    // Returns the average temperature of each day of the week (all Mondays, all Tuesdays...).
    private static double[] averageDay(double[][] values) {
        double[] average = new double[DAYS];
        for (int days = 0; days < DAYS; days++) {
            double sum = 0;
            for (int weeks = 0; weeks < values.length; weeks++) {
                sum += values[weeks][days];
            }
            average[days] = sum / WEEKS;
        }
        return average;
    }

    // Prints the weekly averages and the averages per day of the week.
    private static void printAverages(double[] averageWeek, double[] averageDay) {
        System.out.println("\nAverage per week:");
        for (int i = 0; i < averageWeek.length; i++) {
            System.out.printf("Week " + (i + 1) + ": %.2f%n", averageWeek[i]);
        }

        System.out.println("\nAverage per day:");
        for (int i = 0; i < averageDay.length; i++) {
            System.out.printf(DAY_NAMES[i] + ": %.2f%n", averageDay[i]);
        }
    }

    // Prints the hottest day of the month (week, day name and temperature).
    private static void printHottestDay(double[][] values) {
        double max = values[0][0];
        int maxWeek = 0;
        int maxDay = 0;
        for (int week = 0; week < values.length; week++) {
            for (int day = 0; day < values[week].length; day++) {
                if (values[week][day] > max) {
                    max = values[week][day];
                    maxWeek = week;
                    maxDay = day;
                }
            }
        }
        System.out.println("The hottest day of the month is: ");
        System.out.println("Week: " + (maxWeek + 1));
        System.out.println("Day: " + DAY_NAMES[maxDay]);
        System.out.println("Value: " + max);
    }

    // Asks for a threshold and prints every day above it, followed by the total.
    private static void showDaysAbove(Scanner s, double[][] values) {
        double threshold = readDouble(s, "\nEnter a temperature: ");
        int total = 0;
        for (int week = 0; week < values.length; week++) {
            for (int day = 0; day < values[week].length; day++) {
                if (values[week][day] > threshold) {
                    System.out.println("Week: " + (week + 1) + " | Day: " + DAY_NAMES[day] + " | Value: " + values[week][day]);
                    total++;
                }
            }
        }
        System.out.println("Total: " + total);
    }

    // Asks for a decimal number, repeating until it can be parsed.
    private static double readDouble(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }

    // Returns the week sorted by average (hottest first) without modifying averageWeek.
    private static int[] sortWeeks(double[] averageWeek) {
        int[] order = new int[averageWeek.length];
        for (int i = 0; i < order.length; i++) { order[i] = i; }

        for (int i = 0; i < order.length - 1; i++) {
            for (int j = 0; j < order.length - 1 - i; j++) {
                if (averageWeek[order[j]] < averageWeek[order[j + 1]]) {
                    int aux = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = aux;
                }
            }
        }
        return order;
    }

    // Prints the weeks from hottest to coldest using the order array.
    private static void printSortedWeeks(int[] order, double[] averageWeek) {
        System.out.println("\nWeeks from hottest to coldest:");
        for (int i = 0; i < order.length; i++) {
            System.out.printf((i + 1) + ". Week " + (order[i] + 1) + ": %.2f%n", averageWeek[order[i]]);
        }
    }
}