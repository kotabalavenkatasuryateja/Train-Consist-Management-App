import java.util.*;

public class UC4_TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== UC4: Ordered Train Consist ===");

        // Step 1: Create LinkedList
        LinkedList<String> train = new LinkedList<>();

        // Step 2: Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("AC");
        train.add("Cargo");
        train.add("Guard");

        // Step 3: Insert Pantry Car at position 2
        train.add(2, "Pantry");

        // Step 4: Remove first and last bogie
        train.removeFirst();
        train.removeLast();

        // Step 5: Display final consist
        System.out.println("Final Train Consist:");
        System.out.println(train);
    }
}