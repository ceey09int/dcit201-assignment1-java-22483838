// Name: Christian Amponsah
// Student ID: 22483838
// Question: 2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina to Legon"),
            new Taxi("GR-5678-24", 25.00, true),
            new IntercityBus("GR-9012-24", 50, 40.00, "VIP Jeoun"),
            new VipBus("GR-3456-24", 40, 60.00, "STC", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: GHS "
                    + vehicle.calculateFare(20));
            System.out.println("--------------------------------");
        }
    }
}
