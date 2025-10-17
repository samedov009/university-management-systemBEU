package managers;

import models.Grade;
import models.enums.Semester;

import java.util.*;

/**
 * GradeManager
 * Məqsəd: Tələbələrin qiymətlərini idarə etmək
 * Demonstrates: Collection idarəsi, CRUD əməliyyatları, Filter və Statistik metodlar
 */
public class GradeManager {
    private final Map<String, Grade> grades; // gradeId -> Grade

    public GradeManager() {
        this.grades = new HashMap<>();
    }

    // CRUD Əməliyyatları

    /**
     * Yeni qiymət əlavə etmək
     */
    public boolean addGrade(Grade grade) {
        if (grade == null || !grade.validate()) return false;
        grades.put(grade.getId(), grade);
        return true;
    }

    /**
     * Qiyməti ID-yə görə silmək
     */
    public boolean removeGrade(String gradeId) {
        return grades.remove(gradeId) != null;
    }

    /**
     * Qiyməti ID-yə görə tapmaq
     */
    public Grade findGradeById(String gradeId) {
        return grades.get(gradeId);
    }

    /**
     * Bütün qiymətləri almaq
     */
    public List<Grade> getAllGrades() {
        return new ArrayList<>(grades.values());
    }

    // Filter Metodları

    /**
     * Müəyyən tələbənin qiymətlərini almaq
     */
    public List<Grade> getGradesByStudent(String studentId) {
        List<Grade> result = new ArrayList<>();
        for (Grade g : grades.values()) {
            if (g.getStudentId().equals(studentId)) result.add(g);
        }
        return result;
    }

    /**
     * Müəyyən dərsin qiymətlərini almaq
     */
    public List<Grade> getGradesByCourse(String courseId) {
        List<Grade> result = new ArrayList<>();
        for (Grade g : grades.values()) {
            if (g.getCourseId().equals(courseId)) result.add(g);
        }
        return result;
    }

    /**
     * Tələbənin müəyyən semestrdəki qiymətlərini almaq
     */
    public List<Grade> getGradesByStudentAndSemester(String studentId, Semester semester) {
        List<Grade> result = new ArrayList<>();
        for (Grade g : grades.values()) {
            if (g.getStudentId().equals(studentId) && g.getSemester() == semester) {
                result.add(g);
            }
        }
        return result;
    }

    // Statistik Metodlar

    /**
     * Tələbənin müəyyən semestrdə GPA-sını hesablamaq
     */
    public double calculateGPA(String studentId, Semester semester) {
        List<Grade> semesterGrades = getGradesByStudentAndSemester(studentId, semester);
        double totalWeightedPoints = 0;
        int totalCredits = 0;
        for (Grade g : semesterGrades) {
            totalWeightedPoints += g.getWeightedGradePoint();
            totalCredits += g.getCredits();
        }
        return totalCredits > 0 ? totalWeightedPoints / totalCredits : 0.0;
    }

    /**
     * Müəyyən dərsin orta qiymətini almaq
     */
    public double getAverageGradeForCourse(String courseId) {
        List<Grade> courseGrades = getGradesByCourse(courseId);
        if (courseGrades.isEmpty()) return 0.0;
        double sum = 0;
        for (Grade g : courseGrades) sum += g.getNumericGrade();
        return sum / courseGrades.size();
    }

    /**
     * Müəyyən dərsin ən yüksək qiymətini tapmaq
     */
    public Grade getHighestGrade(String courseId) {
        return getGradesByCourse(courseId).stream()
                .max(Comparator.comparingDouble(Grade::getNumericGrade))
                .orElse(null);
    }

    /**
     * Müəyyən dərsin ən aşağı qiymətini tapmaq
     */
    public Grade getLowestGrade(String courseId) {
        return getGradesByCourse(courseId).stream()
                .min(Comparator.comparingDouble(Grade::getNumericGrade))
                .orElse(null);
    }

    /**
     * Tələbənin keçən qiymətlərini saymaq
     */
    public long countPassingGrades(String studentId) {
        return getGradesByStudent(studentId).stream().filter(Grade::isPassing).count();
    }

    /**
     * Tələbənin keçə bilmədiyi qiymətləri saymaq
     */
    public long countFailingGrades(String studentId) {
        return getGradesByStudent(studentId).stream().filter(g -> !g.isPassing()).count();
    }
}
