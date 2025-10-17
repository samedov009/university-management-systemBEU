package models.enums;

/**
 * Course types in university system
 * Demonstrates: Enum with credits and requirements
 */
public enum CourseType {
    MAJOR("İxtisas fənni", true, 5, 7),
    ELECTIVE("Seçmə fənn", false, 3, 5),
    GENERAL("Ümumi fənn", true, 2, 4),
    LANGUAGE("Dil fənni", true, 3, 4),
    LAB("Laboratoriya", true, 1, 3),
    PRACTICE("Təcrübə", false, 2, 5),
    THESIS("Bitirme işi", true, 6, 10);

    private final String displayName;
    private final boolean mandatory;
    private final int minCredits;
    private final int maxCredits;

    CourseType(String displayName, boolean mandatory, int minCredits, int maxCredits) {
        this.displayName = displayName;
        this.mandatory = mandatory;
        this.minCredits = minCredits;
        this.maxCredits = maxCredits;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public int getMinCredits() {
        return minCredits;
    }

    public int getMaxCredits() {
        return maxCredits;
    }

    /**
     * Check if credit count is valid for this course type
     */
    public boolean isValidCredits(int credits) {
        return credits >= minCredits && credits <= maxCredits;
    }

    /**
     * Check if student can skip this course type
     */
    public boolean canSkip() {
        return !mandatory;
    }

    /**
     * Get recommended study hours per week
     */
    public int getRecommendedStudyHours() {
        return maxCredits * 3; // 3 hours per credit
    }

    /**
     * Get course type icon for UI
     */
    public String getIcon() {
        switch (this) {
            case MAJOR: return "📚";
            case ELECTIVE: return "🎯";
            case GENERAL: return "📖";
            case LANGUAGE: return "🗣️";
            case LAB: return "🔬";
            case PRACTICE: return "💼";
            case THESIS: return "🎓";
            default: return "📕";
        }
    }

    @Override
    public String toString() {
        return String.format("%s %s %s",
                getIcon(),
                displayName,
                mandatory ? "(məcburi)" : "(seçmə)");
    }
}