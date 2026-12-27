// Cudjoe Elliot, 22470939, Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GT-2000-20", 8.0, true),
            new IntercityBus("AS-7788-22", 45, 20.0, "Metro Mass"),
            new VipBus("VR-9001-26", 30, 25.0, "VVIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | Fare for 20 km: GHS %.2f%n", vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
