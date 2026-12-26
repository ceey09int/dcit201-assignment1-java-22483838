// Name: Christian Amponsah
// Student ID: 22483838
// Question: 2 - Inheritance

public class Taxi extends Vehicle {

    private boolean airConditioned;

    // Constructor
    public Taxi(String reg, double baseFare, boolean airConditioned) {

        super(reg, 4, baseFare);

        this.airConditioned = airConditioned;
    }

    // Override calculateFare()
    @Override
    public double calculateFare(double km) {

        double fare = super.calculateFare(km);

        if (airConditioned) {
            return fare * 1.20;
        }

        return fare;
    }

    // Override getDetails()
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Air-conditioned: " + airConditioned;
    }

}
