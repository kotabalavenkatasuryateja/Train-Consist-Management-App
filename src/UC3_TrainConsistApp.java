import java.util.*;

public class UC3_TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== UC3: Unique Bogie IDs ===");

        // Step 1: Create HashSet
        Set<String> bogieIds = new HashSet<>();

        // Step 2: Add bogie IDs (including duplicates)
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        // Step 3: Display unique IDs
        System.out.println("Unique Bogie IDs:");
        System.out.println(bogieIds);
    }
}