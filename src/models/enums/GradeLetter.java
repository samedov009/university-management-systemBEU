package models.enums;

/**
 * Letter grades with point ranges
 * Demonstrates: Enum with range checking, conversion logic
 */
public enum GradeLetter {
    A(91, 100, 4.0, "Əla"),
    B(81, 90, 3.0, "Yaxşı"),
    C(71, 80, 2.0, "Kafi"),
    D(61, 70, 1.0, "Qeyri-kafi"),
    E(51, 60, 0.5, "Zəif"),
    F(0, 50, 0.0, "Qeyri-qənaətbəxş");

    private final int minScore;
    private final int maxScore;
    private final double gradePoint;
    private final String description;

    GradeLetter(int minScore, int maxScore, double gradePoint, String description) {
        this.minScore = minScore;
        this.maxScore = maxScore;
        this.gradePoint = gradePoint;
        this.description = description;
    }

    public int getMinScore() {
        return minScore;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public double getGradePoint() {
        return gradePoint;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Convert numeric score to letter grade
     * Demonstrates: Static factory method in enum
     */
    public static GradeLetter fromScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }

        for (GradeLetter grade : values()) {
            if (score >= grade.minScore && score <= grade.maxScore) {
                return grade;
            }
        }
        return F; // Fallback
    }

    /**
     * Check if grade is passing
     */
    public boolean isPassing() {
        return this != E && this != F;
    }

    /**
     * Check if grade is excellent
     */
    public boolean isExcellent() {
        return this == A || this == B;
    }

    /**
     * Get color representation for UI
     */
    public String getColor() {
        switch (this) {
            case A: return "GREEN";
            case B: return "LIGHT_GREEN";
            case C: return "YELLOW";
            case D: return "ORANGE";
            case E: return "RED";
            case F: return "DARK_RED";
            default: return "GRAY";
        }
    }

    /**
     * Calculate weighted grade point
     * Demonstrates: Calculation with enum values
     */
    public double getWeightedPoint(int credits) {
        return gradePoint * credits;
    }

    @Override
    public String toString() {
        return String.format("%s (%d-%d) - %.1f - %s",
                name(), minScore, maxScore, gradePoint, description);
    }
}