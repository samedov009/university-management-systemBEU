package observers;

/**
 * SMS vasitəsilə notification göndərir
 */
public class SMSObserver implements IObserver {

    private final String phoneNumber;

    public SMSObserver(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(String message) {
        System.out.println("SMS sent to " + phoneNumber + ": " + message);
    }
}
