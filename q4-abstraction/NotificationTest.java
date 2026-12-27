import java.util.ArrayList;
import java.util.List;

public class NotificationTest {

    private abstract static class Notification {
        protected final String message;

        protected Notification(String message) {
            this.message = message;
        }

        abstract boolean validate();

        abstract double getCost();

        abstract void send();

        boolean canSchedule() {
            return validate();
        }
    }

    private static class SmsNotification extends Notification {
        private final String phoneNumber;

        SmsNotification(String phoneNumber, String message) {
            super(message);
            this.phoneNumber = phoneNumber;
        }

        @Override
        boolean validate() {
            return phoneNumber != null
                    && phoneNumber.matches("0[0-9]{9}")
                    && message.length() <= 160;
        }

        @Override
        double getCost() {
            return validate() ? 0.15 : 0.0;
        }

        @Override
        void send() {
            if (validate()) {
                System.out.println("SMS sent to " + phoneNumber + ": " + message);
            } else {
                System.out.println("SMS failed: invalid phone number or message length.");
            }
        }
    }

    private static class EmailNotification extends Notification {
        private final String emailAddress;

        EmailNotification(String emailAddress, String message) {
            super(message);
            this.emailAddress = emailAddress;
        }

        @Override
        boolean validate() {
            return emailAddress != null
                    && emailAddress.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
        }

        @Override
        double getCost() {
            return validate() ? 0.10 : 0.0;
        }

        @Override
        void send() {
            if (validate()) {
                System.out.println("Email sent to " + emailAddress + ": " + message);
            } else {
                System.out.println("Email failed: invalid email address.");
            }
        }
    }

    private static class PushNotification extends Notification {
        private final String deviceToken;

        PushNotification(String deviceToken, String message) {
            super(message);
            this.deviceToken = deviceToken;
        }

        @Override
        boolean validate() {
            return deviceToken != null && !deviceToken.isBlank();
        }

        @Override
        double getCost() {
            return validate() ? 0.05 : 0.0;
        }

        @Override
        void send() {
            if (validate()) {
                System.out.println("Push sent to " + deviceToken + ": " + message);
            } else {
                System.out.println("Push failed: invalid device token.");
            }
        }
    }

    private static class NotificationService {
        private final List<Notification> notifications = new ArrayList<>();

        void add(Notification notification) {
            notifications.add(notification);
        }

        double sendAll() {
            double total = 0.0;
            for (Notification notification : notifications) {
                notification.send();
                total += notification.getCost();
            }
            return total;
        }

        void scheduleAll(String dateTime) {
            for (Notification notification : notifications) {
                if (notification.canSchedule()) {
                    System.out.println("Notification scheduled for " + dateTime);
                }
            }
        }
    }

    public static void main(String[] args) {

        // Create the notification service.
        NotificationService service = new NotificationService();

        // Create SMS notification.
        SmsNotification sms = new SmsNotification(
                "0241234567",
                "Your payment was successful.");

        // Create Email notification.
        EmailNotification email = new EmailNotification(
                "student@gmail.com",
                "Your registration is confirmed.");

        // Create Push notification.
        PushNotification push = new PushNotification(
                "tok_123456789",
                "You have a new notification.");

        // Create an invalid notification.
        SmsNotification invalid = new SmsNotification(
                "12345",
                "Invalid phone number.");

        // Create a long SMS notification.
        SmsNotification longSms = new SmsNotification(
                "0241234567",
                "A".repeat(170));

        // Add all notifications to the service.
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalid);
        service.add(longSms);

        // Send all notifications.
        double totalCost = service.sendAll();

        // Display total cost.
        System.out.println("Total Notification Cost: GHS "
                + totalCost);

        // Schedule eligible notifications.
        service.scheduleAll("2027-01-05 10:00");
    }
}
