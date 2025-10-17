package models;

import models.enums.StudentStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Student entity with Builder Pattern
 * Demonstrates: Builder pattern, Encapsulation, Validation
 * Purpose: Manage student information and enrollment
 */
public class Student extends BaseEntity {
    private static final long serialVersionUID = 1L;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String major;
    private int semester;
    private double gpa;
    private int totalCredits;
    private StudentStatus status;
    private List<String> enrolledCourseIds;
    private List<String> completedCourseIds;
    private String phoneNumber;
    private String address;

    // Private constructor - only Builder can create
    private Student(Builder builder) {
        super(builder.id);
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.password = builder.password;
        this.major = builder.major;
        this.semester = builder.semester;
        this.gpa = builder.gpa;
        this.totalCredits = builder.totalCredits;
        this.status = builder.status;
        this.enrolledCourseIds = new ArrayList<>(builder.enrolledCourseIds);
        this.completedCourseIds = new ArrayList<>(builder.completedCourseIds);
        this.phoneNumber = builder.phoneNumber;
        this.address = builder.address;
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getMajor() { return major; }
    public int getSemester() { return semester; }
    public double getGpa() { return gpa; }
    public int getTotalCredits() { return totalCredits; }
    public StudentStatus getStatus() { return status; }
    public List<String> getEnrolledCourseIds() { return new ArrayList<>(enrolledCourseIds); }
    public List<String> getCompletedCourseIds() { return new ArrayList<>(completedCourseIds); }
    public String getPhoneNumber() { return phoneNumber; }
    public String getAddress() { return address; }

    // Setters with validation
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        this.firstName = firstName.trim();
        touch();
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        this.lastName = lastName.trim();
        touch();
    }

    public void setEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email.toLowerCase().trim();
        touch();
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }
        this.password = password;
        touch();
    }

    public void setMajor(String major) {
        this.major = major;
        touch();
    }

    public void setSemester(int semester) {
        if (semester < 1 || semester > 12) {
            throw new IllegalArgumentException("Semester must be between 1 and 12");
        }
        this.semester = semester;
        touch();
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        this.gpa = gpa;
        touch();
    }

    public void setTotalCredits(int totalCredits) {
        if (totalCredits < 0) {
            throw new IllegalArgumentException("Total credits cannot be negative");
        }
        this.totalCredits = totalCredits;
        touch();
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
        touch();
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        touch();
    }

    public void setAddress(String address) {
        this.address = address;
        touch();
    }

    // Business methods
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void enrollCourse(String courseId) {
        if (!enrolledCourseIds.contains(courseId)) {
            enrolledCourseIds.add(courseId);
            touch();
        }
    }

    public void dropCourse(String courseId) {
        enrolledCourseIds.remove(courseId);
        touch();
    }

    public void completeCourse(String courseId) {
        if (enrolledCourseIds.remove(courseId)) {
            completedCourseIds.add(courseId);
            touch();
        }
    }

    public boolean isEnrolled(String courseId) {
        return enrolledCourseIds.contains(courseId);
    }

    public boolean hasCompleted(String courseId) {
        return completedCourseIds.contains(courseId);
    }

    public int getCurrentCourseCount() {
        return enrolledCourseIds.size();
    }

    public boolean canEnrollMore(int maxCourses) {
        return enrolledCourseIds.size() < maxCourses;
    }

    @Override
    public boolean validate() {
        return firstName != null && !firstName.trim().isEmpty() &&
                lastName != null && !lastName.trim().isEmpty() &&
                email != null && EMAIL_PATTERN.matcher(email).matches() &&
                password != null && password.length() >= 6 &&
                semester >= 1 && semester <= 12 &&
                gpa >= 0.0 && gpa <= 4.0 &&
                totalCredits >= 0 &&
                status != null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student{");
        sb.append("id='").append(id).append('\'');
        sb.append(", name='").append(getFullName()).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", major='").append(major).append('\'');
        sb.append(", semester=").append(semester);
        sb.append(", gpa=").append(String.format("%.2f", gpa));
        sb.append(", credits=").append(totalCredits);
        sb.append(", status=").append(status);
        sb.append(", enrolledCourses=").append(enrolledCourseIds.size());
        sb.append('}');
        return sb.toString();
    }

    @Override
    public Student clone() {
        Student cloned = (Student) super.clone();
        cloned.enrolledCourseIds = new ArrayList<>(this.enrolledCourseIds);
        cloned.completedCourseIds = new ArrayList<>(this.completedCourseIds);
        return cloned;
    }

    // Builder Pattern Implementation
    public static class Builder {
        private String id;
        private String firstName;
        private String lastName;
        private String email;
        private String password;
        private String major = "Undeclared";
        private int semester = 1;
        private double gpa = 0.0;
        private int totalCredits = 0;
        private StudentStatus status = StudentStatus.ACTIVE;
        private List<String> enrolledCourseIds = new ArrayList<>();
        private List<String> completedCourseIds = new ArrayList<>();
        private String phoneNumber;
        private String address;

        public Builder() {}

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder major(String major) {
            this.major = major;
            return this;
        }

        public Builder semester(int semester) {
            this.semester = semester;
            return this;
        }

        public Builder gpa(double gpa) {
            this.gpa = gpa;
            return this;
        }

        public Builder totalCredits(int totalCredits) {
            this.totalCredits = totalCredits;
            return this;
        }

        public Builder status(StudentStatus status) {
            this.status = status;
            return this;
        }

        public Builder enrolledCourseIds(List<String> enrolledCourseIds) {
            this.enrolledCourseIds = new ArrayList<>(enrolledCourseIds);
            return this;
        }

        public Builder completedCourseIds(List<String> completedCourseIds) {
            this.completedCourseIds = new ArrayList<>(completedCourseIds);
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Student build() {
            Student student = new Student(this);
            if (!student.validate()) {
                throw new IllegalStateException("Invalid student data");
            }
            return student;
        }
    }
}