// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.00, true),
            new IntercityBus("AS-4321-22", 50, 20.00, "Savannah Express"),
            new VipBus("GE-9876-25", 30, 40.00, "Volta Coaches", true)
        };
        String[] labels = {"Trotro", "Taxi", "Intercity bus", "VIP bus"};

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(labels[i] + " details: " + vehicles[i].getDetails());
            System.out.printf("%s fare for %.0f km: GHS %.2f%n",
                    labels[i], km, vehicles[i].calculateFare(km));
        }
    }
}
