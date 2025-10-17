package strategies.gpa;

import models.Student;
import models.Grade;
import managers.GradeManager;

import java.util.List;

/**
 * Sadə GPA hesablayır (credits nəzərə alınmır)
 */
public class SimpleGPAStrategy implements IGPAStrategy {

    private final GradeManager gradeManager;

    public SimpleGPAStrategy(GradeManager gradeManager) {
        this.gradeManager = gradeManager;
    }

    @Override
    public double calculateGPA(Student student) {
        if (student == null) return 0.0;

        List<Grade> grades = gradeManager.getGradesByStudent(student.getId());
        if (grades.isEmpty()) return 0.0;

        double sum = 0.0;
        for (Grade g : grades) {
            sum += g.getGradePoint(); // Grade-də getGradePoint() metodunun olduğunu fərz edirik
        }

        return sum / grades.size();
    }
}
