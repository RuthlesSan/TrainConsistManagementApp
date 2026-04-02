package main;

import java.util.*;
import java.util.stream.*;

public class TrainConsistManagementApp {

    // GoodsBogie class
    public static class GoodsBogie {
        public String type;   // e.g., Cylindrical, Rectangular
        public String cargo;  // e.g., Petroleum, Coal, Grain

        public GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }
    }

    // Safety compliance check
    public static boolean isTrainSafetyCompliant(List<GoodsBogie> goodsBogies) {
        return goodsBogies.stream()
                .allMatch(bogie -> !bogie.type.equalsIgnoreCase("Cylindrical")
                        || bogie.cargo.equalsIgnoreCase("Petroleum"));
    }

    public static void main(String[] args) {
        List<GoodsBogie> goodsBogies = new ArrayList<>();
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Rectangular", "Coal"));
        goodsBogies.add(new GoodsBogie("Open", "Grain"));

        boolean isSafe = isTrainSafetyCompliant(goodsBogies);

        if (isSafe) {
            System.out.println("Train is SAFETY COMPLIANT.");
        } else {
            System.out.println("Train is NOT SAFE! Check cargo assignments.");
        }
    }
}