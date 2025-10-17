package utils;

public class StringUtil {

    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    public static String join(String delimiter, String... parts) {
        return String.join(delimiter, parts);
    }
}
