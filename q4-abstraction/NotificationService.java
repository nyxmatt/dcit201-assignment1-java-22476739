// Mathias Apusiyine Nyaaba | Student ID: 22476739 | Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double totalCost = 0;
        for (Notification notification : notifications) {
            System.out.println("Send result: " + notification.send());
            if (notification.isValidRecipient()) {
                totalCost = totalCost + notification.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {
                System.out.println("Schedule result: " + schedulable.schedule(dateTime));
            }
        }
    }
}
