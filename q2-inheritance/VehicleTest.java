// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-5678-24", 10.00, true),
            new IntercityBus("GT-9012-24", 45, 25.00, "STC"),
            new VipBus("GE-3456-24", 35, 30.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }
    }
    
}
