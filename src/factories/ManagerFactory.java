package factories;

import managers.*;
import models.*;
import java.util.concurrent.atomic.AtomicReference;

/**
 * ManagerFactory
 * Məqsəd: müxtəlif manager-lərin mərkəzləşdirilmiş yaradılması və paylanması
 * Pattern: Lazy-initialized singletons (thread-safe)
 * Şərhlər: Azərbaycan dilində
 */
public final class ManagerFactory {

    private ManagerFactory() { /* Utility class - instansiya icaze verilmir */ }

    // --- StudentManager ---
    private static final AtomicReference<StudentManager> studentManagerRef = new AtomicReference<>();
    public static StudentManager getStudentManager() {
        if (studentManagerRef.get() == null) {
            synchronized (studentManagerRef) {
                if (studentManagerRef.get() == null) {
                    studentManagerRef.set(new StudentManager());
                }
            }
        }
        return studentManagerRef.get();
    }

    // --- CourseManager ---
    private static final AtomicReference<CourseManager> courseManagerRef = new AtomicReference<>();
    public static CourseManager getCourseManager() {
        if (courseManagerRef.get() == null) {
            synchronized (courseManagerRef) {
                if (courseManagerRef.get() == null) {
                    courseManagerRef.set(new CourseManager());
                }
            }
        }
        return courseManagerRef.get();
    }

    // --- EnrollmentManager ---
    // Default maksimum kurs limiti: 6 (əgər lazım olsa dəyişmək olar)
    private static final AtomicReference<EnrollmentManager> enrollmentManagerRef = new AtomicReference<>();
    public static EnrollmentManager getEnrollmentManager() {
        return getEnrollmentManager(6);
    }
    public static EnrollmentManager getEnrollmentManager(int maxCoursesPerStudent) {
        // bir dəfə yaradanda verilən maxCoursesPerStudent saxlanacaq
        if (enrollmentManagerRef.get() == null) {
            synchronized (enrollmentManagerRef) {
                if (enrollmentManagerRef.get() == null) {
                    enrollmentManagerRef.set(new EnrollmentManager(maxCoursesPerStudent));
                }
            }
        }
        return enrollmentManagerRef.get();
    }

    // --- GradeManager ---
    private static final AtomicReference<GradeManager> gradeManagerRef = new AtomicReference<>();
    public static GradeManager getGradeManager() {
        if (gradeManagerRef.get() == null) {
            synchronized (gradeManagerRef) {
                if (gradeManagerRef.get() == null) {
                    gradeManagerRef.set(new GradeManager());
                }
            }
        }
        return gradeManagerRef.get();
    }

    // --- TranscriptManager ---
    private static final AtomicReference<TranscriptManager> transcriptManagerRef = new AtomicReference<>();
    public static TranscriptManager getTranscriptManager() {
        if (transcriptManagerRef.get() == null) {
            synchronized (transcriptManagerRef) {
                if (transcriptManagerRef.get() == null) {
                    transcriptManagerRef.set(new TranscriptManager(getGradeManager()));
                }
            }
        }
        return transcriptManagerRef.get();
    }

    // --- AttendanceManager ---
    private static final AtomicReference<AttendanceManager> attendanceManagerRef = new AtomicReference<>();
    public static AttendanceManager getAttendanceManager() {
        if (attendanceManagerRef.get() == null) {
            synchronized (attendanceManagerRef) {
                if (attendanceManagerRef.get() == null) {
                    attendanceManagerRef.set(new AttendanceManager());
                }
            }
        }
        return attendanceManagerRef.get();
    }

    // --- LibraryManager ---
    private static final AtomicReference<LibraryManager> libraryManagerRef = new AtomicReference<>();
    public static LibraryManager getLibraryManager() {
        if (libraryManagerRef.get() == null) {
            synchronized (libraryManagerRef) {
                if (libraryManagerRef.get() == null) {
                    libraryManagerRef.set(new LibraryManager());
                }
            }
        }
        return libraryManagerRef.get();
    }

