import java.util.Scanner;

public class StoreInventory {

    private static final String[] MENU_OPTIONS = {"Add product", "Remove product", "Sell product",
            "Ordered list", "Restocking notice", "Exit"};

    private static final int CAPACITY = 50;
    private static final int LOW_STOCK = 5;
    private static final int NOT_FOUND = -1;

    private static final int EXIT = 0;
    private static final int ADD_PRODUCT = 1;
    private static final int REMOVE_PRODUCT = 2;
    private static final int SELL_PRODUCT = 3;
    private static final int ORDERED_LIST = 4;
    private static final int RESTOCKING_NOTICE = 5;

    public static void main(String[] args) {
        // Parallel arrays: index i is the same product in all four.
        String[] codes = new String[CAPACITY];
        String[] names = new String[CAPACITY];
        double[] prices = new double[CAPACITY];
        int[] units = new int[CAPACITY];
        int occupied = 0; // Only positions [0, occupied) are in use.

        try (Scanner s = new Scanner(System.in)) {
            while (true) {
                printMenu();
                int option = readOption(s);
                if (option == EXIT) { break; }
                switch (option) {
                    case ADD_PRODUCT -> occupied = addProduct(s, codes, names, prices, units, occupied);
                    case REMOVE_PRODUCT -> occupied = removeProduct(s, codes, names, prices, units, occupied);
                    case SELL_PRODUCT -> sellProduct(s, codes, names, prices, units, occupied);
                    case ORDERED_LIST -> {
                        sortByName(codes, names, prices, units, occupied);
                        printTable(codes, names, prices, units, occupied);
                    }
                    case RESTOCKING_NOTICE -> restockingNotice(codes, names, units, occupied);
                }
                System.out.println();
            }
            System.out.println("Goodbye!");
        }
    }

    // Prints the numbered options: the exit option is shown as 0.
    private static void printMenu() {
        System.out.println("========== INVENTORY ==========");
        for (int i = 0; i < MENU_OPTIONS.length; i++) {
            int number = (i == MENU_OPTIONS.length - 1) ? EXIT : i + 1;
            System.out.println(number + ". " + MENU_OPTIONS[i]);
        }
    }

    // Returns the position of the code (ignoring case) among the used positions, or NOT_FOUND.
    private static int indexOfCode(String[] codes, int occupied, String code) {
        for (int i = 0; i < occupied; i++) {
            if (codes[i].equalsIgnoreCase(code)) { return i; }
        }
        return NOT_FOUND;
    }

    // Adds a product if there is room and the code is new. Returns the new 'occupied'.
    private static int addProduct(Scanner s, String[] codes, String[] names, double[] prices,
                                  int[] units, int occupied) {
        if (occupied == CAPACITY) {
            System.out.println("no space available!");
            return occupied;
        }

        String code = readString(s, "Enter the product code: ");
        if (indexOfCode(codes, occupied, code) != NOT_FOUND) {
            System.out.println("that code already exists!");
            return occupied;
        }

        codes[occupied] = code;
        names[occupied] = readString(s, "Enter the product name: ");
        prices[occupied] = readPositiveDouble(s, "Enter the product price: ");
        units[occupied] = readNonNegativeInt(s, "Enter the product units: ");
        return occupied + 1;
    }

    // Removes a product shifting the following ones left in the 4 arrays. Returns the new 'occupied'.
    private static int removeProduct(Scanner s, String[] codes, String[] names, double[] prices,
                                     int[] units, int occupied) {
        if (occupied == 0) {
            System.out.println("there are no products to remove!");
            return occupied;
        }

        int index = indexOfCode(codes, occupied, readString(s, "Enter the product code: "));
        if (index == NOT_FOUND) {
            System.out.println("there is no product with that code!");
            return occupied;
        }

        // Left to right: each position takes the value of the next one.
        for (int i = index; i < occupied - 1; i++) {
            codes[i] = codes[i + 1];
            names[i] = names[i + 1];
            prices[i] = prices[i + 1];
            units[i] = units[i + 1];
        }
        return occupied - 1;
    }

