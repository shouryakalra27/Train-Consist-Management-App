import java.util.HashMap;
import java.util.Map;

/**
 * UC6: Map Bogie to Capacity
 * Focus: Using HashMap to store and retrieve key-value pairs.
 */
public class UC6 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC6 ===");

        // 1. Create a HashMap to store bogie names (Key) and capacities (Value)
        // String = Bogie Name, Integer = Seat/Load Capacity
        Map<String, Integer> bogieCapacityMap = new HashMap<>();

        // 2. Insert capacity values using put()
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 56);
        bogieCapacityMap.put("First Class", 24);
        bogieCapacityMap.put("Cargo", 1000); // 1000kg or units

        System.out.println("Bogie-Capacity mapping stored successfully.\n");

        // 3. Iterate through the map using entrySet()
        // This allows us to access both the Key and the Value at the same time
        System.out.println("--- Train Capacity Details ---");
        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            String bogieType = entry.getKey();
            Integer capacity = entry.getValue();
            System.out.println("Bogie: " + bogieType + " | Capacity: " + capacity);
        }

        // 4. Demonstrate Fast Lookup
        String searchBogie = "Sleeper";
        if (bogieCapacityMap.containsKey(searchBogie)) {
            System.out.println("\nQuick Lookup: The capacity of " + searchBogie +
                    " is " + bogieCapacityMap.get(searchBogie));
        }
    }
}