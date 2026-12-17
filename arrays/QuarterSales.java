import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class QuarterSales {

    private static final int MIN_COMMERCIALS = 3;
    private static final int MAX_COMMERCIALS = 10;

    private static final int QUARTERS = 4; 

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the number of commercials: ", MIN_COMMERCIALS, MAX_COMMERCIALS);
            
            String[] commercials = new String[size];
            double[][] sales = new double[size][QUARTERS];

            readCommercial(s, commercials, sales);
            double[] total = totalAnnual(sales);
            sortByTotal(commercials, sales, total);
            printRanking(commercials, sales, total);
            printTopCommercialByQuarter(commercials, sales);
        }
    }

    private static void readCommercial(Scanner s, String[] commercials, double[][] sales) {
        for (int i = 0; i < commercials.length; i++) {
            int index = i + 1;
            commercials[i] = readString(s, "Enter the name for commercial " + (i + 1) + ": ");
            for (int j = 0; j < sales[i].length; j++) {
                int quarter = j + 1;
                sales[i][j] = readDoubleNonNegative(s, "Enter the sale for quarter " + quarter + ": ");
            }
        }
    }

    private static double[] totalAnnual(double[][] sales) {
        double[] total = new double[sales.length];
        for (int i = 0; i < sales.length; i++) {
            double commercialTotal = 0;
            for (int j = 0; j < sales[i].length; j++) {
                commercialTotal += sales[i][j];
            }
            total[i] = commercialTotal;
        }
        return total;
    }

    private static void sortByTotal(String[] commercials, double[][] sales, double[] total) {
        for (int i = 0; i < total.length - 1; i++) {
            for (int j = 0; j < total.length - 1 - i; j++) {
                if (total[j] < total[j + 1]) {
                    double auxTotal = total[j];
                    total[j] = total[j + 1];
                    total[j + 1] = auxTotal;

                    String auxCommercials = commercials[j];
                    commercials[j] = commercials[j + 1];
                    commercials[j + 1] = auxCommercials;

                    double[] auxSales = sales[j];
                    sales[j] = sales[j + 1];
                    sales[j + 1] = auxSales;
                }
            }
        }
    }

    private static void printRanking(String[] commercials, double[][] sales, double[] total) {
        System.out.println("========= RANKING =========");
        for (int i = 0; i < commercials.length; i++) {
            int index = i + 1;
            System.out.print(index + ". " + commercials[i] + " ");
            for (int j = 0; j < sales[i].length; j++) { int quarter = j + 1; System.out.print("quarter " + quarter + ": " + sales[i][j] + " "); }
            System.out.println(", total: " + total[i]);
        }
    }

    private static void printTopCommercialByQuarter(String[] commercials, double[][] sales) {
        for (int i = 0; i < QUARTERS; i++) {
            double top = sales[0][i];
            int topIndex = 0;
            int quarter = i + 1;
            for (int j = 0; j < sales.length; j++) {
                if (sales[j][i] > top) { top = sales[j][i]; topIndex = j; }
            }

            System.out.println("Top commercial for quearter " + quarter + ": " + commercials[topIndex]);
        }
    }

    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
            System.out.println("the input cannot be empty!");
        }
    }

    private static double readDoubleNonNegative(Scanner s, String prompt) {
        while (true) {
            double value = readDouble(s, prompt);
            if (value >= 0) { return value; }
            System.out.println("the value cannot be negative!");
        }
    }

    private static  double readDouble(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }

    private static int readIntInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= min && value <= max) { return value; }
            System.out.println("the value must be between " + min + " and " + max + "!");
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