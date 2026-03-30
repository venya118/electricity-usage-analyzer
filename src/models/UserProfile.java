package models;

import java.util.ArrayList;
import java.util.List;

public class UserProfile {
    private List<Appliance> appliances = new ArrayList<>();
    private double costPerKwh = 6.50; // default (₹6.50 per kWh)

    public List<Appliance> getAppliances() { return appliances; }

    public void addAppliance(Appliance a) { appliances.add(a); }

    public void removeAppliance(int index) { if (index>=0 && index<appliances.size()) appliances.remove(index); }

    public double getCostPerKwh() { return costPerKwh; }
    public void setCostPerKwh(double costPerKwh) { this.costPerKwh = costPerKwh; }
}
