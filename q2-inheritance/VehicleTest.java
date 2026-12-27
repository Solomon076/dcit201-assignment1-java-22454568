// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GT-5678-23", 8.0, true),
            new IntercityBus("GN-4321-22", 50, 20.0, "Metro Mass"),
            new VipBus("GE-9999-25", 40, 30.0, "STC", true)
        };

        double km = 20;
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }
}