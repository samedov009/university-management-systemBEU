package utils;

import java.time.LocalDateTime;

public class LoggerUtil {

    public static void log(String message) {
        System.out.println("[" + DateTimeUtil.format(LocalDateTime.now()) + "] " + message);
    }
}