    // Sells units of a product after validating existence, quantity and stock.
    private static void sellProduct(Scanner s, String[] codes, String[] names, double[] prices,
                                    int[] units, int occupied) {
        if (occupied == 0) {
            System.out.println("there are no products to sell!");
            return;
        }

        int index = indexOfCode(codes, occupied, readString(s, "Enter the product code: "));
        if (index == NOT_FOUND) {
            System.out.println("there is no product with that code!");
            return;
        }

        int quantity = readInt(s, "Enter the units to sell: ");
        if (quantity <= 0) {
            System.out.println("the quantity must be greater than 0!");
            return;
        }
        if (quantity > units[index]) {
            System.out.println("not enough stock! available: " + units[index]);
            return;
        }

        units[index] -= quantity;
        System.out.println("\n========== Sale ==========");
        System.out.println("Code: " + codes[index]);
        System.out.println("Product: " + names[index]);
        System.out.println("Units: " + quantity);
        System.out.printf("Total: %.2f%n", quantity * prices[index]);
    }

    // Bubble sort by name (ignoring case); swaps ALL four parallel arrays together.
    private static void sortByName(String[] codes, String[] names, double[] prices,
                                   int[] units, int occupied) {
        for (int pass = 0; pass < occupied - 1; pass++) {
            for (int j = 0; j < occupied - 1 - pass; j++) {
                if (names[j].compareToIgnoreCase(names[j + 1]) > 0) {
                    String auxCode = codes[j];
                    codes[j] = codes[j + 1];
                    codes[j + 1] = auxCode;

                    String auxName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = auxName;

                    double auxPrice = prices[j];
                    prices[j] = prices[j + 1];
                    prices[j + 1] = auxPrice;

                    int auxUnits = units[j];
                    units[j] = units[j + 1];
                    units[j + 1] = auxUnits;
                }
            }
        }
    }

    // Prints the products with fewer than LOW_STOCK units.
    private static void restockingNotice(String[] codes, String[] names, int[] units, int occupied) {
        boolean any = false;
        for (int i = 0; i < occupied; i++) {
            if (units[i] < LOW_STOCK) {
                System.out.println(codes[i] + " - " + names[i] + ": " + units[i] + " units left");
                any = true;
            }
        }
        if (!any) { System.out.println("no products need restocking."); }
    }

    // Prints the inventory as a table with aligned columns.
    private static void printTable(String[] codes, String[] names, double[] prices,
                                   int[] units, int occupied) {
        if (occupied == 0) {
            System.out.println("the inventory is empty.");
            return;
        }
        System.out.printf("%-8s %-20s %10s %6s%n", "Code", "Name", "Price", "Units");
        for (int i = 0; i < occupied; i++) {
            System.out.printf("%-8s %-20s %10.2f %6d%n", codes[i], names[i], prices[i], units[i]);
        }
    }

    // Asks for a menu option, repeating until it is valid.
    private static int readOption(Scanner s) {
        while (true) {
            int option = readInt(s, "Select an option: ");
            if (option >= EXIT && option <= RESTOCKING_NOTICE) { return option; }
            System.out.println("the option must be between " + EXIT + " and " + RESTOCKING_NOTICE + "!");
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

    // Asks for a decimal number, repeating until the format is valid.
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

    // Asks for a decimal number greater than 0.
    private static double readPositiveDouble(Scanner s, String prompt) {
        while (true) {
            double value = readDouble(s, prompt);
            if (value > 0) { return value; }
            System.out.println("the value must be greater than 0!");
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

    // Asks for an integer >= 0.
    private static int readNonNegativeInt(Scanner s, String prompt) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= 0) { return value; }
            System.out.println("the value cannot be negative!");
        }
    }
}