import java.util.Scanner;

public class BirthdayAgenda {

    private static final int MIN_FRIENDS = 4;
    private static final int MAX_FRIENDS = 10;

    private static final int MIN_AGE = 1;
    private static final int MAX_AGE = 125;

    private static final int ADULT = 18;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the number of friends: ", MIN_FRIENDS, MAX_FRIENDS);

            // Parallel arrays: index i is the same friend in both.
            String[] names = new String[size];
            int[] ages = new int[size];

            readFriends(s, names, ages);
            sortByNamesBubble(names, ages);
            printList(names, ages);
            printSummary(ages);
        }
    }

    // Reads the name and age of every friend.
    private static void readFriends(Scanner s, String[] names, int[] ages) {
        for (int i = 0; i < names.length; i++) {
            names[i] = readString(s, "Enter the name for friend " + (i + 1) + ": ");
            ages[i] = readIntInRange(s, "Enter the age for " + names[i] + ": ", MIN_AGE, MAX_AGE);
        }
    }

    // Bubble sort, alphabetical (ignoring case). Both arrays are swapped together to keep each name with its age.
    private static void sortByNamesBubble(String[] names, int[] ages) {
        for (int i = 0; i < names.length - 1; i++) {
            for (int j = 0; j < names.length - 1 - i; j++) {
                if (names[j].compareToIgnoreCase(names[j + 1]) > 0) {
                    String auxNames = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = auxNames;

                    int auxAges = ages[j];
                    ages[j] = ages[j + 1];
                    ages[j + 1] = auxAges;
                }
            }
        }
    }

    // Prints every friend, one per line.
    private static void printList(String[] names, int[] ages) {
        System.out.println("========= FRIENDS =========");
        for (int i = 0; i < names.length; i++) {
            System.out.println("Name: " + names[i] + ", Age: " + ages[i]);
        }
    }

    // Prints how many friends are adults and the average age.
    private static void printSummary(int[] ages) {
        int adults = 0;
        int sum = 0;
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] >= ADULT) { adults++; }
            sum += ages[i];
        }
        System.out.println("Adults: " + adults);
        double average = (double) sum / ages.length;
        System.out.printf("Average: %.2f%n", average);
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
            System.out.println("the number must be between " + min + " and " + max + '!');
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