package exceptions;

/**
 * Bütün universitet xətalarının base class-ı
 */
public class UniversityException extends RuntimeException {

    public UniversityException() {
        super();
    }

    public UniversityException(String message) {
        super(message);
    }

    public UniversityException(String message, Throwable cause) {
        super(message, cause);
    }
}

