package managers;

import models.Student;
import models.enums.StudentStatus;
import java.util.*;

/**
 * StudentManager
 * Demonstrates: Singleton pattern optional, CRUD operations, Validation
 * Məqsəd: Tələbələrin idarəsi (əlavə et, sil, tap, update)
 */
public class StudentManager {

    private final Map<String, Student> students;

    public StudentManager() {
        this.students = new HashMap<>();
    }

    // Tələbə əlavə etmək
    public boolean addStudent(Student student) {
        if (student == null || !student.validate()) {
            throw new IllegalArgumentException("Yanlış tələbə məlumatı");
        }
        students.put(student.getId(), student);
        return false;
    }

    // Tələbə tapmaq
    public Student findStudentById(String studentId) {
        return students.get(studentId);
    }

    // Tələbə silmək
    public boolean removeStudent(String studentId) {
        return students.remove(studentId) != null;
    }

    // Tələbə məlumatını yeniləmək
    public void updateStudent(Student student) {
        if (student == null || !student.validate()) {
            throw new IllegalArgumentException("Yanlış tələbə məlumatı");
        }
        students.put(student.getId(), student);
    }

    // Statusa görə tələbələri almaq
    public List<Student> getStudentsByStatus(StudentStatus status) {
        List<Student> result = new ArrayList<>();
        for (Student s : students.values()) {
            if (s.getStatus() == status) {
                result.add(s);
            }
        }
        return result;
    }

    // Bütün tələbələri almaq
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    // Enrollment limit check
    public boolean canEnrollMore(String studentId, int maxCourses) {
        Student s = students.get(studentId);
        return s != null && s.canEnrollMore(maxCourses);
    }

    @Override
    public String toString() {
        return "StudentManager{" +
                "totalStudents=" + students.size() +
                '}';
    }
}
