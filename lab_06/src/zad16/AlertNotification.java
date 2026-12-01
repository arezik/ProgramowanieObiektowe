package zad16;

public class AlertNotification extends Notification {
    public AlertNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String format() {
        return "[ALERT] Do " + getRecipient() + ": " + getMessage();
    }
}
