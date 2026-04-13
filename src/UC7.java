import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Bogie Class: Represents a carriage with a name and capacity.
 */
class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Bogie{name='" + name + "', capacity=" + capacity + "}";
    }
}

/**
 * UC7: Sort Bogies by Capacity
 * Focus: Using Comparator to sort custom objects.
 */
public class UC7 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC7 ===");

        // 1. Create a List of Bogie objects
        List<Bogie> passengerBogies = new ArrayList<>();

        // 2. Add passenger bogie objects
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 56));
        passengerBogies.add(new Bogie("First Class", 24));
        passengerBogies.add(new Bogie("Economy", 80));

        System.out.println("Original List: " + passengerBogies);

        // 3. System applies a Comparator to sort by capacity (Ascending)
        // We use Comparator.comparingInt() for a clean, modern approach
        passengerBogies.sort(Comparator.comparingInt(b -> b.capacity));

        // 4. Display sorted bogies
        System.out.println("\n--- Bogies Sorted by Capacity (Low to High) ---");
        for (Bogie b : passengerBogies) {
            System.out.println(b);
        }

        // 5. Bonus: Sort by Capacity (High to Low)
        System.out.println("\n--- Bogies Sorted by Capacity (High to Low) ---");
        passengerBogies.sort(Comparator.comparingInt((Bogie b) -> b.capacity).reversed());
        passengerBogies.forEach(System.out::println);
    }
}