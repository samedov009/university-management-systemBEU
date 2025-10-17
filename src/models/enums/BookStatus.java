package models.enums;

/**
 * Library book status
 * Demonstrates: Enum for state management
 */
public enum BookStatus {
    AVAILABLE("Mövcuddur", true, 0),
    BORROWED("Götürülüb", false, 14),
    RESERVED("Rezerv edilib", false, 3),
    MAINTENANCE("Təmirdə", false, 0),
    LOST("İtirilmiş", false, 0),
    DAMAGED("Zədələnmiş", false, 0);

    private final String displayName;
    private final boolean canBorrow;
    private final int maxDays;

    BookStatus(String displayName, boolean canBorrow, int maxDays) {
        this.displayName = displayName;
        this.canBorrow = canBorrow;
        this.maxDays = maxDays;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean canBorrow() {
        return canBorrow;
    }

    public int getMaxDays() {
        return maxDays;
    }

    /**
     * Calculate fine for overdue
     * Demonstrates: Business logic with enum
     */
    public double calculateFine(int daysOverdue) {
        if (this != BORROWED || daysOverdue <= 0) {
            return 0.0;
        }
        return daysOverdue * 0.5; // 0.5 AZN per day
    }

    /**
     * Get next possible status
     */
    public BookStatus getNextStatus() {
        switch (this) {
            case AVAILABLE: return BORROWED;
            case BORROWED: return AVAILABLE;
            case RESERVED: return BORROWED;
            case MAINTENANCE: return AVAILABLE;
            default: return this;
        }
    }

    @Override
    public String toString() {
        return displayName;
    }
}
