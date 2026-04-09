import java.util.*;

public class UC5_TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== UC5: Preserve Insertion Order of Bogies ===");

        // Step 1: Create LinkedHashSet
        Set<String> train = new LinkedHashSet<>();

        // Step 2: Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");

        // Step 3: Add duplicate (should be ignored)
        train.add("Sleeper");

        // Step 4: Display final formation
        System.out.println("Train Formation:");
        System.out.println(train);
    }
}