package services;

import models.Appliance;
import models.UserProfile;

import java.util.List;

public class BillCalculator {
    public static double calculateDailyConsumption(Appliance app) {
        return (app.getWattage() * app.getHoursUsedPerDay()) / 1000.0; // kWh per day
    }

    public static double calculateMonthlyCost(UserProfile profile) {
        double total = 0.0;
        List<Appliance> apps = profile.getAppliances();
        for (Appliance a : apps) {
            double dailyKwh = calculateDailyConsumption(a);
            total += dailyKwh * profile.getCostPerKwh() * 30; // 30-day month
        }
        return total;
    }

    public static Appliance getHighestConsumingAppliance(UserProfile profile) {
        Appliance top = null;
        double maxMonthlyKwh = 0.0;
        for (Appliance a : profile.getAppliances()) {
            double monthlyKwh = calculateDailyConsumption(a) * 30;
            if (top == null || monthlyKwh > maxMonthlyKwh) {
                top = a;
                maxMonthlyKwh = monthlyKwh;
            }
        }
        return top;
    }
}