    // --- AnnouncementManager ---
    private static final AtomicReference<AnnouncementManager> announcementManagerRef = new AtomicReference<>();
    public static AnnouncementManager getAnnouncementManager() {
        if (announcementManagerRef.get() == null) {
            synchronized (announcementManagerRef) {
                if (announcementManagerRef.get() == null) {
                    announcementManagerRef.set(new AnnouncementManager());
                }
            }
        }
        return announcementManagerRef.get();
    }

    // --- NotificationManager ---
    private static final AtomicReference<NotificationManager> notificationManagerRef = new AtomicReference<>();
    public static NotificationManager getNotificationManager() {
        if (notificationManagerRef.get() == null) {
            synchronized (notificationManagerRef) {
                if (notificationManagerRef.get() == null) {
                    notificationManagerRef.set(new NotificationManager());
                }
            }
        }
        return notificationManagerRef.get();
    }

    // --- AuditLogManager ---
    private static final AtomicReference<AuditLogManager> auditLogManagerRef = new AtomicReference<>();
    public static AuditLogManager getAuditLogManager() {
        if (auditLogManagerRef.get() == null) {
            synchronized (auditLogManagerRef) {
                if (auditLogManagerRef.get() == null) {
                    auditLogManagerRef.set(new AuditLogManager());
                }
            }
        }
        return auditLogManagerRef.get();
    }

    // --- AuthManager (singleton already implemented içində) ---
    public static AuthManager getAuthManager() {
        return AuthManager.getInstance();
    }

    // --- SettingsManager (singleton inside) ---
    public static SettingsManager getSettingsManager() {
        return SettingsManager.getInstance();
    }

    // --- StudyPlannerManager (singleton inside) ---
    public static StudyPlannerManager getStudyPlannerManager() {
        return StudyPlannerManager.getInstance();
    }

    // --- ChatManager ---
    private static final AtomicReference<ChatManager> chatManagerRef = new AtomicReference<>();
    public static ChatManager getChatManager() {
        if (chatManagerRef.get() == null) {
            synchronized (chatManagerRef) {
                if (chatManagerRef.get() == null) {
                    chatManagerRef.set(new ChatManager());
                }
            }
        }
        return chatManagerRef.get();
    }

    // --- ExportManager (default - generic Object) ---
    // Qeyd: daha konkret tiplər üçün öz createExportManager çağırışını istifadə et
    public static managers.ExportManager<Object> createDefaultExportManager() {
        return new managers.ExportManager<>(new managers.ExportManager.CsvExportStrategy<>());
    }
    public static <T> managers.ExportManager<T> createExportManager(managers.ExportManager.ExportStrategy<T> strategy) {
        return new managers.ExportManager<>(strategy);
    }

    // --- GPACalculator (default Weighted strategy) ---
    private static final AtomicReference<GPACalculator> gpaCalculatorRef = new AtomicReference<>();
    public static GPACalculator getGpaCalculator() {
        if (gpaCalculatorRef.get() == null) {
            synchronized (gpaCalculatorRef) {
                if (gpaCalculatorRef.get() == null) {
                    gpaCalculatorRef.set(new GPACalculator(new GPACalculator.WeightedAverageStrategy()));
                }
            }
        }
        return gpaCalculatorRef.get();
    }

    // --- PeerComparisonManager ---
    private static final AtomicReference<PeerComparisonManager> peerComparisonManagerRef = new AtomicReference<>();
    public static PeerComparisonManager getPeerComparisonManager() {
        if (peerComparisonManagerRef.get() == null) {
            synchronized (peerComparisonManagerRef) {
                if (peerComparisonManagerRef.get() == null) {
                    peerComparisonManagerRef.set(new PeerComparisonManager());
                }
            }
        }
        return peerComparisonManagerRef.get();
    }

    // --- RecommendationEngine ---
    private static final AtomicReference<RecommendationEngine> recommendationEngineRef = new AtomicReference<>();
    public static RecommendationEngine getRecommendationEngine() {
        if (recommendationEngineRef.get() == null) {
            synchronized (recommendationEngineRef) {
                if (recommendationEngineRef.get() == null) {
                    recommendationEngineRef.set(new RecommendationEngine());
                }
            }
        }
        return recommendationEngineRef.get();
    }
}

