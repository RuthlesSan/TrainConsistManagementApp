package main;

import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;

public class TrainConsistManagementApp {

    public static boolean validateTrainID(String trainID) {
        // Regex: TRN- followed by exactly 4 digits
        Pattern pattern = Pattern.compile("TRN-\\d{4}");
        Matcher matcher = pattern.matcher(trainID);
        return matcher.matches();
    }

    public static boolean validateCargoCode(String cargoCode) {
        // Regex: PET- followed by exactly 2 uppercase letters
        Pattern pattern = Pattern.compile("PET-[A-Z]{2}");
        Matcher matcher = pattern.matcher(cargoCode);
        return matcher.matches();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Train ID (format TRN-1234): ");
        String trainID = sc.nextLine();
        if (validateTrainID(trainID)) {
            System.out.println("Train ID is valid.");
        } else {
            System.out.println("Train ID is INVALID.");
        }

        System.out.print("Enter Cargo Code (format PET-AB): ");
        String cargoCode = sc.nextLine();
        if (validateCargoCode(cargoCode)) {
            System.out.println("Cargo Code is valid.");
        } else {
            System.out.println("Cargo Code is INVALID.");
        }

        sc.close();
    }
}