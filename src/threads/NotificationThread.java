package threads;

import observers.ISubject;

/**
 * Notification göndərmək üçün ayrı thread
 */
public class NotificationThread extends Thread {

    private final ISubject notificationSubject;
    private final String message;

    public NotificationThread(ISubject notificationSubject, String message) {
        this.notificationSubject = notificationSubject;
        this.message = message;
    }

    @Override
    public void run() {
        notificationSubject.notifyObservers(message);
    }
}

