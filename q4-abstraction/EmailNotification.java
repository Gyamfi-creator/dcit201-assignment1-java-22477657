// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 4: Abstraction

public class EmailNotification extends Notification
        implements Schedulable {

    // Constructor
    public EmailNotification(String recipient,
                             String message) {

        super(recipient, message);
    }

    // Get notification channel
    @Override
    public String getChannel() {
        return "Email";
    }

    // Validate email address
    @Override
    public boolean isValidRecipient() {

        String email = getRecipient();

        if (email == null) {
            return false;
        }

        int at = email.indexOf('@');

        return at >= 0
                && email.indexOf('.', at + 1) >= 0;
    }

    // Email is free
    @Override
    public double getCost() {
        return 0.0;
    }

    // Schedule email
    @Override
    public String schedule(String dateTime) {

        return "Email to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}