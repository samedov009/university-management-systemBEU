package managers;

import models.Course;
import models.enums.CourseType;
import java.util.*;

/**
 * CourseManager
 * Demonstrates: CRUD operations, Filtering by type
 * Məqsəd: Dərslərin idarəsi (əlavə et, sil, tap, yenilə)
 */
public class CourseManager {

    private final Map<String, Course> courses;

    public CourseManager() {
        this.courses = new HashMap<>();
    }

    // Dərs əlavə etmək
    public void addCourse(Course course) {
        if (course == null || !course.validate()) {
            throw new IllegalArgumentException("Yanlış kurs məlumatı");
        }
        courses.put(course.getId(), course);
    }

    // Dərs tapmaq
    public Course findCourseById(String courseId) {
        return courses.get(courseId);
    }

    // Dərs silmək
    public boolean removeCourse(String courseId) {
        return courses.remove(courseId) != null;
    }

    // Dərs yeniləmək
    public void updateCourse(Course course) {
        if (course == null || !course.validate()) {
            throw new IllegalArgumentException("Yanlış kurs məlumatı");
        }
        courses.put(course.getId(), course);
    }

    // Course type-a görə filter
    public List<Course> getCoursesByType(CourseType type) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses.values()) {
            if (c.getCourseType() == type) {
                result.add(c);
            }
        }
        return result;
    }

    // Bütün dərsləri almaq
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }

    @Override
    public String toString() {
        return "CourseManager{" +
                "totalCourses=" + courses.size() +
                '}';
    }
}

