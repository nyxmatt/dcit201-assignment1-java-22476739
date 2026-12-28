// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 4

public class SmsNotification extends Notification implements Schedulable {
    private static final double COST_PER_PART = 0.05;
    // A double, so that the division in getCost() keeps the fraction.
    private static final double PART_LENGTH = 160.0;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        // A 0 followed by exactly 9 more digits.
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        double parts = Math.ceil(getMessage().length() / PART_LENGTH);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
