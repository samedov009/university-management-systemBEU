package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Message obyekti
 * Demonstrates: Encapsulation, Validation, Cloneable
 * Məqsəd: Tələbələr və müəllimlər arasında mesajlaşmanı idarə etmək
 */
public class Message extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String senderId;       // Göndərən ID-si
    private String receiverId;     // Qəbul edən ID-si
    private String content;        // Mesaj məzmunu
    private LocalDateTime sentAt;  // Göndərilmə tarixi
    private boolean isRead;        // Mesaj oxunubmu

    public Message(String senderId, String receiverId, String content) {
        super(UUID.randomUUID().toString());
        setSenderId(senderId);
        setReceiverId(receiverId);
        setContent(content);
        this.sentAt = LocalDateTime.now();
        this.isRead = false;
    }

    // Getters
    public String getSenderId() { return senderId; }
    public String getReceiverId() { return receiverId; }
    public String getContent() { return content; }
    public LocalDateTime getSentAt() { return sentAt; }
    public boolean isRead() { return isRead; }

    // Setters with validation
    public void setSenderId(String senderId) {
        if (senderId == null || senderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Göndərən ID-si boş ola bilməz");
        }
        this.senderId = senderId.trim();
        touch();
    }

    public void setReceiverId(String receiverId) {
        if (receiverId == null || receiverId.trim().isEmpty()) {
            throw new IllegalArgumentException("Qəbul edən ID-si boş ola bilməz");
        }
        this.receiverId = receiverId.trim();
        touch();
    }

    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Mesaj məzmunu boş ola bilməz");
        }
        this.content = content.trim();
        touch();
    }

    public void markAsRead() {
        this.isRead = true;
        touch();
    }

    @Override
    public String toString() {
        return String.format("Message{id='%s', from='%s', to='%s', sentAt=%s, read=%s, content='%s'}",
                getId(), senderId, receiverId, sentAt, isRead, content);
    }

    @Override
    public Message clone() {
        return (Message) super.clone();
    }

    @Override
    public boolean validate() {
        return senderId != null && !senderId.isEmpty()
                && receiverId != null && !receiverId.isEmpty()
                && content != null && !content.isEmpty()
                && sentAt != null;
    }
}
