import java.util.ArrayList;
import java.util.List;

/**
 * UC1: Initialize Train and Display Consist Summary
 */
public class UC1 {

    public static void main(String[] args) {
        // Application prints welcome message
        System.out.println("=== Train Consist Management App ===");

        // Train consist is initialized using a dynamic List
        List<String> bogieList = new ArrayList<>();

        // Display the initial bogie count
        System.out.println("Initial Bogie Count: " + bogieList.size());
    }
}