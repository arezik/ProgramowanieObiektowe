package zad16;

public class Main16 {
    public static void main(String[] args) {
        Notification alert = new AlertNotification("admin@firma.pl", "Awaria serwera");
        Notification info = new InfoNotification("jan@firma.pl", "Spotkanie o 10:00");

        new NotificationService(new EmailSender()).notifyUser(alert);
        new NotificationService(new SmsSender()).notifyUser(info);
        new NotificationService(new ConsoleSender()).notifyUser(alert);
    }
}
