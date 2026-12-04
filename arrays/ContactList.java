import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContactList {

    private static final int NOT_FOUND = -1;

    public static void main(String[] args) {
        ArrayList<String> contacts = new ArrayList<>(List.of("Frank", "Marta", "Alex", "Ethan", "Fabiana"));
        System.out.println("Contacts: " + contacts);

        try (Scanner s = new Scanner(System.in)) {
            String name = readName(s, "Enter a contact: ");
            toggleContact(contacts, name);
        }

        System.out.println("Contacts: " + contacts);
    }

    // Asks for a non-empty text, repeating until the user types something.
    private static String readName(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = s.nextLine().trim();
            if (!name.isEmpty()) { return name; }
            System.out.println("the name cannot be empty!");
        }
    }

    // Returns the position of the name ignoring case, or NOT_FOUND.
    private static int indexOfIgnoreCase(ArrayList<String> contacts, String name) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).equalsIgnoreCase(name)) { return i; }
        }
        return NOT_FOUND;
    }

    // If the contact exists it is removed; otherwise it is added at the end.
    private static void toggleContact(ArrayList<String> contacts, String name) {
        int index = indexOfIgnoreCase(contacts, name);
        if (index == NOT_FOUND) {
            contacts.add(name);
            System.out.println(name + " was not found, so it has been added.");
        } else {
            // Removing by index reuses the search result (no second scan).
            String removed = contacts.remove(index);
            System.out.println(removed + " was found at position " + index + " and has been removed.");
        }
    }
}