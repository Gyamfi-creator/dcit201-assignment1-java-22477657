// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notification> notifications
            = new ArrayList<>();

    // Add notification to the list
    public void add(Notification notification) {

        notifications.add(notification);
    }

    // Send all notifications and calculate total cost
    public double sendAll() {

        double totalCost = 0.0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {

                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule only valid and schedulable notifications
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(
                        schedulable.schedule(dateTime)
                );
            }
        }
    }
}