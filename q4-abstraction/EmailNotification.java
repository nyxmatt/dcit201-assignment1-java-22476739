// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int atPosition = getRecipient().indexOf('@');
        if (atPosition == -1) {
            return false;
        }
        // The search starts at the @, so a dot before the @ does not count.
        return getRecipient().indexOf('.', atPosition) != -1;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
