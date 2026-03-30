package models;

public class Appliance {
    private String name;
    private double wattage; // in Watts
    private double hoursUsedPerDay;

    public Appliance() {}

    public Appliance(String name, double wattage, double hoursUsedPerDay) {
        this.name = name;
        this.wattage = wattage;
        this.hoursUsedPerDay = hoursUsedPerDay;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWattage() { return wattage; }
    public void setWattage(double wattage) { this.wattage = wattage; }

    public double getHoursUsedPerDay() { return hoursUsedPerDay; }
    public void setHoursUsedPerDay(double hoursUsedPerDay) { this.hoursUsedPerDay = hoursUsedPerDay; }

    @Override
    public String toString() {
        return String.format("%s — %.2f W, %.2f hrs/day", name, wattage, hoursUsedPerDay);
    }
}
