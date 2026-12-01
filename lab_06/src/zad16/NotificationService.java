package zad16;

public class NotificationService {
    private NotificationSender sender;

    public NotificationService(NotificationSender sender) {
        this.sender = sender;
    }

    public void notifyUser(Notification notification) {
        sender.send(notification.format());
    }
}
