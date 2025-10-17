package models.enums;

import java.time.LocalDateTime;

/**
 * Message status in chat system
 * Demonstrates: Enum for state machine pattern
 */
public enum MessageStatus {
    SENDING("Göndərilir", "⏳", false, false),
    SENT("Göndərilib", "✓", true, false),
    DELIVERED("Çatdırılıb", "✓✓", true, false),
    READ("Oxunub", "✓✓", true, true),
    FAILED("Uğursuz", "❌", false, false);

    private final String displayName;
    private final String icon;
    private final boolean isSuccessful;
    private final boolean isRead;

    MessageStatus(String displayName, String icon, boolean isSuccessful, boolean isRead) {
        this.displayName = displayName;
        this.icon = icon;
        this.isSuccessful = isSuccessful;
        this.isRead = isRead;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getIcon() {
        return icon;
    }

    public boolean isSuccessful() {
        return isSuccessful;
    }

    public boolean isRead() {
        return isRead;
    }

    /**
     * Get next status in message lifecycle
     * Demonstrates: State machine pattern
     */
    public MessageStatus getNextStatus() {
        switch (this) {
            case SENDING: return SENT;
            case SENT: return DELIVERED;
            case DELIVERED: return READ;
            case READ: return READ; // Final state
            case FAILED: return SENDING; // Retry
            default: return this;
        }
    }

    /**
     * Check if message can be retried
     */
    public boolean canRetry() {
        return this == FAILED;
    }

    /**
     * Check if message can be deleted
     */
    public boolean canDelete() {
        return this != SENDING;
    }

    /**
     * Check if message can be edited
     */
    public boolean canEdit() {
        return this == SENT || this == DELIVERED;
    }

    /**
     * Get status color for UI
     */
    public String getColor() {
        switch (this) {
            case SENDING: return "GRAY";
            case SENT: return "LIGHT_GRAY";
            case DELIVERED: return "BLUE";
            case READ: return "GREEN";
            case FAILED: return "RED";
            default: return "BLACK";
        }
    }

    /**
     * Calculate delivery time description
     */
    public static String getDeliveryTimeDescription(LocalDateTime sentTime, LocalDateTime deliveredTime) {
        if (sentTime == null || deliveredTime == null) {
            return "Unknown";
        }

        long seconds = java.time.Duration.between(sentTime, deliveredTime).getSeconds();

        if (seconds < 1) return "Dərhal";
        if (seconds < 60) return seconds + " saniyə əvvəl";
        if (seconds < 3600) return (seconds / 60) + " dəqiqə əvvəl";
        if (seconds < 86400) return (seconds / 3600) + " saat əvvəl";
        return (seconds / 86400) + " gün əvvəl";
    }

    @Override
    public String toString() {
        return icon + " " + displayName;
    }
}