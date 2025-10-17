package models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Attendance obyekti
 * Demonstrates: Encapsulation, Validation, Cloneable
 * Məqsəd: Tələbə iştirakını idarə etmək
 */
public class Attendance extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String studentId;     // Tələbənin ID-si
    private String courseId;      // Dərsin ID-si
    private LocalDate date;       // Tarix
    private boolean isPresent;    // Tələbə dərsdə olubmu

    public Attendance(String studentId, String courseId, LocalDate date, boolean isPresent) {
        super(UUID.randomUUID().toString());
        setStudentId(studentId);
        setCourseId(courseId);
        setDate(date);
        this.isPresent = isPresent;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getCourseId() { return courseId; }
    public LocalDate getDate() { return date; }
    public boolean isPresent() { return isPresent; }

    // Setters with validation
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Tələbə ID-si boş ola bilməz");
        }
        this.studentId = studentId.trim();
        touch();
    }

    public void setCourseId(String courseId) {
        if (courseId == null || courseId.trim().isEmpty()) {
            throw new IllegalArgumentException("Dərs ID-si boş ola bilməz");
        }
        this.courseId = courseId.trim();
        touch();
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Tarix boş ola bilməz");
        }
        this.date = date;
        touch();
    }

    public void markPresent() {
        this.isPresent = true;
        touch();
    }

    public void markAbsent() {
        this.isPresent = false;
        touch();
    }

    @Override
    public String toString() {
        return String.format("Attendance{id='%s', studentId='%s', courseId='%s', date=%s, present=%s}",
                getId(), studentId, courseId, date, isPresent);
    }

    @Override
    public Attendance clone() {
        Attendance cloned = (Attendance) super.clone();
        return cloned;
    }

    @Override
    public boolean validate() {
        return studentId != null && !studentId.isEmpty()
                && courseId != null && !courseId.isEmpty()
                && date != null;
    }

}
