package models;

import models.enums.NotificationType;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Notification obyekti
 * Demonstrates: Encapsulation, Validation, Cloneable
 * Məqsəd: Tələbələr və sistem üçün bildirişləri idarə etmək
 */
public class Notification extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private NotificationType type;       // Bildiriş növü
    private String recipientId;          // Alıcının ID-si
    private String message;              // Bildiriş məzmunu
    private LocalDateTime createdAt;     // Yaradılma tarixi
    private boolean isRead;              // Oxunubmu

    public Notification(NotificationType type, String recipientId, String message) {
        super(UUID.randomUUID().toString());
        setType(type);
        setRecipientId(recipientId);
        setMessage(message);
        this.createdAt = LocalDateTime.now();
        this.isRead = false;
    }

    // Getters
    public NotificationType getType() { return type; }
    public String getRecipientId() { return recipientId; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public boolean isRead() { return isRead; }

    // Setters with validation
    public void setType(NotificationType type) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type boş ola bilməz");
        }
        this.type = type;
        touch();
    }

    public void setRecipientId(String recipientId) {
        if (recipientId == null || recipientId.trim().isEmpty()) {
            throw new IllegalArgumentException("Alıcı ID-si boş ola bilməz");
        }
        this.recipientId = recipientId.trim();
        touch();
    }

    public void setMessage(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Bildiriş məzmunu boş ola bilməz");
        }
        this.message = message.trim();
        touch();
    }

    public void markAsRead() {
        this.isRead = true;
        touch();
    }

    @Override
    public String toString() {
        return String.format("Notification{id='%s', type='%s', to='%s', createdAt=%s, read=%s, message='%s'}",
                getId(), type.getDisplayName(), recipientId, createdAt, isRead, message);
    }

    @Override
    public Notification clone() {
        return (Notification) super.clone();
    }

    @Override
    public boolean validate() {
        return type != null
                && recipientId != null && !recipientId.isEmpty()
                && message != null && !message.isEmpty()
                && createdAt != null;
    }
}

