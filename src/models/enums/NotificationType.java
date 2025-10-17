package models.enums;

/**
 * Notification types with priority levels
 * Demonstrates: Enum with complex behavior, Priority Queue usage
 */
public enum NotificationType {
    GRADE_ADDED(1, "Qiymət əlavə edilib", "📊", true),
    COURSE_ENROLLED(2, "Dərsə qeydiyyat", "✅", false),
    ATTENDANCE_WARNING(1, "Qayıb xəbərdarlığı", "⚠️", true),
    EXAM_REMINDER(2, "İmtahan xatırlatması", "📅", true),
    ANNOUNCEMENT(3, "Yeni elan", "📢", false),
    LIBRARY_DUE(1, "Kitab təslim vaxtı", "📚", true),
    PAYMENT_REMINDER(1, "Ödəniş xatırlatması", "💰", true),
    CHAT_MESSAGE(3, "Yeni mesaj", "💬", false),
    SYSTEM_ALERT(1, "Sistem bildirişi", "🔔", true),
    RECOMMENDATION(3, "Tövsiyə", "💡", false);

    private final int priority; // 1=HIGH, 2=MEDIUM, 3=LOW
    private final String displayName;
    private final String icon;
    private final boolean requiresAction;

    NotificationType(int priority, String displayName, String icon, boolean requiresAction) {
        this.priority = priority;
        this.displayName = displayName;
        this.icon = icon;
        this.requiresAction = requiresAction;
    }

    public int getPriority() {
        return priority;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getIcon() {
        return icon;
    }

    public boolean requiresAction() {
        return requiresAction;
    }

    /**
     * Check if notification should trigger push
     * Demonstrates: Complex business logic in enum
     */
    public boolean shouldPush() {
        return priority <= 2; // HIGH and MEDIUM priority
    }

    /**
     * Check if notification should send email
     */
    public boolean shouldEmail() {
        return priority == 1 && requiresAction;
    }

    /**
     * Get notification sound based on priority
     */
    public String getSound() {
        switch (priority) {
            case 1: return "urgent.mp3";
            case 2: return "normal.mp3";
            default: return "soft.mp3";
        }
    }



    public int comparePriorityTo(NotificationType other) {
        return Integer.compare(this.priority, other.priority);
    }



    @Override
    public String toString() {
        return icon + " " + displayName;
    }
}