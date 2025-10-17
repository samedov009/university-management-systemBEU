package observers;

/**
 * Subject implementasiyası
 * Observer-ləri saxlayır və notify edir
 */
import java.util.ArrayList;
import java.util.List;

public class NotificationObserver implements ISubject {

    private final List<IObserver> observers = new ArrayList<>();

    @Override
    public void registerObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (IObserver observer : observers) {
            observer.update(message);
        }
    }
}
