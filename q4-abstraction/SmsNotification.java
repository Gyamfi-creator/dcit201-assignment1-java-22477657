// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 4: Abstraction

public class SmsNotification extends Notification
        implements Schedulable {

    // Constructor
    public SmsNotification(String recipient,
                           String message) {

        super(recipient, message);
    }

    // Get notification channel
    @Override
    public String getChannel() {
        return "SMS";
    }

    // Validate phone number
    @Override
    public boolean isValidRecipient() {

        return getRecipient() != null
                && getRecipient().matches("0[0-9]{9}");
    }

    // Calculate SMS cost
    @Override
    public double getCost() {

        return Math.ceil(
                getMessage().length() / 160.0
        ) * 0.05;
    }

    // Schedule SMS
    @Override
    public String schedule(String dateTime) {

        return "SMS to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}