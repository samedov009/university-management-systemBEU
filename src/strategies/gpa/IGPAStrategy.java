package strategies.gpa;

import models.Student;

/**
 * GPA hesablanması üçün strategiya interfeysi.
 * Demonstrates: Strategy Design Pattern
 * Fərqli GPA hesablanma üsullarını (məsələn, adi və ya çəkili GPA) həyata keçirmək üçün istifadə olunur.
 */
public interface IGPAStrategy {

    /**
     * Verilmiş tələbənin GPA-sını hesablayır.
     * @param student GPA hesablanacaq tələbə
     * @return tələbənin GPA dəyəri (0.0 - 4.0 arası)
     */
    double calculateGPA(Student student);
}
