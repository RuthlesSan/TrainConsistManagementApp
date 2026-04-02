package test;

import main.TrainConsistManagementApp;
import main.TrainConsistManagementApp.GoodsBogie;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class TrainConsistManagementAppTest {

    @Test
    public void testSafety_AllBogiesValid() {
        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Rectangular", "Coal")
        );
        assertTrue(TrainConsistManagementApp.isTrainSafetyCompliant(bogies));
    }

    @Test
    public void testSafety_CylindricalWithInvalidCargo() {
        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Coal"),
                new GoodsBogie("Rectangular", "Grain")
        );
        assertFalse(TrainConsistManagementApp.isTrainSafetyCompliant(bogies));
    }

    @Test
    public void testSafety_NonCylindricalBogiesAllowed() {
        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Rectangular", "Coal"),
                new GoodsBogie("Open", "Grain")
        );
        assertTrue(TrainConsistManagementApp.isTrainSafetyCompliant(bogies));
    }

    @Test
    public void testSafety_MixedBogiesWithViolation() {
        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Cylindrical", "Coal"),
                new GoodsBogie("Rectangular", "Grain")
        );
        assertFalse(TrainConsistManagementApp.isTrainSafetyCompliant(bogies));
    }

    @Test
    public void testSafety_EmptyBogieList() {
        List<GoodsBogie> bogies = new ArrayList<>();
        assertTrue(TrainConsistManagementApp.isTrainSafetyCompliant(bogies));
    }
}