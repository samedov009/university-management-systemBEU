package managers;

import models.Announcement;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AnnouncementManager
 * Demonstrates: Manager pattern, Thread-safe
 * Məqsəd: Elanları idarə etmək
 */
public class AnnouncementManager {

    private final Map<String, Announcement> announcements;

    public AnnouncementManager() {
        this.announcements = new ConcurrentHashMap<>();
    }

    // Yeni elan əlavə etmək
    public void addAnnouncement(Announcement announcement) {
        if (announcement == null || !announcement.validate()) {
            throw new IllegalArgumentException("Invalid announcement");
        }
        announcements.put(announcement.getId(), announcement);
    }

    // Elanı silmək (soft delete)
    public void removeAnnouncement(String id) {
        Announcement a = announcements.get(id);
        if (a != null) {
            a.softDelete();
        }
    }

    // Aktiv elanları almaq
    public List<Announcement> getActiveAnnouncements() {
        List<Announcement> result = new ArrayList<>();
        for (Announcement a : announcements.values()) {
            if (a.isActive()) {
                result.add(a);
            }
        }
        // Tarixə görə azalan sırada qaytarır
        result.sort((a1, a2) -> a2.getCreatedAt().compareTo(a1.getCreatedAt()));
        return result;
    }

    // Bütün elanları almaq
    public Collection<Announcement> getAllAnnouncements() {
        return Collections.unmodifiableCollection(announcements.values());
    }

    // ID-yə görə elan tapmaq
    public Announcement getById(String id) {
        return announcements.get(id);
    }

    // Elanı yeniləmək
    public boolean updateAnnouncement(String id, String newTitle, String newContent) {
        Announcement a = announcements.get(id);
        if (a == null) return false;
        if (newTitle != null && !newTitle.trim().isEmpty()) {
            a.setTitle(newTitle);
        }
        if (newContent != null && !newContent.trim().isEmpty()) {
            a.setContent(newContent);
        }
        a.touch();
        return true;
    }
}
