import java.util.Scanner;

public class EuropeanCapitals {

    private static final String EXIT = "exit";
    private static final int NOT_FOUND = -1;

    public static void main(String[] args) {
        // Parallel arrays: capitals[i] is the capital of countries[i].
        // Countries must stay in alphabetical order, because binary search requires it.
        String[] countries = { "Austria", "Belgium", "France", "Germany", "Greece", "Ireland", "Italy", "Portugal", "Spain", "Sweden"};
        String[] capitals = { "Vienna", "Brussels", "Paris", "Berlin", "Athens", "Dublin", "Rome", "Lisbon", "Madrid", "Stockholm"};

        try (Scanner s = new Scanner(System.in)) {
            searchCountry(s, countries, capitals);
        }
    }

    // Asks for countries until EXIT, showing each capital and counting hits and misses.
    private static void searchCountry(Scanner s, String[] countries, String[] capitals) {
        int found = 0, notFound = 0;
        while (true) {
            String target = readString(s, "Enter the name of a country: ");
            if (target.equalsIgnoreCase(EXIT)) { break; }
            int index = binarySearch(countries, target);

            System.out.println(index == NOT_FOUND
                    ?   "country not found!"
                    :   "Capital: " + capitals[index]
            );

            if (index != NOT_FOUND) { found++; } else { notFound++; }
        }
        System.out.println("Found: " + found);
        System.out.println("Not found: " + notFound);
    }

    // Binary search on Strings (sorted array only): returns the position ignoring case, or NOT_FOUND.
    private static int binarySearch(String[] values, String target) {
        // low + (high - low) / 2 avoids overflow with huge arrays.
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (values[mid].equalsIgnoreCase(target)) { return mid; }
            // compareToIgnoreCase < 0 means values[mid] comes before target alphabetically.
            if (values[mid].compareToIgnoreCase(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return NOT_FOUND;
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
}