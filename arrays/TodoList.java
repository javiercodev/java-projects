import java.util.ArrayList;
import java.util.Scanner;

public class TodoList {

    // The last option is the exit one and is shown as 0.
    private static final String[] OPTIONS = {"Add", "Show", "Complete", "Search", "Exit"};

    private static final int EXIT = 0;
    private static final int ADD_TASK = 1;
    private static final int SHOW_TASKS = 2;
    private static final int COMPLETE_TASK = 3;
    private static final int SEARCH_TASK = 4;
    private static final int MAX_OPTION = OPTIONS.length - 1;

    private static final int NOT_FOUND = -1;

    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        try (Scanner s = new Scanner(System.in)) {
            while (true) {
                showMenu();
                int option = readOption(s, "Select an option: ");
                if (option == EXIT) { break; }
                switch (option) {
                    case ADD_TASK -> addTask(s, tasks);
                    case SHOW_TASKS -> showTask(tasks);
                    case COMPLETE_TASK -> completeTask(s, tasks);
                    case SEARCH_TASK -> searchTask(s, tasks);
                    }
                System.out.println();
            }
            System.out.println("Goodbye!");
        }
    }

    // Prints the numbered options: the exit option is shown as 0.
    private static void showMenu() {
        System.out.println("========== TASKS ==========");
        for (int i = 0; i < OPTIONS.length; i++) {
            int number = (i == OPTIONS.length - 1) ? EXIT : i + 1;
            System.out.println(number + ". " + OPTIONS[i]);
        }
    }

    // Asks for a menu option, repeating until it is valid.
    private static int readOption(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int option = Integer.parseInt(s.nextLine().trim());
                if (option >= EXIT && option <= MAX_OPTION) { return option; }
                System.out.println("enter a number between " + EXIT + " and " + MAX_OPTION + "!" );
            } catch (NumberFormatException e) {
                System.out.println("invalid input!");
            }
        }
    }

    // Asks for a non-empty text, repeating until the user types something.
    private static String readTask(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            String task = s.nextLine().trim();
            if (!task.isEmpty()) { return task; }
            System.out.println("the task cannot be empty!");
        }
    }

    // Reads a task name and adds it at the end of the list.
    private static void addTask(Scanner s, ArrayList<String> tasks) {
        String task = readTask(s, "Enter the name of the task: ");
        tasks.add(task);
    }

    // Prints the current tasks, numbered from 1.
    private static void showTask(ArrayList<String> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet!");
            return;
        }
        System.out.println("Current tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    // Reads a task name and reports whether (and where) it was found.
    private static void searchTask(Scanner s, ArrayList<String> tasks) {
        int index = indexOfIgnoreCase(tasks, readTask(s, "Enter the name of the task: "));
        System.out.println(index == NOT_FOUND
                ?   "task not found!"
                : "Task found at position " + (index + 1) + "."
        );
    }
    
    // Reads a task name and removes it from the list if it exists.
    private static void completeTask(Scanner s, ArrayList<String> tasks) {
        int index = indexOfIgnoreCase(tasks, readTask(s, "Enter the name of the task: "));
        if (index == NOT_FOUND) {
            System.out.println("the task does not exist!");
        } else {
            tasks.remove(index);
            System.out.println("Task completed.");
        }
    }

    // Returns the position of the task ignoring case, or NOT_FOUND. Only searches.
    private static int indexOfIgnoreCase(ArrayList<String> tasks, String task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).equalsIgnoreCase(task)) { return i; }
        }
        return NOT_FOUND;
    }
}