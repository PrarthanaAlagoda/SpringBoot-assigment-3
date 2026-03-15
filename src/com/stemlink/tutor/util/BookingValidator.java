package com.stemlink.tutor.util;

import java.time.LocalDateTime;

public class BookingValidator {

    private BookingValidator() {}

    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime.isAfter(LocalDateTime.now());
    }

    public static boolean isValidDuration(int hours) {
        return hours >= 1 && hours <= 4;
    }

    public static boolean isSlotAvailable(
            LocalDateTime newStart,
            LocalDateTime newEnd,
            LocalDateTime existingStart,
            LocalDateTime existingEnd
    ) {
        return !(newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart));
    }
}
