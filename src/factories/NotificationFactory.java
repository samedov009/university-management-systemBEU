package factories;

import models.Notification;
import models.enums.NotificationType;

/**
 * NotificationFactory
 * Məqsəd: Notification obyektlərinin yaradılmasını mərkəzləşdirmək
 * Şərhlər: Azərbaycan dilində
 */
public class NotificationFactory {

    private NotificationFactory() {
        // Utility class - instansiya yaradılmasına ehtiyac yoxdur
    }

    /**
     * Ümumi bildiriş yaratmaq
     * @param type Bildiriş növü (NotificationType)
     * @param recipientId Alıcının ID-si
     * @param message Bildiriş məzmunu
     * @return yaradılmış Notification obyekti
     */
    public static Notification createNotification(NotificationType type, String recipientId, String message) {
        if (type == null) throw new IllegalArgumentException("NotificationType null ola bilməz");
        if (recipientId == null || recipientId.trim().isEmpty()) throw new IllegalArgumentException("Recipient ID boş ola bilməz");
        if (message == null) message = "";
        return new Notification(type, recipientId.trim(), message.trim());
    }

    /**
     * Sistem bildirişi yaratmaq — admin/agent tərəfindən göndərilən mühüm mesajlar
     * Burada enum-dakı SYSTEM_ALERT istifadə olunur.
     */
    public static Notification createSystemNotification(String message) {
        return createNotification(NotificationType.SYSTEM_ALERT, "SYSTEM", message);
    }

    /**
     * Admin tərəfindən istifadəçiyə yönəlik sistem mesajı
     */
    public static Notification createAdminSystemNotificationForUser(String userId, String message) {
        return createNotification(NotificationType.SYSTEM_ALERT, userId, message);
    }

    /**
     * Qiymət əlavə edilmə bildirişi üçün köməkçi metod
     */
    public static Notification createGradeAddedNotification(String studentId, String details) {
        String msg = details == null || details.isEmpty() ? "Yeni qiymət əlavə edildi" : details;
        return createNotification(NotificationType.GRADE_ADDED, studentId, msg);
    }

    /**
     * Kursa qeydiyyat bildirişi üçün köməkçi metod
     */
    public static Notification createCourseEnrolledNotification(String studentId, String courseName) {
        String msg = "Siz " + (courseName == null ? "kurs" : courseName) + " kursuna qeydiyyatdan keçdiniz";
        return createNotification(NotificationType.COURSE_ENROLLED, studentId, msg);
    }

    /**
     * Sistemə göndəriləcək push-ı yoxlayıb yalnız push lazım olarsa Notification yaradan metod
     * (Bu metod yalnız nümunə məqsədilədir; push mexanizmi ayrıdır)
     */
    public static Notification createIfShouldPush(NotificationType type, String recipientId, String message) {
        if (type == null) throw new IllegalArgumentException("NotificationType null ola bilməz");
        if (type.shouldPush()) {
            return createNotification(type, recipientId, message);
        }
        return null;
    }
}
