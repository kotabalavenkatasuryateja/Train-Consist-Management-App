import java.util.*;

public class UC2_TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== UC2: Add Passenger Bogies ===");

        // Step 1: Create ArrayList
        List<String> bogies = new ArrayList<>();

        // Step 2: Add bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // Step 3: Display bogies
        System.out.println("After Adding Bogies:");
        System.out.println(bogies);

        // Step 4: Remove one bogie
        bogies.remove("AC Chair");

        // Step 5: Check existence
        boolean exists = bogies.contains("Sleeper");

        // Step 6: Final output
        System.out.println("\nAfter Removing AC Chair:");
        System.out.println(bogies);

        System.out.println("\nIs Sleeper present? " + exists);
    }
}