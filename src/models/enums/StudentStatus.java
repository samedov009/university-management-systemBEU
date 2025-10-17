package models.enums;

/**
 * Student enrollment status
 * Demonstrates: Enum with behavior (State pattern foundation)
 */
public enum StudentStatus {
    ACTIVE("Oxuyur", "Currently enrolled and attending", true),
    SUSPENDED("Dayandırılıb", "Temporarily suspended", false),
    GRADUATED("Məzun olub", "Successfully graduated", false),
    EXPELLED("İmtina edilib", "Expelled from university", false),
    ON_LEAVE("Akademik məzuniyyət", "On academic leave", false),
    TRANSFERRED("Transfer edilib", "Transferred to another institution", false);

    private final String displayName;
    private final String description;
    private final boolean canEnroll;

    StudentStatus(String displayName, String description, boolean canEnroll) {
        this.displayName = displayName;
        this.description = description;
        this.canEnroll = canEnroll;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public boolean canEnroll() {
        return canEnroll;
    }

    /**
     * Check if student can access services
     * Demonstrates: Business logic in enum
     */
    public boolean canAccessLibrary() {
        return this == ACTIVE || this == ON_LEAVE;
    }

    public boolean canTakeExams() {
        return this == ACTIVE;
    }

    public boolean canViewGrades() {
        return this != EXPELLED;
    }

    /**
     * Get status color for UI
     * Demonstrates: Enum-based UI logic
     */
    public String getStatusColor() {
        switch (this) {
            case ACTIVE: return "GREEN";
            case SUSPENDED: return "YELLOW";
            case EXPELLED: return "RED";
            case GRADUATED: return "BLUE";
            default: return "GRAY";
        }
    }

    @Override
    public String toString() {
        return displayName;
    }
}
