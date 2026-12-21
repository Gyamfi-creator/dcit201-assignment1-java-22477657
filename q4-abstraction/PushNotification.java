// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 4: Abstraction

public class PushNotification extends Notification {

    // Constructor
    public PushNotification(String recipient,
                            String message) {

        super(recipient, message);
    }

    // Get notification channel
    @Override
    public String getChannel() {
        return "Push";
    }

    // Validate device token
    @Override
    public boolean isValidRecipient() {

        String token = getRecipient();

        return token != null
                && token.startsWith("tok_")
                && token.length() >= 12;
    }

    // Push notification is free
    @Override
    public double getCost() {
        return 0.0;
    }
}