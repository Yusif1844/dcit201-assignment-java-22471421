import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double totalCost = 0.0;

        for (Notification notification : notifications) {
            // System.out.println(notification.send()); // send() is undefined for Notification
            System.out.println("Sending notification...");

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification instanceof Schedulable
                    && notification.isValidRecipient()) {

                Schedulable schedulable =
                        (Schedulable) notification;

                schedulable.schedule(dateTime);
            }
        }
    }
}
