package exceptions;

/**
 * Dərsin maksimum tutumu dolduqda
 */
public class CapacityFullException extends EnrollmentException {

    public CapacityFullException(String courseName) {
        super("Course " + courseName + " is full!");
    }
}
