package test;

import main.TrainConsistManagementApp;
import main.TrainConsistManagementApp.Bogie;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class TrainConsistManagementAppTest {

    @Test
    public void testGrouping_BogiesGroupedByType() {
        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 72),
                new Bogie("AC Chair", 60),
                new Bogie("Sleeper", 70),
                new Bogie("First Class", 50)
        );

        Map<String, List<Bogie>> grouped = TrainConsistManagementApp.groupBogiesByType(bogies);

        // Check if all keys exist
        assertTrue(grouped.containsKey("Sleeper"));
        assertTrue(grouped.containsKey("AC Chair"));
        assertTrue(grouped.containsKey("First Class"));

        // Check group sizes
        assertEquals(2, grouped.get("Sleeper").size());
        assertEquals(1, grouped.get("AC Chair").size());
        assertEquals(1, grouped.get("First Class").size());

        // Original list unchanged
        assertEquals(4, bogies.size());
    }

    @Test
    public void testGrouping_EmptyBogieList() {
        List<Bogie> bogies = new ArrayList<>();
        Map<String, List<Bogie>> grouped = TrainConsistManagementApp.groupBogiesByType(bogies);
        assertTrue(grouped.isEmpty());
    }
}