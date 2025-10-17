package managers;

import models.Notification;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * NotificationManager
 * Məqsəd: Sistemdəki bütün bildirişləri idarə etmək
 * Demonstrates: Manager pattern, Thread-safe operations
 */
public class NotificationManager {

    private final Map<String, Notification> notifications;

    public NotificationManager() {
        this.notifications = new ConcurrentHashMap<>();
    }

    // Yeni bildiriş əlavə et
    public void addNotification(Notification notification) {
        if (notification == null || !notification.validate()) {
            throw new IllegalArgumentException("Invalid notification");
        }
        notifications.put(notification.getId(), notification);
    }

    // ID üzrə bildiriş tap
    public Notification getNotificationById(String id) {
        return notifications.get(id);
    }

    // Bütün aktiv bildirişləri almaq
    public List<Notification> getAllNotifications() {
        return notifications.values().stream()
                .filter(Notification::isActive)
                .sorted(Comparator.comparing(Notification::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    // Alıcıya görə bildirişləri almaq
    public List<Notification> getNotificationsByRecipient(String recipientId) {
        if (recipientId == null || recipientId.trim().isEmpty()) return Collections.emptyList();
        return notifications.values().stream()
                .filter(n -> n.isActive() && recipientId.equals(n.getRecipientId()))
                .sorted(Comparator.comparing(Notification::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    // Oxunan/oxunmayan statusu dəyişmək
    public void markAsRead(String notificationId) {
        Notification n = notifications.get(notificationId);
        if (n != null) {
            n.markAsRead();
        }
    }

    // Soft delete
    public void removeNotification(String notificationId) {
        Notification n = notifications.get(notificationId);
        if (n != null) {
            n.softDelete();
        }
    }

    // Tarixdən sonra olan bildirişləri almaq
    public List<Notification> getNotificationsAfter(LocalDateTime dateTime) {
        if (dateTime == null) return Collections.emptyList();
        return notifications.values().stream()
                .filter(n -> n.isActive() && n.getCreatedAt().isAfter(dateTime))
                .sorted(Comparator.comparing(Notification::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    // Statistikalar
    public long countActiveNotifications() {
        return notifications.values().stream().filter(Notification::isActive).count();
    }

    public long countNotificationsForRecipient(String recipientId) {
        if (recipientId == null || recipientId.trim().isEmpty()) return 0;
        return notifications.values().stream()
                .filter(n -> n.isActive() && recipientId.equals(n.getRecipientId()))
                .count();
    }
}
