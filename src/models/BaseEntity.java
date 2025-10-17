package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Base entity class for all domain models
 * Demonstrates: Abstraction, Generics foundation, Serializable
 * Purpose: Common functionality for all entities (ID, timestamps, equality)
 */
public abstract class BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    protected String id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;
    protected boolean isActive;

    /**
     * Default constructor - generates UUID
     */
    public BaseEntity() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.isActive = true;
    }

    /**
     * Constructor with custom ID
     */
    public BaseEntity(String id) {
        this.id = id;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.isActive = true;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Update the updatedAt timestamp
     * Call this before any update operation
     */
    public void touch() {
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Soft delete - marks as inactive
     */
    public void softDelete() {
        this.isActive = false;
        touch();
    }

    /**
     * Restore soft deleted entity
     */
    public void restore() {
        this.isActive = true;
        touch();
    }

    /**
     * Clone support (Prototype pattern foundation)
     */
    @Override
    public BaseEntity clone() {
        try {
            BaseEntity cloned = (BaseEntity) super.clone();
            cloned.id = UUID.randomUUID().toString(); // New ID for clone
            cloned.createdAt = LocalDateTime.now();
            cloned.updatedAt = LocalDateTime.now();
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }

    /**
     * Equals based on ID
     * Demonstrates: Proper equals implementation
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BaseEntity that = (BaseEntity) o;
        return Objects.equals(id, that.id);
    }

    /**
     * HashCode based on ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Abstract method - each entity must implement its own validation
     */
    public abstract boolean validate();

    /**
     * Abstract method - each entity provides its own string representation
     */
    @Override
    public abstract String toString();
}