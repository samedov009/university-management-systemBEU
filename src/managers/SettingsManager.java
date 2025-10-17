package managers;

import java.util.HashMap;
import java.util.Map;

/**
 * SettingsManager
 * Məqsəd: Sistem parametrlərini və konfiqurasiyasını idarə etmək
 * Demonstrates: Singleton pattern, Encapsulation
 */
public class SettingsManager {

    // Singleton instance
    private static SettingsManager instance;

    // Parametrləri saxlamaq üçün map
    private Map<String, String> settings;

    // Private constructor - Singleton üçün
    private SettingsManager() {
        settings = new HashMap<>();
        loadDefaultSettings();
    }

    /**
     * Singleton instance almaq
     */
    public static synchronized SettingsManager getInstance() {
        if (instance == null) {
            instance = new SettingsManager();
        }
        return instance;
    }

    /**
     * Default parametrləri yükləyir
     */
    private void loadDefaultSettings() {
        settings.put("systemLanguage", "az");
        settings.put("dateFormat", "yyyy-MM-dd");
        settings.put("timeZone", "Asia/Baku");
        settings.put("maxLoginAttempts", "5");
        settings.put("enableNotifications", "true");
    }

    /**
     * Parametr əlavə etmək və ya dəyişmək
     */
    public void setSetting(String key, String value) {
        settings.put(key, value);
    }

    /**
     * Parametr oxumaq
     */
    public String getSetting(String key) {
        return settings.get(key);
    }

    /**
     * Parametr mövcudluğunu yoxlamaq
     */
    public boolean hasSetting(String key) {
        return settings.containsKey(key);
    }

    /**
     * Parametri silmək
     */
    public void removeSetting(String key) {
        settings.remove(key);
    }

    /**
     * Bütün parametrləri almaq (kopya)
     */
    public Map<String, String> getAllSettings() {
        return new HashMap<>(settings);
    }
}
