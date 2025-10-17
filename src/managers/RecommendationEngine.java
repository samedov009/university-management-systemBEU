package managers;

import models.Course;
import models.Grade;

import java.util.*;
import java.util.stream.Collectors;

/**
 * RecommendationEngine
 * Məqsəd: Tələbələr üçün kurs və resurs tövsiyələri yaratmaq
 * Demonstrates: Collections, Stream API, Simple Recommendation Logic
 */
public class RecommendationEngine {

    /**
     * Tələbəyə tövsiyə ediləcək kursları seçir
     * @param studentId - tələbə ID-si
     * @param allCourses - bütün kurslar
     * @param studentGrades - tələbənin qiymətləri
     * @return tövsiyə olunan kurslar
     */
    public List<Course> recommendCourses(String studentId, List<Course> allCourses, List<Grade> studentGrades) {
        Set<String> completedCourses = studentGrades.stream()
                .filter(Grade::isPassing)
                .map(Grade::getCourseCode)
                .collect(Collectors.toSet());

        // Tövsiyə: prerequisites-ı keçilməmiş kursları göstərmə
        return allCourses.stream()
                .filter(c -> !completedCourses.contains(c.getCourseCode()))
                .filter(c -> c.getPrerequisites().stream().allMatch(completedCourses::contains))
                .sorted(Comparator.comparingInt(Course::getCredits).reversed()) // daha çox kreditli kurslar üst sırada
                .collect(Collectors.toList());
    }

    /**
     * Tələbəyə təkmilləşdirmə tövsiyəsi
     * @param studentGrades - tələbənin qiymətləri
     * @return kurs kodları və tövsiyə mesajı
     */
    public Map<String, String> recommendImprovement(List<Grade> studentGrades) {
        Map<String, String> recommendations = new HashMap<>();

        for (Grade grade : studentGrades) {
            if (!grade.isPassing()) {
                recommendations.put(grade.getCourseCode(),
                        "Bu kursda performansınızı artırmaq üçün əlavə təkrar edin və resurslardan istifadə edin.");
            } else if (grade.getNumericGrade() < 70) {
                recommendations.put(grade.getCourseCode(),
                        "Kurs nəticəniz orta səviyyədədir. Daha yaxşı nəticə üçün dərs materiallarını təkrar edin.");
            }
        }

        return recommendations;
    }

    /**
     * Kursları oxşarlığa görə tövsiyə edir (simulyasiya)
     * @param currentCourse - hazırkı kurs
     * @param allCourses - bütün kurslar
     * @return oxşar kurslar
     */
    public List<Course> recommendSimilarCourses(Course currentCourse, List<Course> allCourses) {
        return allCourses.stream()
                .filter(c -> !c.getCourseCode().equals(currentCourse.getCourseCode()))
                .filter(c -> c.getDepartment().equalsIgnoreCase(currentCourse.getDepartment()))
                .sorted(Comparator.comparingInt(Course::getCredits).reversed())
                .collect(Collectors.toList());
    }
}
