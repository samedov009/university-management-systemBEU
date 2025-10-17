package models;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Settings obyekti
 * Demonstrates: Encapsulation, Validation
 * Məqsəd: Sistemin qlobal parametrlərini idarə etmək
 */
public class Settings extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private Map<String, String> configurations; // Parametrlər: açar = dəyər

    public Settings() {
        super("settings"); // Tək bir global ID
        configurations = new HashMap<>();
    }

    // Parametrləri əlavə etmək və dəyişdirmək
    public void setConfig(String key, String value) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Açar boş ola bilməz");
        }
        if (value == null) {
            throw new IllegalArgumentException("Dəyər boş ola bilməz");
        }
        configurations.put(key.trim(), value.trim());
        touch();
    }

    // Parametri almaq
    public String getConfig(String key) {
        return configurations.get(key);
    }

    // Parametri silmək
    public void removeConfig(String key) {
        configurations.remove(key);
        touch();
    }

    // Parametrlərin bütününü almaq
    public Map<String, String> getAllConfigs() {
        return new HashMap<>(configurations);
    }

    @Override
    public String toString() {
        return "Settings{" + "configurations=" + configurations + '}';
    }

    @Override
    public Settings clone() {
        Settings cloned = (Settings) super.clone();
        cloned.configurations = new HashMap<>(this.configurations);
        return cloned;
    }

    @Override
    public boolean validate() {
        return configurations != null;
    }
}
