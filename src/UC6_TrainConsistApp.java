import java.util.*;

public class UC6_TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== UC6: Bogie Capacity Mapping ===");

        // Step 1: Create HashMap
        Map<String, Integer> bogieMap = new HashMap<>();

        // Step 2: Add bogie-capacity pairs
        bogieMap.put("Sleeper", 72);
        bogieMap.put("AC Chair", 50);
        bogieMap.put("First Class", 30);

        // Step 3: Display mapping
        System.out.println("Bogie Capacity Details:");

        for (Map.Entry<String, Integer> entry : bogieMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}