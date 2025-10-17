package models;

import models.enums.CourseType;
import models.enums.Semester;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Course extends BaseEntity {
    private static final long serialVersionUID = 1L;


    private String courseCode;
    private String courseName;
    private String description;
    private int credits;
    private String instructorId;
    private String instructorName;
    private int capacity;
    private int enrolled;
    private CourseType courseType;
    private Semester semester;
    private List<String> prerequisites;
    private List<String> enrolledStudentIds;
    private String department;
    private String schedule;
    private String room;
    private double passingGrade;

    public Course() {
        super();
        this.prerequisites = new ArrayList<>();
        this.enrolledStudentIds = new ArrayList<>();
        this.enrolled = 0;
        this.passingGrade = 50.0;
    }

    public Course(String id) {
        super(id);
        this.prerequisites = new ArrayList<>();
        this.enrolledStudentIds = new ArrayList<>();
        this.enrolled = 0;
        this.passingGrade = 50.0;
    }

    // Getters
    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public String getDescription() { return description; }
    public int getCredits() { return credits; }
    public String getInstructorId() { return instructorId; }
    public String getInstructorName() { return instructorName; }
    public int getCapacity() { return capacity; }
    public int getEnrolled() { return enrolled; }
    public CourseType getCourseType() { return courseType; }
    public Semester getSemester() { return semester; }
    public List<String> getPrerequisites() { return new ArrayList<>(prerequisites); }
    public List<String> getEnrolledStudentIds() { return new ArrayList<>(enrolledStudentIds); }
    public String getDepartment() { return department; }
    public String getSchedule() { return schedule; }
    public String getRoom() { return room; }
    public double getPassingGrade() { return passingGrade; }

    // Setters with validation
    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be empty");
        }
        this.courseCode = courseCode.toUpperCase().trim();
        touch();
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        this.courseName = courseName.trim();
        touch();
    }

    public void setDescription(String description) {
        this.description = description;
        touch();
    }

    public void setCredits(int credits) {
        if (credits < 1 || credits > 6) {
            throw new IllegalArgumentException("Credits must be between 1 and 6");
        }
        this.credits = credits;
        touch();
    }

    public void setInstructorId(String instructorId) {
        this.instructorId = instructorId;
        touch();
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
        touch();
    }

    public void setCapacity(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.capacity = capacity;
        touch();
    }

    public void setEnrolled(int enrolled) {
        if (enrolled < 0) {
            throw new IllegalArgumentException("Enrolled count cannot be negative");
        }
        this.enrolled = enrolled;
        touch();
    }

    public void setCourseType(CourseType courseType) {
        this.courseType = courseType;
        touch();
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
        touch();
    }

    public void setPrerequisites(List<String> prerequisites) {
        this.prerequisites = new ArrayList<>(prerequisites);
        touch();
    }

    public void setDepartment(String department) {
        this.department = department;
        touch();
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
        touch();
    }

    public void setRoom(String room) {
        this.room = room;
        touch();
    }

    public void setPassingGrade(double passingGrade) {
        if (passingGrade < 0 || passingGrade > 100) {
            throw new IllegalArgumentException("Passing grade must be between 0 and 100");
        }
        this.passingGrade = passingGrade;
        touch();
    }

    // Business methods
    public boolean isFull() {
        return enrolled >= capacity;
    }

    public int getAvailableSeats() {
        return capacity - enrolled;
    }

    public boolean hasPrerequisites() {
        return !prerequisites.isEmpty();
    }

    public boolean addPrerequisite(String courseCode) {
        if (!prerequisites.contains(courseCode)) {
            prerequisites.add(courseCode);
            touch();
            return true;
        }
        return false;
    }

    public boolean removePrerequisite(String courseCode) {
        boolean removed = prerequisites.remove(courseCode);
        if (removed) touch();
        return removed;
    }

    public boolean enrollStudent(String studentId) {
        if (isFull()) {
            return false;
        }
        if (!enrolledStudentIds.contains(studentId)) {
            enrolledStudentIds.add(studentId);
            enrolled++;
            touch();
            return true;
        }
        return false;
    }

    public boolean dropStudent(String studentId) {
        if (enrolledStudentIds.remove(studentId)) {
            enrolled--;
            touch();
            return true;
        }
        return false;
    }

    public boolean isStudentEnrolled(String studentId) {
        return enrolledStudentIds.contains(studentId);
    }

    public double getEnrollmentPercentage() {
        return capacity > 0 ? (enrolled * 100.0) / capacity : 0.0;
    }

    @Override
    public boolean validate() {
        return courseCode != null && !courseCode.trim().isEmpty() &&
                courseName != null && !courseName.trim().isEmpty() &&
                credits >= 1 && credits <= 6 &&
                capacity >= 1 &&
                enrolled >= 0 && enrolled <= capacity &&
                courseType != null &&
                semester != null &&
                passingGrade >= 0 && passingGrade <= 100;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course{");
        sb.append("code='").append(courseCode).append('\'');
        sb.append(", name='").append(courseName).append('\'');
        sb.append(", credits=").append(credits);
        sb.append(", instructor='").append(instructorName).append('\'');
        sb.append(", enrolled=").append(enrolled).append("/").append(capacity);
        sb.append(", type=").append(courseType);
        sb.append(", semester=").append(semester);
        sb.append(", prerequisites=").append(prerequisites.size());
        sb.append('}');
        return sb.toString();
    }

    /**
     * Prototype Pattern - Deep Clone
     * Creates a new course with same properties but new ID
     */
    @Override
    public Course clone() {
        Course cloned = (Course) super.clone();
        cloned.prerequisites = new ArrayList<>(this.prerequisites);
        cloned.enrolledStudentIds = new ArrayList<>();
        cloned.enrolled = 0;
        return cloned;
    }

    /**
     * Clone course for new semester
     * Keeps all properties but resets enrollment
     */
    public Course cloneForNewSemester(Semester newSemester) {
        Course newCourse = this.clone();
        newCourse.setSemester(newSemester);
        newCourse.setEnrolled(0);
        newCourse.enrolledStudentIds.clear();
        return newCourse;
    }

    /**
     * Clone course with modifications
     */
    public Course cloneWithModifications(String newInstructorId, String newInstructorName, String newSchedule) {
        Course newCourse = this.clone();
        newCourse.setInstructorId(newInstructorId);
        newCourse.setInstructorName(newInstructorName);
        newCourse.setSchedule(newSchedule);
        return newCourse;
    }


}