import java.util.Scanner;

public class RaceResults {

    private static final int MIN_RUNNERS = 5;
    private static final int MAX_RUNNERS = 20;

    private static final int FIRST_RUNNERS = 3;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size  = readIntInRange(s, "Enter the number of runners: ", MIN_RUNNERS, MAX_RUNNERS);
           
            String[] runners = new String[size];
            double[] times = new double[size];

            readRunner(s, runners, times);
            sortByTime(runners, times);
            printClassification(runners, times);
            printSummary(runners, times);
            timeLimit(s, runners, times);

        }
    }

    private static void readRunner(Scanner s, String[] runners, double[] times) {
        for (int i = 0; i < runners.length; i++) {
            int index = i + 1;
            runners[i] = readString(s, "Enter the name for runner " + index + ": ");
            times[i] = readNonNegativeDouble(s, "Enter the time for " + runners[i] + ": ");
        }
    }

    private static void sortByTime(String[] runners, double[] times) {
        for (int i = 0; i < times.length - 1; i++) {
            for (int j = 0; j < times.length - 1 - i; j++) {
                if (times[j] > times[j + 1]) {
                    double auxTimes = times[j];
                    times[j] = times[j + 1];
                    times[j + 1] = auxTimes;

                    String auxRunners = runners[j];
                    runners[j] = runners[j + 1];
                    runners[j + 1] = auxRunners;
                }
            }
        }
    }

    private static void printClassification(String[] runners, double[] times) {
        System.out.println("========= CLASSIFICATION ==========");
        for (int i = 0; i < runners.length; i++) {
            int index = i + 1;
            System.out.print("position: " + index + ", runner: " + runners[i] + ", time: ");
            System.out.printf("%.2f%n", times[i]);
        }
    }

    private static void printSummary(String[] runners, double[] times) {
        System.out.println("========= FIRST THREE RUNNERS ===========");
        for (int i = 0; i < FIRST_RUNNERS; i++) {
            int index = i + 1;
            double difference = times[i] - times[0];
            System.out.println(index == 1
                    ? "winner: " + runners[i]
                    : "runner " + index + ": " + difference + " difference"
            );
        }
    }

    private static void timeLimit(Scanner s, String[] runners, double[] times) {
       double time =  readNonNegativeDouble(s, "Enter a time: ");
        int total = 0;
        for (int i = 0; i < times.length; i++) {
            if (times[i] > time) { total++; System.out.println(runners[i]); }
        }
        System.out.println("Total: " + total);
    }

    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
            System.out.println("the input cannot be empty!");
        }
    }

    private static double readNonNegativeDouble(Scanner s, String prompt) {
        while (true) {
            double value = readDouble(s, prompt);
            if (value >= 0) { return value; }
            System.out.println("the value cannot be negative!");
        }
    }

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

    private static final int readIntInRange(Scanner s, String prompt, int min, int max) {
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