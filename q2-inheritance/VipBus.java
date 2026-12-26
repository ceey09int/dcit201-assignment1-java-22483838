// Name: Christian Amponsah
// Student ID: 22483838
// Question: 2 - Inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare,
                  String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + hasWifi;
    }
}
