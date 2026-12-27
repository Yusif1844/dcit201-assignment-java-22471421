public class SmsNotification extends Notification
        implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int characters = getMessage().length();
        int parts = (int) Math.ceil(characters / 160.0);
        return parts * 0.05;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS scheduled for: " + dateTime);
    }
}

abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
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
}

interface Schedulable {
    void schedule(String dateTime);
}
