package managers;

import models.Grade;
import java.util.*;
import java.util.stream.Collectors;

/**
 * PeerComparisonManager
 * Məqsəd: Tələbələrin həmkarları ilə performansını müqayisə etmək
 * Demonstrates: Collections, Sorting, Stream API
 */
public class PeerComparisonManager {

    /**
     * GPA-ları əsas götürərək tələbələri sıralayır
     * @param grades - tələbələrin qiymətləri
     * @return tələbə ID-lərinə görə sıralanmış map
     */
    public Map<String, Double> rankStudentsByGpa(List<Grade> grades) {
        Map<String, List<Grade>> studentGrades = grades.stream()
                .collect(Collectors.groupingBy(Grade::getStudentId));

        Map<String, Double> gpaMap = new HashMap<>();
        for (Map.Entry<String, List<Grade>> entry : studentGrades.entrySet()) {
            double totalPoints = 0;
            int totalCredits = 0;
            for (Grade g : entry.getValue()) {
                totalPoints += g.getWeightedGradePoint();
                totalCredits += g.getCredits();
            }
            double gpa = totalCredits > 0 ? totalPoints / totalCredits : 0.0;
            gpaMap.put(entry.getKey(), gpa);
        }

        // GPA üzrə azalan sıralama
        return gpaMap.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    /**
     * Müəyyən tələbənin həmkarları ilə nisbətini hesablayır
     * @param studentId - tələbə ID-si
     * @param grades - bütün tələbələrin qiymətləri
     * @return tələbənin GPA nisbəti 0-100
     */
    public double compareWithPeers(String studentId, List<Grade> grades) {
        Map<String, Double> rankedGpas = rankStudentsByGpa(grades);
        if (!rankedGpas.containsKey(studentId)) return 0.0;

        double studentGpa = rankedGpas.get(studentId);

        // Həmkarların GPA-larının ortalaması
        double peersAverage = rankedGpas.entrySet().stream()
                .filter(e -> !e.getKey().equals(studentId))
                .mapToDouble(Map.Entry::getValue)
                .average()
                .orElse(0.0);

        return studentGpa - peersAverage; // Pozitiv: tələbə həmkarlardan yaxşıdır, mənfi: pisdir
    }

    /**
     * Tələbələri performans qruplarına ayırır
     * @param grades - qiymətlər
     * @return qrup adı -> tələbə ID-ləri
     */
    public Map<String, List<String>> groupStudentsByPerformance(List<Grade> grades) {
        Map<String, Double> rankedGpas = rankStudentsByGpa(grades);

        Map<String, List<String>> groups = new HashMap<>();
        groups.put("Excellent", new ArrayList<>());
        groups.put("Good", new ArrayList<>());
        groups.put("Average", new ArrayList<>());
        groups.put("Below Average", new ArrayList<>());

        for (Map.Entry<String, Double> entry : rankedGpas.entrySet()) {
            double gpa = entry.getValue();
            if (gpa >= 3.5) groups.get("Excellent").add(entry.getKey());
            else if (gpa >= 3.0) groups.get("Good").add(entry.getKey());
            else if (gpa >= 2.0) groups.get("Average").add(entry.getKey());
            else groups.get("Below Average").add(entry.getKey());
        }

        return groups;
    }
}
