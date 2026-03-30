package ui;

import models.Appliance;
import models.UserProfile;
import services.BillCalculator;
import services.DataPersistence;

import java.util.List;
import java.util.Scanner;

public class ConsoleManager {
    private Scanner scanner = new Scanner(System.in);
    private UserProfile profile;

    public ConsoleManager() {
        profile = DataPersistence.loadData();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addAppliance(); break;
                case "2": viewAll(); break;
                case "3": generateMonthlyBill(); break;
                case "4": showInsights(); break;
                case "5": changeRate(); break;
                case "0":
                    DataPersistence.saveData(profile);
                    System.out.println("Saved. Goodbye.");
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option — try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Electricity Usage & Bill Analyzer ===");
        System.out.println("1) Add an Appliance");
        System.out.println("2) View All Appliances");
        System.out.println("3) Generate Monthly Bill Estimate");
        System.out.println("4) View Energy Saving Insights");
        System.out.println("5) Set Cost Per kWh (current: " + profile.getCostPerKwh() + ")");
        System.out.println("0) Save & Exit");
        System.out.print("Choose an option: ");
    }

    private void addAppliance() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Wattage (W): ");
        double watt = readDoubleOrRetry();
        System.out.print("Hours used per day: ");
        double hours = readDoubleOrRetry();
        profile.addAppliance(new Appliance(name, watt, hours));
        System.out.println("Appliance added: " + name);
    }

    private double readDoubleOrRetry() {
        while (true) {
            try {
                String s = scanner.nextLine().trim();
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private void viewAll() {
        List<Appliance> list = profile.getAppliances();
        if (list.isEmpty()) {
            System.out.println("No appliances recorded yet.");
            return;
        }
        System.out.println("Appliances:");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%d) %s\n", i+1, list.get(i).toString());
        }
    }

    private void generateMonthlyBill() {
        double total = BillCalculator.calculateMonthlyCost(profile);
        System.out.printf("Estimated monthly cost: %.2f (currency units)\n", total);
        System.out.println("Breakdown per appliance:");
        for (Appliance a : profile.getAppliances()) {
            double monthlyKwh = BillCalculator.calculateDailyConsumption(a) * 30;
            double cost = monthlyKwh * profile.getCostPerKwh();
            System.out.printf("- %s : %.2f kWh, cost: %.2f\n", a.getName(), monthlyKwh, cost);
        }
    }

    private void showInsights() {
        Appliance top = BillCalculator.getHighestConsumingAppliance(profile);
        if (top == null) {
            System.out.println("No data to analyze.");
            return;
        }
        double topDaily = BillCalculator.calculateDailyConsumption(top);
        System.out.println("Top power drainer: " + top.getName());
        System.out.printf("Daily: %.2f kWh — Monthly estimate: %.2f kWh\n", topDaily, topDaily * 30);
        System.out.println("Tip: Reduce usage hours or replace with a more efficient model to save energy.");
    }

    private void changeRate() {
        System.out.print("Enter new cost per kWh: ");
        double rate = readDoubleOrRetry();
        profile.setCostPerKwh(rate);
        System.out.println("Rate updated to " + rate);
    }
}
