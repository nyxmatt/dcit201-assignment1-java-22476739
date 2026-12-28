// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 2

public class Taxi extends Vehicle {
    private static final int TAXI_CAPACITY = 4;

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            // Multiplying by 1.20 adds 20% to the normal fare.
            fare = fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String acText = "No";
        if (airConditioned) {
            acText = "Yes";
        }
        return super.getDetails() + " | A/C: " + acText;
    }
}
