package test;

import main.TrainConsistManagementApp;
import main.TrainConsistManagementApp.Bogie;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class TrainConsistManagementAppTest {

    @Test
    public void testLoopFilteringLogic() {
        List<Bogie> bogies = Arrays.asList(new Bogie(50), new Bogie(70), new Bogie(80), new Bogie(60));
        List<Bogie> result = TrainConsistManagementApp.filterBogieByCapacityLoop(bogies, 60);
        assertEquals(2, result.size()); // 70 and 80
    }

    @Test
    public void testStreamFilteringLogic() {
        List<Bogie> bogies = Arrays.asList(new Bogie(50), new Bogie(70), new Bogie(80), new Bogie(60));
        List<Bogie> result = TrainConsistManagementApp.filterBogieByCapacityStream(bogies, 60);
        assertEquals(2, result.size()); // 70 and 80
    }

    @Test
    public void testLoopAndStreamResultsMatch() {
        List<Bogie> bogies = Arrays.asList(new Bogie(50), new Bogie(70), new Bogie(80), new Bogie(60));
        List<Bogie> loopResult = TrainConsistManagementApp.filterBogieByCapacityLoop(bogies, 60);
        List<Bogie> streamResult = TrainConsistManagementApp.filterBogieByCapacityStream(bogies, 60);
        assertEquals(loopResult.size(), streamResult.size());
    }

    @Test
    public void testExecutionTimeMeasurement() {
        List<Bogie> bogies = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            bogies.add(new Bogie(i % 100));
        }
        long start = System.nanoTime();
        TrainConsistManagementApp.filterBogieByCapacityLoop(bogies, 60);
        long end = System.nanoTime();
        assertTrue((end - start) > 0);
    }

    @Test
    public void testLargeDatasetProcessing() {
        List<Bogie> bogies = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            bogies.add(new Bogie(i % 120));
        }
        List<Bogie> loopResult = TrainConsistManagementApp.filterBogieByCapacityLoop(bogies, 60);
        List<Bogie> streamResult = TrainConsistManagementApp.filterBogieByCapacityStream(bogies, 60);
        assertEquals(loopResult.size(), streamResult.size());
    }
}