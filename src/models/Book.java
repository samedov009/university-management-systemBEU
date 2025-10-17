package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Kitab obyekti
 * Demonstrates: Encapsulation, Validation, Cloneable
 * Məqsəd: Kitabxana kitablarını idarə etmək
 */
public class Book extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String title;          // Kitabın adı
    private String author;         // Müəllif
    private String isbn;           // ISBN kodu
    private LocalDateTime addedAt; // Kitabın əlavə olunduğu tarix
    private boolean isAvailable;   // Kitab mövcuddurmu
    private int totalCopies;       // Ümumi nüsxə sayı
    private int borrowedCopies;    // Kirayədə olan nüsxə sayı

    public Book(String title, String author, String isbn, int totalCopies) {
        super(UUID.randomUUID().toString());
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
        setTotalCopies(totalCopies);
        this.borrowedCopies = 0;
        this.addedAt = LocalDateTime.now();
        this.isAvailable = totalCopies > 0;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public LocalDateTime getAddedAt() { return addedAt; }
    public boolean isAvailable() { return isAvailable; }
    public int getTotalCopies() { return totalCopies; }
    public int getBorrowedCopies() { return borrowedCopies; }

    // Setters with validation
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Kitabın adı boş ola bilməz");
        }
        this.title = title.trim();
        touch();
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Müəllif adı boş ola bilməz");
        }
        this.author = author.trim();
        touch();
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN boş ola bilməz");
        }
        this.isbn = isbn.trim();
        touch();
    }

    public void setTotalCopies(int totalCopies) {
        if (totalCopies < 0) {
            throw new IllegalArgumentException("Ümumi nüsxə sayı mənfi ola bilməz");
        }
        this.totalCopies = totalCopies;
        updateAvailability();
        touch();
    }

    private void updateAvailability() {
        this.isAvailable = totalCopies - borrowedCopies > 0;
    }

    // Business logic
    public boolean borrowBook() {
        if (!isAvailable) {
            return false; // Kirayə verilə bilməz
        }
        borrowedCopies++;
        updateAvailability();
        touch();
        return true;
    }

    public boolean returnBook() {
        if (borrowedCopies <= 0) {
            return false;
        }
        borrowedCopies--;
        updateAvailability();
        touch();
        return true;
    }

    @Override
    public String toString() {
        return String.format("Kitab{id='%s', title='%s', author='%s', isbn='%s', mövcuddur=%s, borrowed=%d/%d}",
                getId(), title, author, isbn, isAvailable(), borrowedCopies, totalCopies);
    }

    @Override
    public Book clone() {
        Book cloned = (Book) super.clone();
        // LocalDateTime immutable olduğu üçün təhlükəsiz surətdə kopyalayırıq
        return cloned;
    }

    @Override
    public boolean validate() {
        return title != null && !title.isEmpty()
                && author != null && !author.isEmpty()
                && isbn != null && !isbn.isEmpty()
                && totalCopies >= 0
                && borrowedCopies >= 0
                && borrowedCopies <= totalCopies;
    }
}

