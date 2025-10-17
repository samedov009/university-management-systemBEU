package models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * AttendanceRecord obyekti
 * Demonstrates: Aggregation, Business Logic, Validation
 * Məqsəd: Tələbənin bütün iştirak qeydiyyatını idarə etmək
 */
public class AttendanceRecord extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String studentId;                  // Tələbə ID-si
    private List<Attendance> attendances;      // İştirak qeydləri

    public AttendanceRecord(String studentId) {
        super(UUID.randomUUID().toString());
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Tələbə ID-si boş ola bilməz");
        }
        this.studentId = studentId.trim();
        this.attendances = new ArrayList<>();
    }

    // Getters
    public String getStudentId() { return studentId; }
    public List<Attendance> getAttendances() { return new ArrayList<>(attendances); }

    // Add attendance
    public void addAttendance(Attendance attendance) {
        if (attendance == null) {
            throw new IllegalArgumentException("Attendance obyekti boş ola bilməz");
        }
        if (!attendance.getStudentId().equals(studentId)) {
            throw new IllegalArgumentException("Attendance studentId uyğunsuzdur");
        }
        attendances.add(attendance);
        touch();
    }

    // Get attendance by date
    public Attendance getAttendanceByDate(LocalDate date) {
        for (Attendance a : attendances) {
            if (a.getDate().equals(date)) {
                return a;
            }
        }
        return null;
    }

    // Calculate attendance percentage
    public double getAttendancePercentage() {
        if (attendances.isEmpty()) return 0.0;
        long presentCount = attendances.stream().filter(Attendance::isPresent).count();
        return (presentCount * 100.0) / attendances.size();
    }

    // Business logic
    public void markPresent(LocalDate date, String courseId) {
        Attendance a = getAttendanceByDate(date);
        if (a == null) {
            a = new Attendance(studentId, courseId, date, true);
            addAttendance(a);
        } else {
            a.markPresent();
        }
        touch();
    }

    public void markAbsent(LocalDate date, String courseId) {
        Attendance a = getAttendanceByDate(date);
        if (a == null) {
            a = new Attendance(studentId, courseId, date, false);
            addAttendance(a);
        } else {
            a.markAbsent();
        }
        touch();
    }

    @Override
    public String toString() {
        return String.format("AttendanceRecord{id='%s', studentId='%s', totalRecords=%d, attendancePct=%.2f%%}",
                getId(), studentId, attendances.size(), getAttendancePercentage());
    }

    @Override
    public AttendanceRecord clone() {
        AttendanceRecord cloned = (AttendanceRecord) super.clone();
        cloned.attendances = new ArrayList<>();
        for (Attendance a : this.attendances) {
            cloned.attendances.add(a.clone());
        }
        return cloned;
    }

    @Override
    public boolean validate() {
        if (studentId == null || studentId.isEmpty()) return false;
        for (Attendance a : attendances) {
            if (!a.validate()) return false;
        }
        return true;
    }
}
