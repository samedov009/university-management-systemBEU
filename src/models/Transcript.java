package models;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Transcript entity
 * Demonstrates: Collections, Stream API, Data aggregation
 * Purpose: Store complete academic record of a student
 */
public class Transcript extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private String studentId;
    private String studentName;
    private String major;
    private List<Grade> grades;
    private double cumulativeGPA;
    private int totalCredits;
    private int completedCredits;
    private String academicStanding;
    private int currentSemester;

    public Transcript() {
        super();
        this.grades = new ArrayList<>();
        this.cumulativeGPA = 0.0;
        this.totalCredits = 0;
        this.completedCredits = 0;
    }

    public Transcript(String studentId) {
        super();
        this.studentId = studentId;
        this.grades = new ArrayList<>();
        this.cumulativeGPA = 0.0;
        this.totalCredits = 0;
        this.completedCredits = 0;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getMajor() { return major; }
    public List<Grade> getGrades() { return new ArrayList<>(grades); }
    public double getCumulativeGPA() { return cumulativeGPA; }
    public int getTotalCredits() { return totalCredits; }
    public int getCompletedCredits() { return completedCredits; }
    public String getAcademicStanding() { return academicStanding; }
    public int getCurrentSemester() { return currentSemester; }

    // Setters
    public void setStudentId(String studentId) {
        this.studentId = studentId;
        touch();
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
        touch();
    }

    public void setMajor(String major) {
        this.major = major;
        touch();
    }

    public void setGrades(List<Grade> grades) {
        this.grades = new ArrayList<>(grades);
        recalculateGPA();
        touch();
    }

    public void setCumulativeGPA(double cumulativeGPA) {
        this.cumulativeGPA = cumulativeGPA;
        touch();
    }

    public void setTotalCredits(int totalCredits) {
        this.totalCredits = totalCredits;
        touch();
    }

    public void setCompletedCredits(int completedCredits) {
        this.completedCredits = completedCredits;
        touch();
    }

    public void setAcademicStanding(String academicStanding) {
        this.academicStanding = academicStanding;
        touch();
    }

    public void setCurrentSemester(int currentSemester) {
        this.currentSemester = currentSemester;
        touch();
    }

    // Business methods
    public void addGrade(Grade grade) {
        if (grade == null) {
            throw new IllegalArgumentException("Grade cannot be null");
        }
        grades.add(grade);
        recalculateGPA();
        touch();
    }

    public void removeGrade(String gradeId) {
        grades.removeIf(g -> g.getId().equals(gradeId));
        recalculateGPA();
        touch();
    }

    public void recalculateGPA() {
        if (grades.isEmpty()) {
            this.cumulativeGPA = 0.0;
            this.completedCredits = 0;
            this.totalCredits = 0;
            updateAcademicStanding();
            return;
        }

        double totalWeightedPoints = grades.stream()
                .mapToDouble(Grade::getWeightedGradePoint)
                .sum();

        int totalCreds = grades.stream()
                .mapToInt(Grade::getCredits)
                .sum();

        this.totalCredits = totalCreds;
        this.completedCredits = grades.stream()
                .filter(Grade::isPassing)
                .mapToInt(Grade::getCredits)
                .sum();

        this.cumulativeGPA = totalCreds > 0 ? totalWeightedPoints / totalCreds : 0.0;
        updateAcademicStanding();
        touch();
    }

    private void updateAcademicStanding() {
        if (cumulativeGPA >= 3.5) {
            academicStanding = "Dean's List";
        } else if (cumulativeGPA >= 3.0) {
            academicStanding = "Good Standing";
        } else if (cumulativeGPA >= 2.0) {
            academicStanding = "Satisfactory";
        } else if (cumulativeGPA >= 1.5) {
            academicStanding = "Academic Warning";
        } else {
            academicStanding = "Academic Probation";
        }
    }

    public List<Grade> getGradesBySemester(int semester, int year) {
        return grades.stream()
                .filter(g -> g.getSemester().ordinal() + 1 == semester && g.getYear() == year)
                .collect(Collectors.toList());
    }

    public List<Grade> getPassingGrades() {
        return grades.stream()
                .filter(Grade::isPassing)
                .collect(Collectors.toList());
    }

    public List<Grade> getFailingGrades() {
        return grades.stream()
                .filter(g -> !g.isPassing())
                .collect(Collectors.toList());
    }

    public double getSemesterGPA(int semester, int year) {
        List<Grade> semesterGrades = getGradesBySemester(semester, year);

        if (semesterGrades.isEmpty()) {
            return 0.0;
        }

        double totalWeighted = semesterGrades.stream()
                .mapToDouble(Grade::getWeightedGradePoint)
                .sum();

        int totalCreds = semesterGrades.stream()
                .mapToInt(Grade::getCredits)
                .sum();

        return totalCreds > 0 ? totalWeighted / totalCreds : 0.0;
    }

    public int getRemainingCredits(int requiredCredits) {
        return Math.max(0, requiredCredits - completedCredits);
    }

    public boolean isGraduationEligible(int requiredCredits, double minGPA) {
        return completedCredits >= requiredCredits && cumulativeGPA >= minGPA;
    }

    @Override
    public boolean validate() {
        return studentId != null && !studentId.trim().isEmpty() &&
                cumulativeGPA >= 0.0 && cumulativeGPA <= 4.0 &&
                totalCredits >= 0 &&
                completedCredits >= 0 &&
                completedCredits <= totalCredits;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript{");
        sb.append("studentId='").append(studentId).append('\'');
        sb.append(", name='").append(studentName).append('\'');
        sb.append(", major='").append(major).append('\'');
        sb.append(", GPA=").append(String.format("%.2f", cumulativeGPA));
        sb.append(", credits=").append(completedCredits).append("/").append(totalCredits);
        sb.append(", standing='").append(academicStanding).append('\'');
        sb.append(", courses=").append(grades.size());
        sb.append('}');
        return sb.toString();
    }

    @Override
    public Transcript clone() {
        Transcript cloned = (Transcript) super.clone();
        cloned.grades = new ArrayList<>(this.grades);
        return cloned;
    }
}
