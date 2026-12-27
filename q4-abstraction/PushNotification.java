// Name: Afadu Francis Kwabena
// Student Id: 22482450
//Question number: 4

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Push"; }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token != null && token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost() { return 0; }
}