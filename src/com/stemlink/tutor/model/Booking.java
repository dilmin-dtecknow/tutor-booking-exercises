package com.stemlink.tutor.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Booking {
    private final String bookingId, studentId, mentorId, subject, status;
    private final LocalDateTime scheduledTime, createdAt;
    private final int durationHours;

    private static int bookingCounter = 1;

    public Booking(String studentId, String mentorId, String subject,
                   LocalDateTime scheduledTime, int durationHours) {
        this.bookingId = String.format("BK-%03d", bookingCounter++);
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    public String getBookingDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("Booking ID: %s\nStudent: %s | Mentor: %s\nSubject: %s\nScheduled: %s\nDuration: %d hours\nStatus: %s\nCreated: %s",
                bookingId, studentId, mentorId, subject, scheduledTime.format(formatter), durationHours, status, createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Booking)) return false;
        Booking booking = (Booking) obj;

        return bookingId.equals(booking.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(bookingId);
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getMentorId() {
        return mentorId;
    }

    public String getSubject() {
        return subject;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public int getDurationHours() {
        return durationHours;
    }
}
