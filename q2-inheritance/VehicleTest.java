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
            printVehicle(labels[i], vehicles[i], km);
        }

        // These objects show the cases that the array does not cover.
        Vehicle plainVehicle = new Vehicle("GR-1111-20", 15, 5.00);
        Taxi plainTaxi = new Taxi("GT-2222-21", 10.00, false);
        VipBus plainVipBus = new VipBus("GE-3333-22", 30, 40.00, "Volta Coaches", false);
        printVehicle("Plain vehicle", plainVehicle, km);
        printVehicle("Taxi without A/C", plainTaxi, km);
        printVehicle("VIP bus without Wi-Fi", plainVipBus, km);

        System.out.println("Registration getter (taxi): " + plainTaxi.getRegistrationNumber());
        System.out.println("Capacity getter (taxi, always 4): " + plainTaxi.getCapacity());
        System.out.println("Company getter (VIP bus): " + plainVipBus.getCompany());
    }

    private static void printVehicle(String label, Vehicle vehicle, double km) {
        System.out.println(label + " details: " + vehicle.getDetails());
        System.out.printf("%s fare for %.0f km: GHS %.2f%n",
                label, km, vehicle.calculateFare(km));
    }
}
