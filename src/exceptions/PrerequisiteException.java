package exceptions;

/**
 * Dərsə qəbul üçün prerequisitlər ödənmədikdə
 */
public class PrerequisiteException extends EnrollmentException {

    public PrerequisiteException(String courseName) {
        super("Prerequisite not met for course: " + courseName);
    }
}

