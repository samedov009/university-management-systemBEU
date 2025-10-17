package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Order obyekti
 * Demonstrates: Encapsulation, Validation, Cloneable
 * Məqsəd: Kitabxana və ya xidmətlər üçün sifarişlərin idarə olunması
 */
public class Order extends BaseEntity implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String studentId;      // Tələbə ID-si
    private String itemName;       // Sifariş olunan məhsul/kitab adı
    private int quantity;          // Miqdar
    private LocalDateTime orderDate; // Sifariş tarixi
    private boolean fulfilled;     // Tamamlanıb/Tamamlanmayıb

    public Order(String studentId, String itemName, int quantity) {
        super(UUID.randomUUID().toString());
        setStudentId(studentId);
        setItemName(itemName);
        setQuantity(quantity);
        this.orderDate = LocalDateTime.now();
        this.fulfilled = false;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public boolean isFulfilled() { return fulfilled; }

    // Setters with validation
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Tələbə ID-si boş ola bilməz");
        }
        this.studentId = studentId.trim();
        touch();
    }

    public void setItemName(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Məhsul adı boş ola bilməz");
        }
        this.itemName = itemName.trim();
        touch();
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Miqdar 0-dan böyük olmalıdır");
        }
        this.quantity = quantity;
        touch();
    }

    public void markAsFulfilled() {
        this.fulfilled = true;
        touch();
    }

    @Override
    public String toString() {
        return String.format("Order{id='%s', studentId='%s', item='%s', qty=%d, date=%s, fulfilled=%s}",
                getId(), studentId, itemName, quantity, orderDate, fulfilled);
    }

    @Override
    public Order clone() {
        return (Order) super.clone();
    }

    @Override
    public boolean validate() {
        return studentId != null && !studentId.isEmpty()
                && itemName != null && !itemName.isEmpty()
                && quantity > 0
                && orderDate != null;
    }
}
