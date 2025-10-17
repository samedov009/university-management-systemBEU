package strategies.export;

import managers.ExportManager;
import java.util.List;

/**
 * PDF formatında export üçün strategy (sadə demo)
 * Real layihədə PDF kitabxanası (iText / PDFBox) ilə əsl PDF faylı yaradıla bilər.
 */
public class PDFExportStrategy<T> implements ExportManager.ExportStrategy<T> {

    @Override
    public String export(List<T> data) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== PDF Export =====\n\n");

        for (T item : data) {
            sb.append(item.toString()).append("\n");
        }

        sb.append("\n===== End of PDF =====");
        return sb.toString();
    }
}
