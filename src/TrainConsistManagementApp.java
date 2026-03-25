//Version 2
import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Initialize Passenger Bogie List
        List<String> passengerBogies = new ArrayList<>();

        // Adding Bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("\nPassenger bogies after addition:");
        System.out.println(passengerBogies);

        // Removing a Bogie (AC Chair)
        passengerBogies.remove("AC Chair");

        System.out.println("\nAfter removing 'AC Chair':");
        System.out.println(passengerBogies);

        // Checking existence of Sleeper
        boolean exists = passengerBogies.contains("Sleeper");

        System.out.println("\nIs 'Sleeper' present? " + exists);

        // Final List State
        System.out.println("\nFinal Passenger Bogies:");
        System.out.println(passengerBogies);

        // Continue to next use case
        System.out.println("\nSystem ready for further operations...");
    }
}