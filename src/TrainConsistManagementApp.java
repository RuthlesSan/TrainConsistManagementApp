//Version 8
package main;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class TrainConsistManagementApp {

    // Inner class Bogie
    public static class Bogie {
        private String bogieId;
        private String type;
        private int capacity;

        public Bogie(String bogieId, String type, int capacity) {
            this.bogieId = bogieId;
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
            return "Bogie ID: " + bogieId + ", Type: " + type + ", Capacity: " + capacity;
        }
    }

    // Method to filter bogies by capacity
    public static List<Bogie> filterHighCapacityBogies(List<Bogie> bogies, int threshold) {
        return bogies.stream()
                .filter(b -> b.getCapacity() > threshold)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("B1", "Sleeper", 72));
        bogies.add(new Bogie("B2", "AC Chair", 60));
        bogies.add(new Bogie("B3", "First Class", 40));
        bogies.add(new Bogie("B4", "Sleeper", 80));
        bogies.add(new Bogie("B5", "AC Chair", 75));

        List<Bogie> filtered = filterHighCapacityBogies(bogies, 70);
        filtered.forEach(System.out::println);
    }
}