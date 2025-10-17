package models.enums;

import java.time.LocalDate;
import java.time.Month;

/**
 * Academic semester enumeration
 * Demonstrates: Enum with date ranges and business logic
 */
public enum Semester {
    FALL(1, "Payız", Month.SEPTEMBER, Month.JANUARY, 30),
    SPRING(2, "Yaz", Month.FEBRUARY, Month.JUNE, 30),
    SUMMER(3, "Yay", Month.JULY, Month.AUGUST, 15);

    private final int code;
    private final String displayName;
    private final Month startMonth;
    private final Month endMonth;
    private final int minCredits;

    Semester(int code, String displayName, Month startMonth, Month endMonth, int minCredits) {
        this.code = code;
        this.displayName = displayName;
        this.startMonth = startMonth;
        this.endMonth = endMonth;
        this.minCredits = minCredits;
    }

    public int getCode() {
        return code;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Month getStartMonth() {
        return startMonth;
    }

    public Month getEndMonth() {
        return endMonth;
    }

    public int getMinCredits() {
        return minCredits;
    }

    /**
     * Get current semester based on current date
     * Demonstrates: Date/Time API usage with enum
     */
    public static Semester getCurrentSemester() {
        Month currentMonth = LocalDate.now().getMonth();

        if (currentMonth.getValue() >= Month.SEPTEMBER.getValue() ||
                currentMonth.getValue() <= Month.JANUARY.getValue()) {
            return FALL;
        } else if (currentMonth.getValue() >= Month.FEBRUARY.getValue() &&
                currentMonth.getValue() <= Month.JUNE.getValue()) {
            return SPRING;
        } else {
            return SUMMER;
        }
    }

    /**
     * Get semester by code
     */
    public static Semester fromCode(int code) {
        for (Semester semester : values()) {
            if (semester.code == code) {
                return semester;
            }
        }
        throw new IllegalArgumentException("Invalid semester code: " + code);
    }

    /**
     * Get semester duration in months
     */
    public int getDurationInMonths() {
        return this == SUMMER ? 2 : 5;
    }

    /**
     * Check if given month is in this semester
     */
    public boolean containsMonth(Month month) {
        int monthValue = month.getValue();
        int startValue = startMonth.getValue();
        int endValue = endMonth.getValue();

        if (this == FALL) {
            // Special case: September to January (crosses year boundary)
            return monthValue >= startValue || monthValue <= endValue;
        }

        return monthValue >= startValue && monthValue <= endValue;
    }

    /**
     * Get next semester
     */
    public Semester getNext() {
        switch (this) {
            case FALL: return SPRING;
            case SPRING: return SUMMER;
            case SUMMER: return FALL;
            default: return FALL;
        }
    }

    /**
     * Get previous semester
     */
    public Semester getPrevious() {
        switch (this) {
            case FALL: return SUMMER;
            case SPRING: return FALL;
            case SUMMER: return SPRING;
            default: return FALL;
        }
    }

    /**
     * Format semester with year
     * Example: "2024-2025 Payız"
     */
    public static String format(int year, Semester semester) {
        if (semester == FALL) {
            return String.format("%d-%d %s", year, year + 1, semester.displayName);
        } else {
            return String.format("%d %s", year, semester.displayName);
        }
    }

    @Override
    public String toString() {
        return displayName;
    }
}
