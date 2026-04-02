// Self-contained testable code for UC14

import java.util.ArrayList;
import java.util.List;

// Custom Exception
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

// PassengerBogie class
class PassengerBogie {
    private int capacity;
    private String type;

    public PassengerBogie(String type, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Invalid capacity: " + capacity + ". Capacity must be > 0.");
        }
        this.type = type;
        this.capacity = capacity;
    }

    public int getCapacity() { return capacity; }
    public String getType() { return type; }
}

// Train class
class TrainConsistManagementApp {
    private List<PassengerBogie> trainBogies = new ArrayList<>();

    public void addBogie(String type, int capacity) {
        try {
            PassengerBogie bogie = new PassengerBogie(type, capacity);
            trainBogies.add(bogie);
            System.out.println("Bogie added: " + bogie.getType() + ", Capacity: " + bogie.getCapacity());
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<PassengerBogie> getTrainBogies() {
        return trainBogies;
    }
}

// Main class with test cases
public class TrainConsistManagementApp {

    public static void main(String[] args) {
        System.out.println("Running UC14 Test Cases...\n");

        // Test 1: Valid Bogie
        TrainConsistManagementApp train1 = new TrainConsistManagementApp();
        train1.addBogie("Sleeper", 50);
        if (train1.getTrainBogies().size() == 1) {
            System.out.println("Test 1 Passed: Valid bogie added.");
        } else {
            System.out.println("Test 1 Failed: Valid bogie not added.");
        }

        // Test 2: Zero Capacity Bogie
        TrainConsistManagementApp train2 = new TrainConsistManagementApp();
        train2.addBogie("AC", 0);
        if (train2.getTrainBogies().isEmpty()) {
            System.out.println("Test 2 Passed: Zero capacity bogie rejected.");
        } else {
            System.out.println("Test 2 Failed: Zero capacity bogie added.");
        }

        // Test 3: Negative Capacity Bogie
        TrainConsistManagementApp train3 = new TrainConsistManagementApp();
        train3.addBogie("FirstClass", -10);
        if (train3.getTrainBogies().isEmpty()) {
            System.out.println("Test 3 Passed: Negative capacity bogie rejected.");
        } else {
            System.out.println("Test 3 Failed: Negative capacity bogie added.");
        }

        // Test 4: Multiple Bogies
        TrainConsistManagementApp train4 = new TrainConsistManagementApp();
        train4.addBogie("Sleeper", 50);   // valid
        train4.addBogie("AC", -10);       // invalid
        train4.addBogie("FirstClass", 20);// valid
        train4.addBogie("ChairCar", 0);   // invalid
        if (train4.getTrainBogies().size() == 2) {
            System.out.println("Test 4 Passed: Only valid bogies added.");
        } else {
            System.out.println("Test 4 Failed: Bogie count mismatch.");
        }

        System.out.println("\nCurrent Train Consist for Test 4:");
        for (PassengerBogie b : train4.getTrainBogies()) {
            System.out.println(b.getType() + " - Capacity: " + b.getCapacity());
        }
    }
}