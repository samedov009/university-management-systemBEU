package threads;

import managers.StudentManager;
import models.Student;

/**
 * RegistrationThread
 * Məqsəd: Tələbələri paralel qeydiyyatdan keçirmək
 * Race condition-ları önləmək üçün StudentManager-də synchronized metoddan istifadə edilir
 */
public class RegistrationThread extends Thread {

    private final StudentManager studentManager;
    private final Student student;

    public RegistrationThread(StudentManager studentManager, Student student) {
        this.studentManager = studentManager;
        this.student = student;
    }

    @Override
    public void run() {
        try {
            // Synchronized ilə thread-safe addStudent
            synchronized (studentManager) {
                boolean added = studentManager.addStudent(student);
                if (added) {
                    System.out.println("Student registered: " + student.getFullName());
                } else {
                    System.out.println("Failed to register student: " + student.getFullName());
                }
            }
        } catch (Exception e) {
            System.err.println("Error registering student " + student.getFullName());
            e.printStackTrace();
        }
    }
}

