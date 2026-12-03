import java.util.ArrayList;

public class ExampleArrayList {

    public static void main(String[] args) {
        // ArrayList: a list that grows and shrinks (unlike an array, its size is not fixed).
        ArrayList<String> colors = new ArrayList<>();

        colors.add("red");       // [red]
        colors.add("green");     // [red, green]
        colors.add("blue");      // [red, green, blue]
        colors.add(1, "yellow"); // Inserts at index 1 and shifts the rest right: [red, yellow, green, blue]
        colors.set(0, "black");  // Replaces index 0 (no shifting): [black, yellow, green, blue]
        colors.remove(2);        // Removes by index: [black, yellow, blue]
        colors.add("white");     // Adds at the end: [black, yellow, blue, white]
        colors.remove("yellow"); // Removes by value (first match): [black, blue, white]

        System.out.println(colors);        // [black, blue, white]
        System.out.println(colors.size()); // 3
        
        String[] things = {"book", "case", "water", "sandwich"};

        ArrayList<String> backpack = new ArrayList<>(); 

        // Copies the array into the list one element at a time.
        for (int i = 0; i < things.length; i++) {
            backpack.add(things[i]);
        }

        System.out.println(backpack);        // [book, case, water, sandwich]
        System.out.println(backpack.size()); // 4

        backpack.set(2, "juice");  // [book, case, juice, sandwich]
        backpack.remove(0);        // Shifts left: [case, juice, sandwich]
        backpack.add(1, "laptop"); // [case, laptop, juice, sandwich]

        System.out.println(backpack);        // [case, laptop, juice, sandwich]
        System.out.println(backpack.size()); // 4
    }
}