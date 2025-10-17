package models.enums;

/**
 * Export file formats
 * Demonstrates: Enum with file extensions and MIME types
 */
public enum ExportFormat {
    PDF("PDF", ".pdf", "application/pdf", "Adobe PDF Document", true),
    CSV("CSV", ".csv", "text/csv", "Comma-Separated Values", false),
    JSON("JSON", ".json", "application/json", "JavaScript Object Notation", false),
    TXT("TXT", ".txt", "text/plain", "Plain Text", false),
    XML("XML", ".xml", "application/xml", "Extensible Markup Language", false);

    private final String name;
    private final String extension;
    private final String mimeType;
    private final String description;
    private final boolean requiresFormatting;

    ExportFormat(String name, String extension, String mimeType, String description, boolean requiresFormatting) {
        this.name = name;
        this.extension = extension;
        this.mimeType = mimeType;
        this.description = description;
        this.requiresFormatting = requiresFormatting;
    }

    public String getName() {
        return name;
    }

    public String getExtension() {
        return extension;
    }

    public String getMimeType() {
        return mimeType;
    }

    public String getDescription() {
        return description;
    }

    public boolean requiresFormatting() {
        return requiresFormatting;
    }

    /**
     * Get format by file extension
     */
    public static ExportFormat fromExtension(String extension) {
        if (extension == null || extension.isEmpty()) {
            throw new IllegalArgumentException("Extension cannot be null or empty");
        }

        String ext = extension.startsWith(".") ? extension : "." + extension;

        for (ExportFormat format : values()) {
            if (format.extension.equalsIgnoreCase(ext)) {
                return format;
            }
        }
        throw new IllegalArgumentException("Unknown extension: " + extension);
    }

    /**
     * Build full filename with extension
     */
    public String buildFilename(String baseName) {
        if (baseName == null || baseName.isEmpty()) {
            throw new IllegalArgumentException("Base name cannot be null or empty");
        }

        // Remove existing extension if present
        String cleanName = baseName;
        int lastDot = baseName.lastIndexOf('.');
        if (lastDot > 0) {
            cleanName = baseName.substring(0, lastDot);
        }

        return cleanName + extension;
    }

    /**
     * Check if format supports pretty printing
     */
    public boolean supportsPrettyPrint() {
        return this == JSON || this == XML;
    }

    /**
     * Check if format is human-readable
     */
    public boolean isHumanReadable() {
        return this != PDF; // All except PDF are text-based
    }

    /**
     * Check if format is suitable for data exchange
     */
    public boolean isSuitableForDataExchange() {
        return this == JSON || this == XML || this == CSV;
    }

    /**
     * Get estimated file size multiplier (compared to raw data)
     */
    public double getFileSizeMultiplier() {
        switch (this) {
            case PDF: return 2.5;  // PDFs are larger due to formatting
            case CSV: return 1.2;  // Minimal overhead
            case JSON: return 1.5; // Some overhead from structure
            case TXT: return 1.0;  // Smallest
            case XML: return 2.0;  // Verbose tags
            default: return 1.0;
        }
    }

    /**
     * Get file icon for UI
     */
    public String getIcon() {
        switch (this) {
            case PDF: return "📄";
            case CSV: return "📊";
            case JSON: return "📋";
            case TXT: return "📝";
            case XML: return "🗂️";
            default: return "📁";
        }
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s)", getIcon(), name, description);
    }
}