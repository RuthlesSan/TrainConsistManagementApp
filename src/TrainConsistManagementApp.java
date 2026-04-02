package main;

import java.util.*;
import java.util.stream.*;

public class TrainConsistManagementApp {

    // Bogie class
    public static class Bogie {
        public int capacity;

        public Bogie(int capacity) {
            this.capacity = capacity;
        }
    }

    // Loop-based filtering
    public static List<Bogie> filterBogieByCapacityLoop(List<Bogie> bogies, int minCapacity) {
        List<Bogie> result = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > minCapacity) {
                result.add(b);
            }
        }
        return result;
    }

    // Stream-based filtering
    public static List<Bogie> filterBogieByCapacityStream(List<Bogie> bogies, int minCapacity) {
        return bogies.stream()
                .filter(b -> b.capacity > minCapacity)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Bogie> bogies = Arrays.asList(
                new Bogie(50),
                new Bogie(70),
                new Bogie(80),
                new Bogie(60)
        );

        // Loop timing
        long startLoop = System.nanoTime();
        List<Bogie> loopFiltered = filterBogieByCapacityLoop(bogies, 60);
        long endLoop = System.nanoTime();
        System.out.println("Loop filtered bogies count: " + loopFiltered.size());
        System.out.println("Loop execution time (ns): " + (endLoop - startLoop));

        // Stream timing
        long startStream = System.nanoTime();
        List<Bogie> streamFiltered = filterBogieByCapacityStream(bogies, 60);
        long endStream = System.nanoTime();
        System.out.println("Stream filtered bogies count: " + streamFiltered.size());
        System.out.println("Stream execution time (ns): " + (endStream - startStream));
    }
}