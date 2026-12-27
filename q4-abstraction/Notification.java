// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 4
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
            return getChannel() + " failed: invalid recipient (" + recipient + ")";
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return "[" + getChannel() + "] To: " + recipient + " | Message: " + preview + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}

    

