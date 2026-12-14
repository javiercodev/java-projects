import java.util.Scanner;

public class Cafeteria {

    private static final int EXIT = 0;
    private static final int NOT_FOUND = -1;

    public static void main(String[] args) {
        // Parallel arrays: index i is the same product in all three.
         // Codes must stay sorted in ascending order, because binary search requires it.
        int[] codes = {10, 15, 22, 31, 38, 44, 57, 63};
        String[] products = {"Coffee", "Tea", "Juice", "Toast", "Croissant", "Sandwich", "Muffin", "Shake"};
        double[] prices = {1.20, 1.10, 2.00, 1.80, 1.50, 3.50, 1.00, 2.50};
        
        try (Scanner s = new Scanner(System.in)) {
            printMenu(codes, products, prices);
            searchWithCodes(s, codes, products, prices);
        }
    }

    // Prints every product with its code and price.
    private static void printMenu(int[] codes, String[] products, double[] prices) {
        System.out.println("========= MENU =========");
        for (int i = 0; i < codes.length; i++) {
            System.out.println("code: " + codes[i] + ", product: " + products[i] + ", price: " + prices[i]);
        }
    }

    // Asks for product codes until EXIT, accumulating the number of products and the ticket total.
    private static void searchWithCodes(Scanner s, int[] codes, String[] products, double[] prices) {
        double ticket = 0; 
        int ordered = 0;

        while (true) {
            int target = readInt(s, "Enter the code of the product: ");
            if (target == EXIT) { break; }
            int index = binarySearch(codes, target);

            System.out.println(index == NOT_FOUND
                    ? "product not found!"
                    : products[index] + ", " + prices[index]
            );

            // Only valid codes count towards the order.
            if (index != NOT_FOUND) { ordered++; ticket += prices[index]; }
        }

        System.out.println("Ordered: " + ordered);
        System.out.println("Ticket: " + ticket);
    }

    // Binary search (sorted array only): returns the position of target, or NOT_FOUND.
    private static int binarySearch(int[] values, int target) {
        int low = 0, high = values.length - 1;
        while (low <= high) {
            // low + (high - low) / 2 avoids overflow with huge arrays.
            int mid = low + (high - low) / 2;
            if (values[mid] == target) { return mid; }
            if (values[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return NOT_FOUND;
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