package models.enums;

/**
 * Attendance status for class sessions
 * Demonstrates: Enum with penalty calculation
 */
public enum AttendanceStatus {
    PRESENT("İştirak edib", "✅", 0, true),
    ABSENT("Qayıb", "❌", 1, false),
    LATE("Gecikmə", "⏰", 0.5, true),
    EXCUSED("Üzrlü qayıb", "📝", 0, true),
    SICK("Xəstəlik", "🏥", 0, true),
    OFFICIAL("Rəsmi tapşırıq", "📋", 0, true);

    private final String displayName;
    private final String icon;
    private final double penaltyPoints;
    private final boolean countsAsAttended;

    AttendanceStatus(String displayName, String icon, double penaltyPoints, boolean countsAsAttended) {
        this.displayName = displayName;
        this.icon = icon;
        this.penaltyPoints = penaltyPoints;
        this.countsAsAttended = countsAsAttended;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getIcon() {
        return icon;
    }

    public double getPenaltyPoints() {
        return penaltyPoints;
    }

    public boolean countsAsAttended() {
        return countsAsAttended;
    }

    /**
     * Check if this status is considered negative
     */
    public boolean isNegative() {
        return this == ABSENT || this == LATE;
    }

    /**
     * Check if documentation is required
     */
    public boolean requiresDocumentation() {
        return this == EXCUSED || this == SICK || this == OFFICIAL;
    }

    /**
     * Get color code for UI
     */
    public String getColorCode() {
        switch (this) {
            case PRESENT: return "#00FF00"; // Green
            case ABSENT: return "#FF0000";  // Red
            case LATE: return "#FFA500";    // Orange
            case EXCUSED: return "#FFFF00"; // Yellow
            case SICK: return "#00FFFF";    // Cyan
            case OFFICIAL: return "#0000FF"; // Blue
            default: return "#808080";       // Gray
        }
    }

    /**
     * Calculate grade deduction based on penalty points
     * Demonstrates: Business logic in enum
     */
    public double calculateGradeDeduction(int count) {
        return penaltyPoints * count * 2; // 2 points per absence
    }

    /**
     * Check if student is at risk (too many absences)
     */
    public static boolean isAtRisk(int absentCount, int totalClasses) {
        double attendanceRate = 1.0 - ((double) absentCount / totalClasses);
        return attendanceRate < 0.75; // 75% minimum attendance required
    }

    @Override
    public String toString() {
        return icon + " " + displayName;
    }
}
