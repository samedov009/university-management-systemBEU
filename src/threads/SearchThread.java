package threads;

import managers.StudentManager;
import models.Student;

import java.util.List;
import java.util.function.Predicate;

/**
 * Search əməliyyatını paralel etmək
 */
public class SearchThread extends Thread {

    private final StudentManager studentManager;
    private final Predicate<Student> filter;
    private List<Student> result;

    public SearchThread(StudentManager studentManager, Predicate<Student> filter) {
        this.studentManager = studentManager;
        this.filter = filter;
    }

    @Override
    public void run() {
        result = studentManager.getAllStudents().stream()
                .filter(filter)
                .toList();
    }

    public List<Student> getResult() {
        return result;
    }
}

