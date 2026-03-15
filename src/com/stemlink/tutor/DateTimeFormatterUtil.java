package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatterUtil {

    private static final DateTimeFormatter STANDARD =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final DateTimeFormatter LONG =
            DateTimeFormatter.ofPattern("MMMM d, yyyy");

    private static final DateTimeFormatter TIME =
            DateTimeFormatter.ofPattern("h:mm a");

    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime.format(STANDARD);
    }

    public static String formatDateLong(LocalDateTime dateTime) {
        return dateTime.format(LONG);
    }

    public static String formatTime(LocalDateTime dateTime) {
        return dateTime.format(TIME);
    }
}
