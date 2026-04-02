package main;

import java.util.*;
import java.util.stream.Collectors;

public class TrainConsistManagementApp {

    // Bogie class to represent a train bogie
    public static class Bogie {
        public String type;
        public int capacity;

        public Bogie(String type, int capacity) {
            this.type = type;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return type + " [" + capacity + "]";
        }
    }

    // Method to group bogies by their type
    public static Map<String, List<Bogie>> groupBogiesByType(List<Bogie> bogies) {
        return bogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));
    }

    public static void main(String[] args) {
        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 72),
                new Bogie("AC Chair", 60),
                new Bogie("Sleeper", 70),
                new Bogie("First Class", 50)
        );

        Map<String, List<Bogie>> grouped = groupBogiesByType(bogies);

        grouped.forEach((type, list) -> System.out.println(type + ": " + list));
    }
}