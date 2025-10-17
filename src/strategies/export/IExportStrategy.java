package strategies.export;

import models.Student;
import java.util.List;

/**
 * Export strategiyası interfeysi
 * Müxtəlif formatlarda (PDF, CSV, JSON) export etmək üçün istifadə olunur.
 */
public interface IExportStrategy {
    /**
     * Verilən student siyahısını seçilmiş formatda export edir.
     * @param students export olunacaq studentlər
     * @return export edilmiş data string (və ya fayl adı)
     */
    String export(List<Student> students);
}
