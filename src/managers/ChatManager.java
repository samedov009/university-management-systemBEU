package managers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ChatManager obyekti
 * Məqsəd: Çoxsəlahiyyətli mühitdə chat mesajlarını idarə etmək
 * Demonstrates: Multithreading, Synchronization, Thread-safe collections
 */
public class ChatManager {

    // Thread-safe mesaj siyahısı üçün Lock
    private final List<String> messages;
    private final ReentrantLock lock;

    public ChatManager() {
        this.messages = new ArrayList<>();
        this.lock = new ReentrantLock();
    }

    /**
     * Mesaj əlavə et
     * Thread-safe
     */
    public void addMessage(String message) {
        lock.lock();
        try {
            messages.add(message);
            System.out.println("Yeni mesaj əlavə olundu: " + message);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Bütün mesajları al
     * Thread-safe
     */
    public List<String> getMessages() {
        lock.lock();
        try {
            return new ArrayList<>(messages);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Son mesajı al
     * Thread-safe
     */
    public String getLastMessage() {
        lock.lock();
        try {
            if (messages.isEmpty()) return null;
            return messages.get(messages.size() - 1);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Mesajları təmizlə
     * Thread-safe
     */
    public void clearMessages() {
        lock.lock();
        try {
            messages.clear();
            System.out.println("Bütün mesajlar təmizləndi.");
        } finally {
            lock.unlock();
        }
    }

    /**
     * Mesajların sayını al
     */
    public int getMessageCount() {
        lock.lock();
        try {
            return messages.size();
        } finally {
            lock.unlock();
        }
    }
}

