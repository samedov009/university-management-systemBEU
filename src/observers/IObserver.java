package observers;

/**
 * Observer interfeysi
 * Müxtəlif observer-lər (Email, SMS, Logging) bu interfeysi implement edir
 */
public interface IObserver {
    /**
     * Subject tərəfindən çağırılır, yeni məlumat gələndə
     * @param message notification və ya məlumat
     */
    void update(String message);
}
