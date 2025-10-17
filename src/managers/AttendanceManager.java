package managers;

import models.Attendance;
import models.enums.AttendanceStatus;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AttendanceManager
 * Demonstrates: Manager pattern, Thread-safe
 * Məqsəd: Tələbələrin dərsə qatılımını izləmək
 */
public class AttendanceManager {
    // Thread-safe map: courseId_studentId_date -> Attendance
    private final Map<String, Attendance> attendanceMap;

    public AttendanceManager() {
        this.attendanceMap = new ConcurrentHashMap<>();
    }

    private String getKey(String studentId, String courseId, LocalDate date) {
        return studentId + "_" + courseId + "_" + date.toString();
    }

    public void addAttendance(String studentId, String courseId, LocalDate date, boolean isPresent) {
        String key = getKey(studentId, courseId, date);
        Attendance attendance = new Attendance(studentId, courseId, date, isPresent);
        attendanceMap.put(key, attendance);
    }

    public Attendance getAttendance(String studentId, String courseId, LocalDate date) {
        return attendanceMap.get(getKey(studentId, courseId, date));
    }

    public long countPresent(String studentId, String courseId) {
        return attendanceMap.values().stream()
                .filter(a -> a.getStudentId().equals(studentId)
                        && a.getCourseId().equals(courseId)
                        && a.isPresent())
                .count();
    }

    public long countAbsent(String studentId, String courseId) {
        return attendanceMap.values().stream()
                .filter(a -> a.getStudentId().equals(studentId)
                        && a.getCourseId().equals(courseId)
                        && !a.isPresent())
                .count();
    }

    public Collection<Attendance> getAllAttendances() {
        return Collections.unmodifiableCollection(attendanceMap.values());
    }

    public Attendance cloneAttendance(String studentId, String courseId, LocalDate date) {
        Attendance attendance = getAttendance(studentId, courseId, date);
        return attendance != null ? attendance.clone() : null;
    }
}
