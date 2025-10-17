package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * GPAStatistics obyekti
 * Demonstrates: Encapsulation, Aggregation
 * Məqsəd: Tələbələrin GPA statistikalarını saxlamaq və hesablamaq
 */
public class GPAStatistics extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private List<Double> gpas; // Tələbələrin GPA-ları
    private double average;
    private double maxGpa;
    private double minGpa;

    public GPAStatistics() {
        super("gpa_stats");
        this.gpas = new ArrayList<>();
        this.average = 0.0;
        this.maxGpa = 0.0;
        this.minGpa = 0.0;
    }

    // GPA əlavə etmək
    public void addGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA 0.0 - 4.0 intervalında olmalıdır");
        }
        gpas.add(gpa);
        recalculate();
        touch();
    }

    // Hesablamaları yeniləmək
    private void recalculate() {
        if (gpas.isEmpty()) {
            average = 0.0;
            maxGpa = 0.0;
            minGpa = 0.0;
            return;
        }

        double sum = 0.0;
        maxGpa = gpas.get(0);
        minGpa = gpas.get(0);

        for (double gpa : gpas) {
            sum += gpa;
            if (gpa > maxGpa) maxGpa = gpa;
            if (gpa < minGpa) minGpa = gpa;
        }

        average = sum / gpas.size();
    }

    // Getters
    public List<Double> getGpas() {
        return new ArrayList<>(gpas);
    }

    public double getAverage() { return average; }
    public double getMaxGpa() { return maxGpa; }
    public double getMinGpa() { return minGpa; }

    @Override
    public String toString() {
        return String.format("GPAStatistics{average=%.2f, max=%.2f, min=%.2f, total=%d}",
                average, maxGpa, minGpa, gpas.size());
    }

    @Override
    public GPAStatistics clone() {
        GPAStatistics cloned = (GPAStatistics) super.clone();
        cloned.gpas = new ArrayList<>(this.gpas);
        return cloned;
    }

    @Override
    public boolean validate() {
        return gpas != null;
    }
}
