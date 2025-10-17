package exceptions;

/**
 * Multi-threading zamanı race condition və ya concurrent access zamanı
 */
public class ConcurrentAccessException extends UniversityException {

    public ConcurrentAccessException(String message) {
        super(message);
    }
}
