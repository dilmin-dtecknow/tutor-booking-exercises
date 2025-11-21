package com.stemlink.tutor;

import com.stemlink.tutor.model.Booking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Exercise3 {
    public static void main(String[] args) {
        // Create a booking
        Booking booking1 = new Booking(
                "STU-001",
                "MEN-005",
                "Core Java OOP",
                LocalDateTime.of(2025, 11, 20, 14, 0),
                2
        );

        System.out.println("Original Booking:");
        System.out.println(booking1.getBookingDetails());

        // Try to "modify" - must create new object
        Booking booking2 = new Booking(
                booking1.getStudentId(),
                booking1.getMentorId(),
                booking1.getSubject(),
                LocalDateTime.of(2025, 11, 21, 14, 0), // Changed date
                3 // Changed duration
        );

        System.out.println("\n'Modified' Booking (new object):");
        System.out.println(booking2.getBookingDetails());

        // Demonstrate immutability
        System.out.println("\nAre they the same object? " + (booking1 == booking2));
        System.out.println("Original booking unchanged? " +
                (booking1.getDurationHours() == 2));
    }
}

//class Booking {
//    private final String bookingId, studentId, mentorId, subject, status;
//    private final LocalDateTime scheduledTime, createdAt;
//    private final int durationHours;
//
//    private static int bookingCounter = 1;
//
//    public Booking(String studentId, String mentorId, String subject,
//                   LocalDateTime scheduledTime, int durationHours) {
//        this.bookingId = String.format("BK-%03d", bookingCounter++);
//        this.studentId = studentId;
//        this.mentorId = mentorId;
//        this.subject = subject;
//        this.scheduledTime = scheduledTime;
//        this.durationHours = durationHours;
//        this.createdAt = LocalDateTime.now();
//        this.status = "PENDING";
//    }
//
//    public String getBookingDetails() {
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        return String.format("Booking ID: %s\nStudent: %s | Mentor: %s\nSubject: %s\nScheduled: %s\nDuration: %d hours\nStatus: %s\nCreated: %s",
//                bookingId, studentId, mentorId, subject, scheduledTime.format(formatter), durationHours, status, createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//    }
//
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) return true;
//        if (!(obj instanceof com.stemlink.tutor.model.Booking)) return false;
//        com.stemlink.tutor.model.Booking booking = (com.stemlink.tutor.model.Booking) obj;
//
//        return bookingId.equals(booking.bookingId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hashCode(bookingId);
//    }
//
//    public String getBookingId() {
//        return bookingId;
//    }
//
//    public String getStudentId() {
//        return studentId;
//    }
//
//    public String getMentorId() {
//        return mentorId;
//    }
//
//    public String getSubject() {
//        return subject;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public LocalDateTime getScheduledTime() {
//        return scheduledTime;
//    }
//
//    public LocalDateTime getCreatedAt() {
//        return createdAt;
//    }
//
//    public int getDurationHours() {
//        return durationHours;
//    }
//}

