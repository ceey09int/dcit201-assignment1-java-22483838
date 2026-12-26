// Name: Christian Amponsah
// Student ID: 22483838
// Question: 4 - Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Adds a notification to the list
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Sends all notifications and returns total cost
    public double sendAll() {
        double totalCost = 0.0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        System.out.printf("Total cost: GHS %.2f%n", totalCost);

        return totalCost;
    }

    // Schedules only valid notifications that implement Schedulable
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable) {

                Schedulable schedulable = (Schedulable) notification;

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
