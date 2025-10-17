package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Elan obyekti
 * Demonstrates: Encapsulation, Immutability, Validation
 * Məqsəd: Universitet elanlarını idarə etmək
 */
public class Announcement extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String title;          // Elanın başlığı
    private String content;        // Elanın mətni
    private LocalDateTime createdAt; // Elanın yaradılma tarixi
    private LocalDateTime expiresAt; // Elanın bitmə tarixi
    private boolean isActive;        // Elanın aktiv olub-olmaması

    public Announcement(String title, String content, LocalDateTime expiresAt) {
        super(UUID.randomUUID().toString());
        setTitle(title);
        setContent(content);
        this.createdAt = LocalDateTime.now();
        setExpiresAt(expiresAt);
        this.isActive = true;
    }

    // Getters
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
    public boolean isActive() { return isActive && (expiresAt == null || expiresAt.isAfter(LocalDateTime.now())); }

    // Setters with validation
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Elanın başlığı boş ola bilməz");
        }
        this.title = title.trim();
        touch();
    }

    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Elanın mətni boş ola bilməz");
        }
        this.content = content.trim();
        touch();
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        if (expiresAt != null && expiresAt.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Bitmə tarixi gələcəkdə olmalıdır");
        }
        this.expiresAt = expiresAt;
        touch();
    }

    public void deactivate() {
        this.isActive = false; // Elanı deaktiv etmək
        touch();
    }

    // Yardımçı metodlar
    public boolean isExpired() {
        return expiresAt != null && expiresAt.isBefore(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return String.format("Elan{id='%s', title='%s', active=%s, expiresAt=%s}",
                getId(), title, isActive(), expiresAt);
    }

    @Override
    public Announcement clone() {
        Announcement cloned = (Announcement) super.clone();
        // LocalDateTime immutable olduğu üçün reference-i təhlükəsiz surətdə kopyalayırıq
        return cloned;
    }

    @Override
    public boolean validate() {
        return title != null && !title.isEmpty()
                && content != null && !content.isEmpty()
                && (expiresAt == null || expiresAt.isAfter(LocalDateTime.now()));
    }
}
