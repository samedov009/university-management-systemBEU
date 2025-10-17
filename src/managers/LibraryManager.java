package managers;

import models.Book;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * LibraryManager
 * Demonstrates: Manager pattern, Thread-safe
 * Məqsəd: Kitabxana kitablarını idarə etmək
 */
public class LibraryManager {

    private final Map<String, Book> books;

    public LibraryManager() {
        this.books = new ConcurrentHashMap<>();
    }

    // Yeni kitab əlavə et
    public void addBook(Book book) {
        if (book == null || !book.validate()) {
            throw new IllegalArgumentException("Invalid book");
        }
        books.put(book.getId(), book);
    }

    // Kitabı sil (soft delete)
    public void removeBook(String bookId) {
        Book book = books.get(bookId);
        if (book != null) {
            book.softDelete();
        }
    }

    // Kitabı ID ilə tap
    public Book getBookById(String bookId) {
        return books.get(bookId);
    }

    // Kitab mövcuddurmu yoxla
    public boolean isAvailable(String bookId) {
        Book book = books.get(bookId);
        return book != null && book.isActive() && book.isAvailable();
    }

    // Kitabı kirayə götür
    public boolean borrowBook(String bookId) {
        Book book = books.get(bookId);
        if (book != null && book.isActive() && book.borrowBook()) {
            return true;
        }
        return false;
    }

    // Kitabı qaytar
    public boolean returnBook(String bookId) {
        Book book = books.get(bookId);
        if (book != null && book.isActive() && book.returnBook()) {
            return true;
        }
        return false;
    }

    // Bütün aktiv kitabları almaq
    public List<Book> getAllBooks() {
        return books.values().stream()
                .filter(Book::isActive)
                .collect(Collectors.toList());
    }

    // Kitab adına görə axtarış
    public List<Book> searchByTitle(String title) {
        if (title == null || title.trim().isEmpty()) return Collections.emptyList();
        String lowerTitle = title.toLowerCase();
        return books.values().stream()
                .filter(b -> b.isActive() && b.getTitle().toLowerCase().contains(lowerTitle))
                .collect(Collectors.toList());
    }

    // Müəllifə görə axtarış
    public List<Book> searchByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) return Collections.emptyList();
        String lowerAuthor = author.toLowerCase();
        return books.values().stream()
                .filter(b -> b.isActive() && b.getAuthor().toLowerCase().contains(lowerAuthor))
                .collect(Collectors.toList());
    }

    // Statistik məlumatlar
    public long countAvailableBooks() {
        return books.values().stream().filter(b -> b.isActive() && b.isAvailable()).count();
    }

    public long countBorrowedBooks() {
        return books.values().stream().filter(b -> b.isActive() && b.getBorrowedCopies() > 0).count();
    }

    public long countTotalBooks() {
        return books.values().stream().filter(Book::isActive).count();
    }

}
