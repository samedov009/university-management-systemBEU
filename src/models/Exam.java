package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Exam obyekti
 * Demonstrates: Encapsulation, Validation, Cloneable
 * Məqsəd: İmtahanları və onların nəticələrini idarə etmək
 */
public class Exam extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String courseId;          // Dərs ID-si
    private String examName;          // İmtahan adı
    private LocalDateTime examDate;   // İmtahan tarixi
    private double maxScore;          // Maksimum bal
    private double obtainedScore;     // Alınan bal

    public Exam(String courseId, String examName, LocalDateTime examDate, double maxScore) {
        super(UUID.randomUUID().toString());
        setCourseId(courseId);
        setExamName(examName);
        setExamDate(examDate);
        setMaxScore(maxScore);
        this.obtainedScore = 0.0;
    }

    // Getters
    public String getCourseId() { return courseId; }
    public String getExamName() { return examName; }
    public LocalDateTime getExamDate() { return examDate; }
    public double getMaxScore() { return maxScore; }
    public double getObtainedScore() { return obtainedScore; }

    // Setters with validation
    public void setCourseId(String courseId) {
        if (courseId == null || courseId.trim().isEmpty()) {
            throw new IllegalArgumentException("Dərs ID-si boş ola bilməz");
        }
        this.courseId = courseId.trim();
        touch();
    }

    public void setExamName(String examName) {
        if (examName == null || examName.trim().isEmpty()) {
            throw new IllegalArgumentException("İmtahan adı boş ola bilməz");
        }
        this.examName = examName.trim();
        touch();
    }

    public void setExamDate(LocalDateTime examDate) {
        if (examDate == null) {
            throw new IllegalArgumentException("İmtahan tarixi boş ola bilməz");
        }
        this.examDate = examDate;
        touch();
    }

    public void setMaxScore(double maxScore) {
        if (maxScore <= 0.0) {
            throw new IllegalArgumentException("Maksimum bal 0-dan böyük olmalıdır");
        }
        this.maxScore = maxScore;
        touch();
    }

    public void setObtainedScore(double obtainedScore) {
        if (obtainedScore < 0.0 || obtainedScore > maxScore) {
            throw new IllegalArgumentException("Alınan bal 0-dan çox və maksimum baldan az olmalıdır");
        }
        this.obtainedScore = obtainedScore;
        touch();
    }

    // Business logic
    public double getPercentage() {
        return (obtainedScore * 100.0) / maxScore;
    }

    @Override
    public String toString() {
        return String.format("Exam{id='%s', courseId='%s', name='%s', date=%s, score=%.2f/%.2f, pct=%.2f%%}",
                getId(), courseId, examName, examDate, obtainedScore, maxScore, getPercentage());
    }

    @Override
    public Exam clone() {
        return (Exam) super.clone();
    }

    @Override
    public boolean validate() {
        return courseId != null && !courseId.isEmpty()
                && examName != null && !examName.isEmpty()
                && examDate != null
                && maxScore > 0.0
                && obtainedScore >= 0.0 && obtainedScore <= maxScore;
    }
}

