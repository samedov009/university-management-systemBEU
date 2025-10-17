package managers;

import models.Grade;
import java.util.List;

/**
 * GPACalculator - tələbələrin GPA-sını müxtəlif metodlarla hesablayır
 * Demonstrates: Strategy Pattern
 */
public class GPACalculator {

    // Strategy interfeysi
    public interface GpaStrategy {
        double calculateGpa(List<Grade> grades);
    }

    private GpaStrategy strategy;

    public GPACalculator(GpaStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Strategiyanı dəyiş
     */
    public void setStrategy(GpaStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * GPA hesabla
     */
    public double calculate(List<Grade> grades) {
        if (strategy == null) {
            throw new IllegalStateException("GPA hesablaması üçün strategiya təyin edilməyib");
        }
        return strategy.calculateGpa(grades);
    }

    /**
     * Klassik GPA - bütün kreditlər üzrə ağırlıqlı ortalama
     */
    public static class WeightedAverageStrategy implements GpaStrategy {
        @Override
        public double calculateGpa(List<Grade> grades) {
            if (grades.isEmpty()) return 0.0;
            double totalPoints = 0;
            int totalCredits = 0;
            for (Grade g : grades) {
                totalPoints += g.getWeightedGradePoint();
                totalCredits += g.getCredits();
            }
            return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
        }
    }

    /**
     * Sadə ortalama GPA - kreditlər nəzərə alınmadan
     */
    public static class SimpleAverageStrategy implements GpaStrategy {
        @Override
        public double calculateGpa(List<Grade> grades) {
            if (grades.isEmpty()) return 0.0;
            double sum = 0;
            for (Grade g : grades) {
                sum += g.getGradePoint();
            }
            return sum / grades.size();
        }
    }
}
