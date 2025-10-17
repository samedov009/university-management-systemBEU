package managers;

import models.AuditLog;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * AuditLogManager
 * Məqsəd: Sistemdə baş verən əməliyyatların qeydlərini idarə etmək
 * Demonstrates: Manager pattern, Thread-safe operations
 */
public class AuditLogManager {

    private final Map<String, AuditLog> logs;

    public AuditLogManager() {
        this.logs = new ConcurrentHashMap<>();
    }

    // Yeni log əlavə et
    public void addLog(AuditLog log) {
        if (log == null || !log.validate()) {
            throw new IllegalArgumentException("Invalid audit log");
        }
        logs.put(log.getId(), log);
    }

    // ID üzrə log tap
    public AuditLog getLogById(String id) {
        return logs.get(id);
    }

    // Bütün logları tarixə görə sıralayıb almaq
    public List<AuditLog> getAllLogs() {
        return logs.values().stream()
                .sorted(Comparator.comparing(AuditLog::getTimestamp).reversed())
                .collect(Collectors.toList());
    }

    // Müəllifə görə filtrləmə
    public List<AuditLog> getLogsByUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) return Collections.emptyList();
        return logs.values().stream()
                .filter(log -> userId.equals(log.getUserId()))
                .sorted(Comparator.comparing(AuditLog::getTimestamp).reversed())
                .collect(Collectors.toList());
    }

    // Tarix intervalına görə loglar
    public List<AuditLog> getLogsBetween(LocalDateTime from, LocalDateTime to) {
        if (from == null || to == null) return Collections.emptyList();
        return logs.values().stream()
                .filter(log -> !log.getTimestamp().isBefore(from) && !log.getTimestamp().isAfter(to))
                .sorted(Comparator.comparing(AuditLog::getTimestamp).reversed())
                .collect(Collectors.toList());
    }

    // Statistikalar
    public long countLogs() {
        return logs.size();
    }

    public long countLogsByUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) return 0;
        return logs.values().stream()
                .filter(log -> userId.equals(log.getUserId()))
                .count();
    }

    public void clearLogs() {
        logs.clear();
    }
}
