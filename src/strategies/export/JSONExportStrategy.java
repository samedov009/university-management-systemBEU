package strategies.export;

import managers.ExportManager;
import java.util.List;

/**
 * JSON formatında export üçün strategy (sadə, dependency-free)
 */
public class JSONExportStrategy<T> implements ExportManager.ExportStrategy<T> {

    @Override
    public String export(List<T> data) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for (int i = 0; i < data.size(); i++) {
            T item = data.get(i);
            sb.append("  \"").append(item.toString()).append("\"");
            if (i < data.size() - 1) sb.append(",");
            sb.append("\n");
        }

        sb.append("]");
        return sb.toString();
    }
}
