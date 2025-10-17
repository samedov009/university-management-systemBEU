package factories;

import models.Student;
import models.enums.StudentStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * StudentFactory
 * Məqsəd: Student obyektlərini standart, təhlükəsiz və asan şəkildə yaratmaq.
 * Nümunə: Factory Pattern + Builder Pattern (inteqrasiya)
 * Şərhlər: Azərbaycan dilində
 */
public class StudentFactory {

    private StudentFactory() {
        // Utility class — instansiya yaradılmasına ehtiyac yoxdur
    }

    /**
     * Default (boş) tələbə yaradır.
     */
    public static Student createDefaultStudent() {
        return new Student.Builder()
                .id(generateId())
                .firstName("Naməlum")
                .lastName("Tələbə")
                .email("unknown@student.edu")
                .password("123456")
                .major("Müəyyən olunmayıb")
                .semester(1)
                .gpa(0.0)
                .totalCredits(0)
                .status(StudentStatus.ACTIVE)
                .enrolledCourseIds(new ArrayList<>())
                .completedCourseIds(new ArrayList<>())
                .build();
    }

    /**
     * Əsas məlumatlarla tələbə yaradır.
     * @param firstName ad
     * @param lastName soyad
     * @param email e-poçt
     * @param password şifrə
     */
    public static Student createBasicStudent(String firstName, String lastName, String email, String password) {
        return new Student.Builder()
                .id(generateId())
                .firstName(validate(firstName, "Ad"))
                .lastName(validate(lastName, "Soyad"))
                .email(validateEmail(email))
                .password(validatePassword(password))
                .major("Ümumi ixtisas")
                .semester(1)
                .status(StudentStatus.ACTIVE)
                .build();
    }

    /**
     * Tam məlumatlı tələbə yaradır.
     */
    public static Student createFullStudent(
            String firstName,
            String lastName,
            String email,
            String password,
            String major,
            int semester,
            double gpa,
            int totalCredits,
            StudentStatus status,
            List<String> enrolledCourses,
            List<String> completedCourses,
            String phoneNumber,
            String address
    ) {
        return new Student.Builder()
                .id(generateId())
                .firstName(validate(firstName, "Ad"))
                .lastName(validate(lastName, "Soyad"))
                .email(validateEmail(email))
                .password(validatePassword(password))
                .major(major != null ? major : "Naməlum ixtisas")
                .semester(semester)
                .gpa(gpa)
                .totalCredits(totalCredits)
                .status(status != null ? status : StudentStatus.ACTIVE)
                .enrolledCourseIds(enrolledCourses != null ? enrolledCourses : new ArrayList<>())
                .completedCourseIds(completedCourses != null ? completedCourses : new ArrayList<>())
                .phoneNumber(phoneNumber)
                .address(address)
                .build();
    }

    /**
     * Tələbə ID-si üçün unikal dəyər yaradır.
     */
    private static String generateId() {
        return "STU-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    /**
     * Ad və soyad yoxlanışı.
     */
    private static String validate(String value, String fieldName) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException(fieldName + " boş ola bilməz!");
        return value.trim();
    }

    /**
     * E-poçt formatının yoxlanması.
     */
    private static String validateEmail(String email) {
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Düzgün e-poçt formatı daxil edin!");
        return email.trim().toLowerCase();
    }

    /**
     * Şifrənin minimal uzunluğunun yoxlanması.
     */
    private static String validatePassword(String password) {
        if (password == null || password.length() < 6)
            throw new IllegalArgumentException("Şifrə ən azı 6 simvoldan ibarət olmalıdır!");
        return password;
    }
}
