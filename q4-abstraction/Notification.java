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
            return "Invalid recipient: " + recipient;
        }

        String displayedMessage = message;

        if (message.length() > 30) {
            displayedMessage = message.substring(0, 30) + "...";
        }

        return "Sending " + getChannel()
                + " to " + recipient
                + ": " + displayedMessage
                + " | Cost: GHS " + getCost();
    }
}