// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        // 20 characters repeated 10 times gives a message of 200 characters.
        String longMessage = "Bring your ID card. ".repeat(10);
        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to 10:30 am today."));
        service.add(new SmsNotification("0551234567", longMessage));
        service.add(new EmailNotification("ama.mensah@example.com", "Your results are ready."));
        service.add(new PushNotification("tok_a1b2c3d4", "The library closes at 8 pm."));
        service.add(new SmsNotification("12345", "This SMS must not be sent."));

        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", totalCost);

        service.scheduleAll("2027-01-15 09:00");
    }
}
