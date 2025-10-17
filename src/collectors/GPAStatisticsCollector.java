package collectors;

import models.Grade;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * GPAStatisticsCollector
 * Məqsəd: List<Grade> üzərində statistik məlumat toplamaq
 * Demonstrates: Custom Collector + Stream API
 */
public class GPAStatisticsCollector {

    /**
     * GPA üçün custom summary
     * @param grades List of grades
     * @return DoubleSummaryStatistics: count, sum, min, max, average
     */
    public static DoubleSummaryStatistics collectStatistics(List<Grade> grades) {
        return grades.stream()
                .collect(Collectors.summarizingDouble(Grade::getWeightedGradePoint));
    }

    /**
     * GPA-nın orta qiymətini hesablamaq
     */
    public static double calculateAverageGPA(List<Grade> grades) {
        DoubleSummaryStatistics stats = collectStatistics(grades);
        return stats.getCount() > 0 ? stats.getAverage() : 0.0;
    }

    /**
     * GPA-nın maksimum və minimum dəyərləri
     */
    public static double getMaxGPA(List<Grade> grades) {
        DoubleSummaryStatistics stats = collectStatistics(grades);
        return stats.getMax();
    }

    public static double getMinGPA(List<Grade> grades) {
        DoubleSummaryStatistics stats = collectStatistics(grades);
        return stats.getMin();
    }
}

