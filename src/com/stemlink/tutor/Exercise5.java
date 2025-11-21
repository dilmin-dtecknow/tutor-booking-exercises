package com.stemlink.tutor;

public class Exercise5 {
    public static void main(String[] args) {
        System.out.println("\n----------------Bonus Challenge ---------------------------------");
        //----------------Bonus Challenge ---------------------------------
        MentorSchedule schedule = new MentorSchedule();
        schedule.addSlot("10-11 AM");
        schedule.addSlot("2-3 PM");

        String requestedSlot = "10-11 AM";

        System.out.println("Slot available? " + schedule.isSlotAvailable(requestedSlot));

        double finalAmount = DiscountCalculator.calculateFinalPrice(
                5000,   // base price
                3,      // hours
                6,      // past bookings
                true    // first time student
        );

        System.out.println("Final Price after discounts = " + finalAmount);
    }
}
