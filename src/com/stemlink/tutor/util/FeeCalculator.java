package com.stemlink.tutor.util;

public class FeeCalculator {

    private static final double STANDARD_RATE = 1500.0;
    private static final double URGENT_RATE = 2500.0;
    private static final double GROUP_RATE = 1200.0;
    private static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    public static double calculateBaseFee(String bookingType, int hours) {

        double rate;

        switch (bookingType) {
            case "STANDARD":
                rate = STANDARD_RATE;
                break;
            case "URGENT":
                rate = URGENT_RATE;
                break;
            case "GROUP":
                rate = GROUP_RATE;
                break;
            default:
                rate = STANDARD_RATE;
        }

        return rate * hours;
    }

    public static double calculatePlatformFee(double baseFee) {
        return baseFee * PLATFORM_FEE_PERCENTAGE;
    }

    public static double calculateTotal(String bookingType, int hours) {

        double baseFee = calculateBaseFee(bookingType, hours);
        double platformFee = calculatePlatformFee(baseFee);

        return baseFee + platformFee;
    }
}
