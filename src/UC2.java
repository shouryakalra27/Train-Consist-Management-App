import java.util.ArrayList;
import java.util.List;

/**
 * UC2: Add Passenger Bogies to Train
 * Demonstrates CRUD operations: add(), remove(), and contains().
 */
public class UC2 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC2 ===");

        // 1. Create an ArrayList for passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // 2. Add bogies: Sleeper, AC Chair, First Class
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        // 3. Print the list after insertion
        System.out.println("Current Consist: " + passengerBogies);
        System.out.println("Total Bogies: " + passengerBogies.size());

        // 4. Remove one bogie (AC Chair)
        System.out.println("\n--- Detaching AC Chair bogie ---");
        passengerBogies.remove("AC Chair");

        // 5. Use contains() to check if Sleeper exists
        System.out.println("Is Sleeper bogie present? " + passengerBogies.contains("Sleeper"));
        System.out.println("Is AC Chair bogie present? " + passengerBogies.contains("AC Chair"));

        // 6. Print final list state
        System.out.println("\nFinal Consist Summary: " + passengerBogies);
        System.out.println("Final Bogie Count: " + passengerBogies.size());
    }
}