package managers;

import java.util.List;

/**
 * ExportManager - məlumatların müxtəlif formatlarda ixracını idarə edir
 * Demonstrates: Strategy Pattern
 */
public class ExportManager<T> {

    // Strategy interfeysi
    public interface ExportStrategy<T> {
        String export(List<T> data);
    }

    private ExportStrategy<T> strategy;

    public ExportManager(ExportStrategy<T> strategy) {
        this.strategy = strategy;
    }

    /**
     * Strategy dəyişdir
     */
    public void setStrategy(ExportStrategy<T> strategy) {
        this.strategy = strategy;
    }

    /**
     * Məlumatları ixrac et
     */
    public String export(List<T> data) {
        if (strategy == null) {
            throw new IllegalStateException("Ixrac strategiyası təyin edilməyib");
        }
        return strategy.export(data);
    }

    /**
     * CSV üçün nümunə strategiya
     */
    public static class CsvExportStrategy<T> implements ExportStrategy<T> {
        @Override
        public String export(List<T> data) {
            StringBuilder sb = new StringBuilder();
            for (T item : data) {
                sb.append(item.toString()).append(",");
            }
            // Sonda vergülü sil
            if (sb.length() > 0) sb.setLength(sb.length() - 1);
            return sb.toString();
        }
    }

    /**
     * JSON üçün nümunə strategiya
     */
    public static class JsonExportStrategy<T> implements ExportStrategy<T> {
        @Override
        public String export(List<T> data) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (T item : data) {
                sb.append("\"").append(item.toString()).append("\"").append(",");
            }
            if (sb.length() > 1) sb.setLength(sb.length() - 1);
            sb.append("]");
            return sb.toString();
        }
    }
}

