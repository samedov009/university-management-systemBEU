package managers;

import models.Student;
import java.util.HashMap;
import java.util.Map;

/**
 * AuthManager - Singleton
 * Demonstrates: Singleton pattern, Encapsulation
 * Məqsəd: İstifadəçi autentifikasiyasını idarə etmək
 */
public class AuthManager {

    private static AuthManager instance;

    // Sadə istifadəçi yaddaş sistemi (Student ID -> Student)
    private Map<String, Student> users;
    private Student currentUser;

    // Private constructor for Singleton
    private AuthManager() {
        users = new HashMap<>();
        currentUser = null;
    }

    // Singleton accessor
    public static AuthManager getInstance() {
        if (instance == null) {
            synchronized (AuthManager.class) {
                if (instance == null) {
                    instance = new AuthManager();
                }
            }
        }
        return instance;
    }

    // İstifadəçi əlavə et
    public void registerUser(Student student) {
        if (student == null || student.getId() == null) {
            throw new IllegalArgumentException("Student və ID boş ola bilməz");
        }
        users.put(student.getId(), student);
    }

    // Login
    public boolean login(String email, String password) {
        for (Student s : users.values()) {
            if (s.getEmail().equalsIgnoreCase(email) && s.getPassword().equals(password)) {
                currentUser = s;
                return true;
            }
        }
        return false;
    }

    // Logout
    public void logout() {
        currentUser = null;
    }

    // Hazırki istifadəçini al
    public Student getCurrentUser() {
        return currentUser;
    }

    // İstifadəçi sistemdə mövcuddurmu?
    public boolean isAuthenticated() {
        return currentUser != null;
    }

    // Password dəyişdirmək
    public void changePassword(String studentId, String newPassword) {
        Student s = users.get(studentId);
        if (s == null) throw new IllegalArgumentException("İstifadəçi tapılmadı");
        s.setPassword(newPassword);
    }
}
