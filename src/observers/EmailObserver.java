package observers;

/**
 * Email vasitəsilə notification göndərir
 */
public class EmailObserver implements IObserver {

    private final String email;

    public EmailObserver(String email) {
        this.email = email;
    }

    @Override
    public void update(String message) {
        System.out.println("Email sent to " + email + ": " + message);
    }
}
