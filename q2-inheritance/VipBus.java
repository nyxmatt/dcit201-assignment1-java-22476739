// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 2

public class VipBus extends IntercityBus {
    private final boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        String wifiText = "No";
        if (hasWifi) {
            wifiText = "Yes";
        }
        return super.getDetails() + " | Wi-Fi: " + wifiText;
    }
}
