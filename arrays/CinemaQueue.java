import java.util.ArrayList;
import java.util.List;

public class CinemaQueue {

    private static final String CUT_NAME = "Colado";
    private static final String RENAMED_NAME = "Renombrado";

    public static void main(String[] args) {
        ArrayList<String> queue = new ArrayList<>(List.of("Javier", "Roxana", "Ethan", "Cassandra"));
        System.out.println("Initial: " + queue);

        // Inserts at the front; everyone else shifts one position right.
        queue.add(0, CUT_NAME);
        System.out.println("Cut in: " + queue);

        // The third person is index 2, counted after the line cutter joinded.
        queue.set(2, RENAMED_NAME);
        System.out.println("Renamed: " + queue);
    }
}