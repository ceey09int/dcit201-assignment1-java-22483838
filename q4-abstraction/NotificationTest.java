// Name: Christian Amponsah
// Student ID: 22483838
// Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        Notification sms = new SmsNotification(
                "0241234567",
                "Your MoMo transaction was successful."
        );

        // SMS longer than 160 characters
        Notification longSms = new SmsNotification(
                "0551234567",
                "This is a very long SMS message designed to test the SMS charging system. "
                + "It contains more than 160 characters, so the cost should be calculated "
                + "based on two message parts."
        );

        // Invalid SMS
        Notification invalidSms = new SmsNotification(
                "12345",
                "This SMS has an invalid recipient."
        );

        // Valid email
        Notification email = new EmailNotification(
                "student@example.com",
                "Your registration was successful."
        );

        // Invalid email
        Notification invalidEmail = new EmailNotification(
                "invalidemail.com",
                "This email has an invalid recipient."
        );

        // Valid push notification
        Notification push = new PushNotification(
                "tok_123456789",
                "You have received a new notification."
        );

        // Invalid push notification
        Notification invalidPush = new PushNotification(
                "token123",
                "This push notification has an invalid recipient."
        );

        // Add notifications
        service.add(sms);
        service.add(longSms);
        service.add(invalidSms);
        service.add(email);
        service.add(invalidEmail);
        service.add(push);
        service.add(invalidPush);

        // Send all notifications
        System.out.println("===== SENDING NOTIFICATIONS =====");
        service.sendAll();

        // Schedule all valid schedulable notifications
        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");
        service.scheduleAll("2026-12-26 09:00");
    }
}
