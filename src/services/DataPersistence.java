package services;

import models.Appliance;
import models.UserProfile;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DataPersistence {
    private static final Path DATA_FILE = Paths.get("data", "saved_appliances.csv");

    public static UserProfile loadData() {
        UserProfile profile = new UserProfile();
        try {
            if (!Files.exists(DATA_FILE)) {
                Files.createDirectories(DATA_FILE.getParent());
                Files.createFile(DATA_FILE);
                // write header example
                try (BufferedWriter w = Files.newBufferedWriter(DATA_FILE, StandardCharsets.UTF_8)) {
                    w.write("Name,Wattage,HoursPerDay\n");
                }
                return profile;
            }

            try (BufferedReader r = Files.newBufferedReader(DATA_FILE, StandardCharsets.UTF_8)) {
                String line = r.readLine(); // skip header if present
                while ((line = r.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length < 3) continue;
                    String name = parts[0].trim();
                    double watt = Double.parseDouble(parts[1].trim());
                    double hours = Double.parseDouble(parts[2].trim());
                    profile.addAppliance(new Appliance(name, watt, hours));
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to load data: " + e.getMessage());
        }
        return profile;
    }

    public static void saveData(UserProfile profile) {
        try {
            if (!Files.exists(DATA_FILE.getParent())) Files.createDirectories(DATA_FILE.getParent());
            try (BufferedWriter w = Files.newBufferedWriter(DATA_FILE, StandardCharsets.UTF_8)) {
                w.write("Name,Wattage,HoursPerDay\n");
                for (Appliance a : profile.getAppliances()) {
                    w.write(String.format("%s,%.2f,%.2f\n", a.getName(), a.getWattage(), a.getHoursUsedPerDay()));
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }
}
