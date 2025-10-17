package managers;

import models.Course;
import models.Student;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * EnrollmentManager
 * Demonstrates: Thread-safe operations, Synchronization
 * Məqsəd: Tələbələrin kurslara qeydiyyatını idarə etmək
 */
public class EnrollmentManager {
    private final ConcurrentHashMap<String, Course> courses;
    private final ConcurrentHashMap<String, Student> students;
    private final int maxCoursesPerStudent;

    public EnrollmentManager(int maxCoursesPerStudent) {
        this.courses = new ConcurrentHashMap<>();
        this.students = new ConcurrentHashMap<>();
        this.maxCoursesPerStudent = maxCoursesPerStudent;
    }

    // Kurs əlavə et
    public void addCourse(Course course) {
        if (course != null && course.validate()) {
            courses.put(course.getId(), course);
        }
    }

    // Tələbə əlavə et
    public void addStudent(Student student) {
        if (student != null && student.validate()) {
            students.put(student.getId(), student);
        }
    }

    // Tələbəni kursa qeydiyyat
    public boolean enrollStudentToCourse(String studentId, String courseId) {
        Student student = students.get(studentId);
        Course course = courses.get(courseId);

        if (student == null || course == null) return false;
        synchronized (course) { // Course obyektinə lock
            synchronized (student) { // Student obyektinə lock
                if (course.isFull()) return false;
                if (!student.canEnrollMore(maxCoursesPerStudent)) return false;
                boolean courseEnrolled = course.enrollStudent(studentId);
                if (courseEnrolled) {
                    student.enrollCourse(courseId);
                    return true;
                }
                return false;
            }
        }
    }

    // Tələbəni kursdan sil
    public boolean dropStudentFromCourse(String studentId, String courseId) {
        Student student = students.get(studentId);
        Course course = courses.get(courseId);

        if (student == null || course == null) return false;
        synchronized (course) {
            synchronized (student) {
                boolean courseDropped = course.dropStudent(studentId);
                if (courseDropped) {
                    student.dropCourse(courseId);
                    return true;
                }
                return false;
            }
        }
    }

    // Tələbənin bütün kurslarını almaq
    public List<String> getStudentCourses(String studentId) {
        Student student = students.get(studentId);
        if (student == null) return List.of();
        return student.getEnrolledCourseIds();
    }

    // Kursdakı tələbələrin siyahısı
    public List<String> getCourseStudents(String courseId) {
        Course course = courses.get(courseId);
        if (course == null) return List.of();
        return course.getEnrolledStudentIds();
    }
}