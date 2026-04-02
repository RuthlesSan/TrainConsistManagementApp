// Single-file Java Program for UC14

import java.util.ArrayList;
import java.util.List;

// Custom Exception
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

// Passenger Bogie Class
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

    public int getCapacity() {
        return capacity;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "PassengerBogie [type=" + type + ", capacity=" + capacity + "]";
    }
}

// Main Application
public class TrainConsistManagementApp {

    private List<PassengerBogie> trainBogies = new ArrayList<>();

    // Add bogie safely
    public void addBogie(String type, int capacity) {
        try {
            PassengerBogie bogie = new PassengerBogie(type, capacity);
            trainBogies.add(bogie);
            System.out.println("Bogie added: " + bogie);
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showTrainConsist() {
        System.out.println("\nCurrent Train Consist:");
        for (PassengerBogie b : trainBogies) {
            System.out.println(b);
        }
    }

    public static void main(String[] args) {
        TrainConsistManagementApp train = new TrainConsistManagementApp();

        // Test cases for main execution
        train.addBogie("Sleeper", 50);      // valid
        train.addBogie("AC", -10);          // invalid
        train.addBogie("FirstClass", 20);   // valid
        train.addBogie("ChairCar", 0);      // invalid

        train.showTrainConsist();
    }
}