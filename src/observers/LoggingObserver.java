package observers;

/**
 * Logging məqsədli observer
 */
public class LoggingObserver implements IObserver {

    @Override
    public void update(String message) {
        System.out.println("Log entry: " + message);
    }
}
