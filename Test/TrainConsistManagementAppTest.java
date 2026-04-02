package test;

import main.TrainConsistManagementApp;
import main.TrainConsistManagementApp.Bogie;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class TrainConsistManagementAppTest {

    private List<Bogie> createBogies() {
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("B1", "Sleeper", 72));
        bogies.add(new Bogie("B2", "AC Chair", 60));
        bogies.add(new Bogie("B3", "First Class", 40));
        bogies.add(new Bogie("B4", "Sleeper", 80));
        bogies.add(new Bogie("B5", "AC Chair", 75));
        return bogies;
    }

    @Test
    public void testFilter_CapacityGreaterThanThreshold() {
        List<Bogie> result = TrainConsistManagementApp.filterHighCapacityBogies(createBogies(), 70);
        result.forEach(System.out::println);
        assertTrue(result.stream().allMatch(b -> b.getCapacity() > 70));
    }

    @Test
    public void testFilter_NoBogiesMatching() {
        List<Bogie> result = TrainConsistManagementApp.filterHighCapacityBogies(createBogies(), 100);
        System.out.println("Filtered bogies size: " + result.size());
        assertTrue(result.isEmpty());
    }
}