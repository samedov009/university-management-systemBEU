package observers;

import java.util.List;

/**
 * Subject interfeysi
 * Observer-ləri qeyd edir və onları update edir
 */
public interface ISubject {
    void registerObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers(String message);
}
