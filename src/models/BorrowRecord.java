package models;

import models.enums.BookStatus;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

/**
 * BorrowRecord obyekti
 * Demonstrates: Encapsulation, Validation, Cloneable
 * Məqsəd: Kitabxana üçün kitabların təhvil alınma və qaytarılma qeydiyyatı
 */
public class BorrowRecord extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String studentId;      // Tələbə ID-si
    private String bookId;         // Kitab ID-si
    private LocalDate borrowDate;  // Təhvil alınma tarixi
    private LocalDate dueDate;     // Qaytarılma tarixi
    private LocalDate returnDate;  // Faktiki qaytarılma tarixi
    private BookStatus status;     // Kitabın vəziyyəti

    public BorrowRecord(String studentId, String bookId, LocalDate borrowDate, LocalDate dueDate, BookStatus status) {
        super(UUID.randomUUID().toString());
        setStudentId(studentId);
        setBookId(bookId);
        setBorrowDate(borrowDate);
        setDueDate(dueDate);
        setStatus(status);
        this.returnDate = null;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getBookId() { return bookId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public BookStatus getStatus() { return status; }

    // Setters with validation
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Tələbə ID-si boş ola bilməz");
        }
        this.studentId = studentId.trim();
        touch();
    }

    public void setBookId(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Kitab ID-si boş ola bilməz");
        }
        this.bookId = bookId.trim();
        touch();
    }

    public void setBorrowDate(LocalDate borrowDate) {
        if (borrowDate == null) {
            throw new IllegalArgumentException("Təhvil alınma tarixi boş ola bilməz");
        }
        this.borrowDate = borrowDate;
        touch();
    }

    public void setDueDate(LocalDate dueDate) {
        if (dueDate == null || dueDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException("Qaytarılma tarixi təhvil tarixindən əvvəl ola bilməz");
        }
        this.dueDate = dueDate;
        touch();
    }

    public void setReturnDate(LocalDate returnDate) {
        if (returnDate != null && returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException("Faktiki qaytarılma tarixi təhvil tarixindən əvvəl ola bilməz");
        }
        this.returnDate = returnDate;
        touch();
    }

    public void setStatus(BookStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Kitabın statusu boş ola bilməz");
        }
        this.status = status;
        touch();
    }

    // Business logic
    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(dueDate);
    }

    @Override
    public String toString() {
        return String.format("BorrowRecord{id='%s', studentId='%s', bookId='%s', borrowDate=%s, dueDate=%s, returnDate=%s, status=%s}",
                getId(), studentId, bookId, borrowDate, dueDate, returnDate, status);
    }

    @Override
    public BorrowRecord clone() {
        return (BorrowRecord) super.clone();
    }

    @Override
    public boolean validate() {
        return studentId != null && !studentId.isEmpty()
                && bookId != null && !bookId.isEmpty()
                && borrowDate != null
                && dueDate != null && !dueDate.isBefore(borrowDate)
                && status != null;
    }
}
