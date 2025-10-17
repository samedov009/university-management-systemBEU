package managers;

import models.Grade;
import models.Student;
import models.Transcript;

import java.util.List;

/**
 * TranscriptManager
 * Məqsəd: Tələbənin transkriptini yaratmaq və göstərmək
 */
public class TranscriptManager {

    private final GradeManager gradeManager;

    public TranscriptManager(GradeManager gradeManager) {
        this.gradeManager = gradeManager;
    }

    // Tələbənin transkriptini yaratmaq
    public Transcript generateTranscript(Student student) {
        List<Grade> grades = gradeManager.getGrades(student.getId());
        double gpa = grades.stream()
                .mapToDouble(Grade::getNumericGrade)
                .average()
                .orElse(0.0);

        Transcript transcript = new Transcript(student.getId(), student.getFullName(), gpa, grades);
        return transcript;
    }
}

