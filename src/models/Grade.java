package models;

import models.enums.GradeLetter;
import models.enums.Semester;

/**
 * Grade entity
 * Demonstrates: Encapsulation, Validation, Enum usage
 * Purpose: Store and manage student grades for courses
 */
public class Grade extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private String studentId;
    private String courseId;
    private String courseCode;
    private String courseName;
    private double numericGrade;
    private GradeLetter letterGrade;
    private int credits;
    private Semester semester;
    private int year;
    private String feedback;

    public Grade() {
        super();
    }

    public Grade(String id) {
        super(id);
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getCourseId() { return courseId; }
    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public double getNumericGrade() { return numericGrade; }
    public GradeLetter getLetterGrade() { return letterGrade; }
    public int getCredits() { return credits; }
    public Semester getSemester() { return semester; }
    public int getYear() { return year; }
    public String getFeedback() { return feedback; }
    public boolean isPassing() { return letterGrade != null && letterGrade.isPassing(); }

    // Setters with validation
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty");
        }
        this.studentId = studentId.trim();
        touch();
    }

    public void setCourseId(String courseId) {
        if (courseId == null || courseId.trim().isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be empty");
        }
        this.courseId = courseId.trim();
        touch();
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
        touch();
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
        touch();
    }

    public void setNumericGrade(double numericGrade) {
        if (numericGrade < 0 || numericGrade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        this.numericGrade = numericGrade;
        this.letterGrade = GradeLetter.fromScore((int) numericGrade);
        touch();
    }

    public void setCredits(int credits) {
        if (credits < 0) throw new IllegalArgumentException("Credits cannot be negative");
        this.credits = credits;
        touch();
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
        touch();
    }

    public void setYear(int year) {
        if (year < 2000 || year > 2100) throw new IllegalArgumentException("Invalid year");
        this.year = year;
        touch();
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
        touch();
    }

    // Business methods
    public double getGradePoint() {
        return letterGrade != null ? letterGrade.getGradePoint() : 0.0;
    }

    public double getWeightedGradePoint() {
        return getGradePoint() * credits;
    }

    public String getGradeStatus() {
        return isPassing() ? "Passed" : "Failed";
    }

    @Override
    public boolean validate() {
        return studentId != null && !studentId.isEmpty()
                && courseId != null && !courseId.isEmpty()
                && numericGrade >= 0 && numericGrade <= 100
                && credits >= 0
                && semester != null
                && year >= 2000 && year <= 2100
                && letterGrade != null;
    }

    @Override
    public String toString() {
        return String.format("Grade{studentId='%s', course='%s', numeric=%.2f, letter=%s, credits=%d, semester=%s, year=%d, status=%s}",
                studentId, courseCode, numericGrade, letterGrade, credits, semester, year, getGradeStatus());
    }

    @Override
    public Grade clone() {
        return (Grade) super.clone();
    }
}
