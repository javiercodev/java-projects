import java.util.Scanner;
import java.util.Arrays;

public class ProductCatalog {

    private static final int MIN_PRODUCTS = 4;
    private static final int MAX_PRODUCTS = 10;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int size = readIntInRange(s, "Enter the number of products: ", MIN_PRODUCTS, MAX_PRODUCTS);

            // Parallel arrays: index i is the same product in both.
            String[] products = new String[size];
            double[] prices = new double[size];

            readProducts(s, products, prices);
            sortByPricesSelection(products, prices);
            printTable(products, prices);

            double price = readDouble(s, "Enter a price: ");
            showLowerPriceThan(price, products, prices);
        }
    }


    // Reads the name and price of every product.
    private static void readProducts(Scanner s, String[] products, double[] prices) {
        for (int i = 0; i < products.length; i++) {
            products[i] = readString(s, "Enter the name of the product " + (i + 1) + ": ");
            prices[i] = readDouble(s, "Enter the price of " + products[i] + ": ");
        }
    }

    // Selection sort, cheapest first: finds the minimun of the unsorted part and swaps it into position i.
    private static void sortByPricesSelection(String[] products, double[] prices) {
        for (int i = 0; i < prices.length - 1; i++) {
            // Only the position is remembered; the swap happens once, after the inner loop.
            int minIndex = i;

            for (int j = i + 1; j < prices.length; j++) {
                if (prices[j] < prices[minIndex]) { minIndex = j; }
            }

            if (minIndex != i) {
                // Both arrays are swapped together to keep each name with its price.
                double auxPrices = prices[i];
                prices[i] = prices[minIndex];
                prices[minIndex] = auxPrices;

                String auxProducts = products[i];
                products[i] = products[minIndex];
                products[minIndex] = auxProducts;
            }
        }
    }

    // Prints the catalog, one product per line.
    private static void printTable(String[] products, double[] prices) {
        System.out.println("========= PRODUCT CATALOG ==========");
        for (int i = 0; i < products.length; i++) {
            System.out.printf("Name product: " + products[i] + " | " + "Price: %.2f%n", prices[i]);
        }
    }

    // Prints the products cheaper than the given price, and how many there are.
    private static void showLowerPriceThan(double price, String[] products, double[] prices) {
        System.out.println("========== LOWER PRICES ==========");
        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < price) {
                System.out.println(products[i] + ": " + prices[i]);
                total++;
            }
        }
        System.out.println("Total: " + total);
    }

    // Asks for a decimal number, repeating until valid.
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

    // Asks for a non-empty text, repeating until the user types something.
    private static String readString(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = s.nextLine().trim();
            if (!text.isEmpty()) { return text; }
            System.out.println("the input cannot be empty!");
        }
    }

    // Asks for an integer within [min, max], repeating until valid.
    private static int readIntInRange(Scanner s, String prompt, int min, int max) {
        while (true) {
            int value = readInt(s, prompt);
            if (value >= min && value <= max) { return value; }
            System.out.println("the input must be between " + min + " and " + max);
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