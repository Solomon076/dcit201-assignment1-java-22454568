// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) return false;
        int at = r.indexOf('@');
        return at > 0 && r.indexOf('.', at + 1) != -1;
    }

    @Override
    public double getCost() { return 0.0; }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}