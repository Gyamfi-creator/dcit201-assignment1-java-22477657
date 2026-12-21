// Name: Gyamfi Justice Yeboah
// Student ID: 22477657
// Question 4: Abstraction

import java.util.Locale;

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {

        if (!isValidRecipient()) {
            return "Failed " + getChannel()
                    + ": invalid recipient " + recipient;
        }

        String preview = message;

        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        return String.format(
                Locale.ROOT,
                "%s | To: %s | Message: %s | Cost: GHS %.2f",
                getChannel(),
                recipient,
                preview,
                getCost()
        );
    }
}
