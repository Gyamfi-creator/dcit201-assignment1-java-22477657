// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 4: Abstraction

import java.util.Locale;

public class NotificationTest {

    public static void main(String[] args) {

        // Create notification service
        NotificationService service
                = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Lecture starts at 8 AM."
        ));

        // Valid email
        service.add(new EmailNotification(
                "student@example.com",
                "Assignment reminder."
        ));

        // Valid push notification
        service.add(new PushNotification(
                "tok_12345678",
                "New course announcement."
        ));

        // Invalid phone number
        service.add(new SmsNotification(
                "12345",
                "Invalid phone test."
        ));

        // Invalid email address
        service.add(new EmailNotification(
                "student@example",
                "Invalid email test."
        ));

        // Invalid device token
        service.add(new PushNotification(
                "tok_123",
                "Invalid token test."
        ));

        // Long SMS containing 161 characters
        service.add(new SmsNotification(
                "0559876543",
                "A".repeat(161)
        ));

        // Send all notifications
        System.out.println("Sending notifications:");

        double totalCost = service.sendAll();

        // Print total cost
        System.out.printf(
                Locale.ROOT,
                "%nTotal cost: GHS %.2f%n",
                totalCost
        );

        // Schedule valid notifications
        System.out.println("\nScheduling notifications:");

        service.scheduleAll("2026-12-22 08:00");
    }
}
