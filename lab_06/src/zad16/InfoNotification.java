package zad16;

public class InfoNotification extends Notification {
    public InfoNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String format() {
        return "[INFO] Do " + getRecipient() + ": " + getMessage();
    }
}
