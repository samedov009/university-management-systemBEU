package models.enums;

/**
 * Main menu options for student portal system
 * Demonstrates: Enum with fields, constructor, and methods
 */
public enum MainMenuOption {
    DASHBOARD(1, "Ana səhifə", "View student information and statistics"),
    ANNOUNCEMENTS(2, "Elanlar", "View university announcements"),
    COURSE_REGISTRATION(3, "Dərs qeydiyyatı", "Register for courses"),
    GRADES(4, "Qiymət cədvəli", "View grades and assessments"),
    TRANSCRIPT(5, "Transkript", "View complete academic transcript"),
    ATTENDANCE(6, "Elektron jurnal", "View attendance records"),
    LIBRARY(7, "Kitabxana", "Search and borrow books"),
    ONLINE_SERVICES(8, "Onlayn xidmətlər", "Order documents and certificates"),
    SETTINGS(9, "Tənzimləmələr", "Manage profile and preferences"),
    GPA_CALCULATOR(10, "GPA Kalkulyator", "Calculate and predict GPA"),
    STUDY_PLANNER(11, "Təhsil Planlaşdırıcı", "Plan exams and study schedule"),
    PEER_COMPARISON(12, "Müqayisə", "Compare performance with peers"),
    CHAT(13, "Mesajlar", "Chat with instructors and students"),
    NOTIFICATIONS(14, "Bildirişlər", "View all notifications"),
    EXPORT_DATA(15, "Data Export", "Export academic data"),
    LOGOUT(0, "Çıxış", "Logout from system");

    private final int code;
    private final String displayName;
    private final String description;

    MainMenuOption(int code, String displayName, String description) {
        this.code = code;
        this.displayName = displayName;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Find menu option by code
     * Demonstrates: Static method in enum, Optional usage
     */
    public static MainMenuOption fromCode(int code) {
        for (MainMenuOption option : values()) {
            if (option.code == code) {
                return option;
            }
        }
        throw new IllegalArgumentException("Invalid menu code: " + code);
    }

    /**
     * Display formatted menu
     * Demonstrates: Enum iteration
     */
    public static void displayMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║           BAKI MÜHƏNDİSLİK UNİVERSİTETİ                 ║");
        System.out.println("║              TƏLƏBƏ İNFORMASİYA SİSTEMİ                 ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        for (MainMenuOption option : values()) {
            if (option != LOGOUT) {
                System.out.printf("[%2d] %-30s - %s%n",
                        option.code,
                        option.displayName,
                        option.description);
            }
        }
        System.out.println("\n[0]  Çıxış - Logout from system");
        System.out.print("\nSeçiminiz: ");
    }

    @Override
    public String toString() {
        return String.format("[%d] %s", code, displayName);
    }
}