package managers;

import models.Course;

import java.time.LocalDateTime;
import java.util.*;

/**
 * StudyPlannerManager
 * Məqsəd: Tələbələrin dərs planlarını və tədris cədvəllərini idarə etmək
 * Demonstrates: Encapsulation, Aggregation
 */
public class StudyPlannerManager {

    // Singleton instance
    private static StudyPlannerManager instance;

    // StudentId -> List of Courses
    private Map<String, List<Course>> studentPlans;

    // Private constructor - Singleton üçün
    private StudyPlannerManager() {
        studentPlans = new HashMap<>();
    }

    /**
     * Singleton instance almaq
     */
    public static synchronized StudyPlannerManager getInstance() {
        if (instance == null) {
            instance = new StudyPlannerManager();
        }
        return instance;
    }

    /**
     * Tələbəyə dərs planı əlavə etmək
     */
    public void addCourseToPlan(String studentId, Course course) {
        studentPlans.computeIfAbsent(studentId, k -> new ArrayList<>());
        List<Course> plan = studentPlans.get(studentId);
        if (!plan.contains(course)) {
            plan.add(course);
        }
    }

    /**
     * Tələbənin dərs planından kurs silmək
     */
    public boolean removeCourseFromPlan(String studentId, Course course) {
        List<Course> plan = studentPlans.get(studentId);
        if (plan != null) {
            return plan.remove(course);
        }
        return false;
    }

    /**
     * Tələbənin dərs planını almaq
     */
    public List<Course> getPlan(String studentId) {
        List<Course> plan = studentPlans.get(studentId);
        if (plan == null) return Collections.emptyList();
        return new ArrayList<>(plan); // Kopya qaytarırıq
    }

    /**
     * Tələbənin planında kurs var mı yoxlamaq
     */
    public boolean hasCourse(String studentId, Course course) {
        List<Course> plan = studentPlans.get(studentId);
        return plan != null && plan.contains(course);
    }

    /**
     * Tələbə üçün bütün planları silmək
     */
    public void clearPlan(String studentId) {
        studentPlans.remove(studentId);
    }

    /**
     * Bütün tələbələrin planlarını almaq
     */
    public Map<String, List<Course>> getAllPlans() {
        Map<String, List<Course>> copy = new HashMap<>();
        for (Map.Entry<String, List<Course>> entry : studentPlans.entrySet()) {
            copy.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        return copy;
    }
}

