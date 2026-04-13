import java.util.LinkedList;

/**
 * UC4: Maintain Ordered Bogie IDs
 * Focus: Using LinkedList to simulate the physical chaining of a train.
 */
public class UC4 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC4 ===");

        // 1. Create a LinkedList for the consist
        // LinkedList is ideal for adding/removing at specific ends (head/tail)
        LinkedList<String> trainConsist = new LinkedList<>();

        // 2. Add bogies: Engine, Sleeper, AC, Cargo, Guard
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Initial Sequence: " + trainConsist);

        // 3. Insert a Pantry Car at position 2 (Index starts at 0)
        // Position 2 means it will be after 'Sleeper' and before 'AC Chair'
        System.out.println("\n--- Inserting Pantry Car at position 2 ---");
        trainConsist.add(2, "Pantry Car");
        System.out.println("After Insertion: " + trainConsist);

        // 4. Remove the first and last bogies
        System.out.println("\n--- Detaching First (Engine) and Last (Guard) bogies ---");
        trainConsist.removeFirst();
        trainConsist.removeLast();

        // 5. Display the final ordered train consist
        System.out.println("\nFinal Ordered Consist: " + trainConsist);
        System.out.println("Remaining Bogie Count: " + trainConsist.size());
    }
}