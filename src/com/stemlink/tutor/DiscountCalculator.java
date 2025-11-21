package com.stemlink.tutor;

public class DiscountCalculator {

    public static final double FIRST_TIME_DISCOUNT = 0.20;
    public static final double BULK_BOOKING_DISCOUNT = 0.10;
    public static final double LOYALTY_DISCOUNT = 0.05;

    // First-time student
    public static double applyFirstTimeDiscount(double price) {
        return price - (price * FIRST_TIME_DISCOUNT);
    }

    // 3+ hours
    public static double applyBulkBookingDiscount(double price, int hours) {
        if (hours >= 3) {
            return price - (price * BULK_BOOKING_DISCOUNT);
        }
        return price;
    }

    // Loyalty discount (after 5 bookings)
    public static double applyLoyaltyDiscount(double price, int totalBookings) {
        if (totalBookings >= 5) {
            return price - (price * LOYALTY_DISCOUNT);
        }
        return price;
    }

    // Combined method
    public static double calculateFinalPrice(double basePrice, int hours, int totalBookings, boolean isFirstTime) {
        double finalPrice = basePrice;

        if (isFirstTime) {
            finalPrice = applyFirstTimeDiscount(finalPrice);
        }

        finalPrice = applyBulkBookingDiscount(finalPrice, hours);
        finalPrice = applyLoyaltyDiscount(finalPrice, totalBookings);

        return finalPrice;
    }
}

