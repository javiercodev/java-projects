import java.util.Scanner;

public class PhoneDirectory {

    private static final String EXIT = "exit";
    private static final int NOT_FOUND = -1;

    public static void main(String[] args) {
        // Parallel arrays: telephones[i] belongs to names[i].
        // Names must stay in alphabetical order, because binary search requires it.
        String[] names = {"Ana", "Carlos", "Elena", "Javier", "Lucía", "Marta", "Pablo", "Sara"};
        String[] telephones = {"611223344", "622334455", "633445566", "644556677", "655667788", "666778899", "677889900", "688990011"};

        printAgenda(names, telephones);
        try (Scanner s = new Scanner(System.in)) {
            searchContacts(s, names, telephones);
        }
    }

    // Prints every contact with its telephone.
    private static void printAgenda(String[] names, String[] telephones) {
        System.out.println("======== AGENDA ========");
        for (int i = 0; i < names.length; i++) {
            System.out.println("contact: " + names[i] + ", telephone: " + telephones[i]);
        }
    }

    // Asks for contact names until EXIT, showing each telephone and counting hits and misses.
    private static void searchContacts(Scanner s, String[] names, String[] telephones) {
        int found = 0, notFound = 0;
        while (true) {
            String target = readString(s, "Enter a contact name: ");
            if (target.equalsIgnoreCase(EXIT)) { break; }
            int index = binarySearch(names, target);
            if (index == NOT_FOUND) {
                notFound++;
                System.out.println("contact not found!");
            } else {
                found++;
                System.out.println("Telephone: " + telephones[index]);
            }
        }
        System.out.println("Found: " + found);
        System.out.println("Not found: " + notFound);
    }

    // Binary search on Strings (sorted array only): returns the position ignoring case, or NOT_FOUND.
    private static int binarySearch(String[] names, String target) {
        int low = 0, high = names.length - 1;
        while (low <= high) {
            // low + (high - low) / 2 avoids overflow with huge arrays.
            int mid = low + (high - low) / 2;
            if (names[mid].equalsIgnoreCase(target)) { return mid; }
            if (names[mid].compareToIgnoreCase(target) < 0) {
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