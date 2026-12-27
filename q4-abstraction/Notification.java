// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 4

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        if (message == null) {
            throw new IllegalArgumentException("Message must not be null");
        }
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage()   { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: invalid recipient '" + recipient + "'";
        }
        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;
        return String.format(java.util.Locale.US,
                "[%s] To: %s | Message: %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}