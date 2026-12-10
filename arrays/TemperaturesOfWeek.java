import java.util.Scanner;

public class TemperaturesOfWeek {

    private static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    private static final int SIZE = DAYS.length;
    
    public static void main(String[] args) {
        double[] temps = new double[SIZE];
        try (Scanner s = new Scanner(System.in)) {
            fillTemps(s, temps);
            printTable(temps);
        }
    }

    private static void fillTemps(Scanner s, double[] temps) {
        for (int i = 0; i < temps.length; i++) {
            temps[i] = readTemp(s, "Temperature of " + DAYS[i] + ": ");
        }
    }

    private static void printTable(double[] temps) {
        System.out.printf("%-12s %11s%n", "DAY", "TEMPERATURE");
        System.out.println("-------------------------");
        for (int i = 0; i < temps.length; i++) {
            System.out.printf("%-12s %11.2f%n", DAYS[i], temps[i]);
        }
    }

    private static double readTemp(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }
}
