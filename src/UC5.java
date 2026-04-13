import java.util.LinkedHashSet;
import java.util.Set;

/**
 * UC5: Preserve Insertion Order of Bogies
 * Focus: Using LinkedHashSet for unique elements that maintain order.
 */
public class UC5 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC5 ===");

        // 1. Create a LinkedHashSet to represent the train formation
        // This ensures IDs are unique BUT preserves the order they were added
        Set<String> trainFormation = new LinkedHashSet<>();

        // 2. Attach bogies in a specific sequence
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        System.out.println("Initial Formation: " + trainFormation);

        // 3. Attempt to attach a duplicate bogie (e.g., Sleeper)
        System.out.println("\nAttempting to attach duplicate: 'Sleeper'...");
        boolean isAdded = trainFormation.add("Sleeper");

        // 4. Check if duplicate was ignored
        System.out.println("Was duplicate 'Sleeper' added? " + isAdded);

        // 5. Display final formation
        // Notice the order remains exactly as inserted (Engine first, Guard last)
        System.out.println("\nFinal Train Formation (Ordered & Unique):");
        System.out.println(trainFormation);

        System.out.println("Total Bogies in Formation: " + trainFormation.size());
    }
}