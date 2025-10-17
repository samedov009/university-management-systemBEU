package exceptions;

/**
 * Tələbənin dərsə qeydiyyatı zamanı xətalar üçün
 */
public class EnrollmentException extends UniversityException {

    public EnrollmentException(String message) {
        super(message);
    }
}
