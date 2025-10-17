package strategies.gpa;

import models.Student;
import models.Grade;
import managers.GradeManager;

import java.util.List;

/**
 * Çəkili GPA hesablayır (credits nəzərə alınır)
 */
public class WeightedGPAStrategy implements IGPAStrategy {

    private final GradeManager gradeManager;

    public WeightedGPAStrategy(GradeManager gradeManager) {
        this.gradeManager = gradeManager;
    }

    @Override
    public double calculateGPA(Student student) {
        if (student == null) return 0.0;

        List<Grade> grades = gradeManager.getGradesByStudent(student.getId());
        if (grades.isEmpty()) return 0.0;

        double weightedSum = 0.0;
        int totalCredits = 0;

        for (Grade g : grades) {
            weightedSum += g.getGradePoint() * g.getCredits();
            totalCredits += g.getCredits();
        }

        if (totalCredits == 0) {
            // fallback to simple mean
            double sum = 0.0;
            for (Grade g : grades) sum += g.getGradePoint();
            return sum / grades.size();
        }

        return weightedSum / totalCredits;
    }
}
