import java.util.*;
import java.util.stream.*;

public class UC10_TrainConsistApp {

    // Step 1: Bogie class
    static class Bogie {
        String name;
        int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {

        System.out.println("=== UC10: Total Seating Capacity ===");

        // Step 2: Create list
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 50));
        bogies.add(new Bogie("First Class", 30));
        bogies.add(new Bogie("Sleeper", 72));

        // Step 3: map + reduce
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)           // extract capacity
                .reduce(0, Integer::sum);       // sum all

        // Step 4: Output
        System.out.println("Total Seats = " + totalSeats);
    }
}