package models;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * AuditLog obyekti
 * Demonstrates: Encapsulation, Immutable record
 * Məqsəd: Sistem üzərində əməliyyatların izlənməsi
 */
public class AuditLog extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private final String userId;         // İstifadəçi ID-si
    private final String action;         // Hərəkət (Add/Update/Delete və s.)
    private final LocalDateTime timestamp; // Zaman damgası
    private final String details;        // Əlavə məlumat

    public AuditLog(String userId, String action, String details) {
        super("audit_" + System.currentTimeMillis());
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("User ID boş ola bilməz");
        }
        if (action == null || action.isEmpty()) {
            throw new IllegalArgumentException("Action boş ola bilməz");
        }
        this.userId = userId;
        this.action = action;
        this.timestamp = LocalDateTime.now();
        this.details = details != null ? details : "";
    }

    public String getUserId() {
        return userId;
    }

    public String getAction() {
        return action;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDetails() {
        return details;
    }

    @Override
    public String toString() {
        return String.format("AuditLog{userId='%s', action='%s', timestamp=%s, details='%s'}",
                userId, action, timestamp, details);
    }

    @Override
    public AuditLog clone() {
        return (AuditLog) super.clone(); // Immutable fields olduğu üçün təhlükəsizdir
    }

    @Override
    public boolean validate() {
        return userId != null && !userId.isEmpty()
                && action != null && !action.isEmpty()
                && timestamp != null;
    }
}
