import java.util.HashSet;
import java.util.Set;

/**
 * UC3: Track Unique Bogie IDs
 * Focus: Using HashSet to prevent duplicate registrations.
 */
public class UC3 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC3 ===");

        // 1. Create a HashSet to store unique Bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // 2. Adding bogie IDs (including intentional duplicates)
        bogieIds.add("BOG-101");
        bogieIds.add("BOG-102");
        bogieIds.add("BOG-103");

        // Intentional duplicates
        System.out.println("Attempting to add duplicate ID: BOG-101...");
        boolean isAdded1 = bogieIds.add("BOG-101");

        System.out.println("Attempting to add duplicate ID: BOG-102...");
        boolean isAdded2 = bogieIds.add("BOG-102");

        // 3. Observe the behavior of add()
        System.out.println("Was BOG-101 added again? " + isAdded1); // false
        System.out.println("Was BOG-102 added again? " + isAdded2); // false

        // 4. Print the final set
        System.out.println("\n--- Unique Registered Bogie IDs ---");
        System.out.println(bogieIds);

        // 5. Display the count
        System.out.println("Total Unique Bogies Registered: " + bogieIds.size());
    }
}