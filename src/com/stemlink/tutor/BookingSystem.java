package com.stemlink.tutor;

import com.stemlink.tutor.model.Booking;
import com.stemlink.tutor.model.Mentor;
import com.stemlink.tutor.model.Student;
import com.stemlink.tutor.model.Subject;
import com.stemlink.tutor.util.BookingValidator;
import com.stemlink.tutor.util.FeeCalculator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private static final List<Student> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System      ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        initializeSubjects();
        registerUsers();
        createBookings();
        displayStatistics();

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

    private static void initializeSubjects() {
        System.out.println("📚 Initializing subjects...");
        subjects.add(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        subjects.add(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        subjects.add(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        subjects.add(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        subjects.add(new Subject("DSA-01", "Data Structures", 48, "PROGRAMMING"));

        for (Subject s : subjects) {
            System.out.println("  ✅ Added: " + s);
        }
    }

    private static void registerUsers() {
        System.out.println("\n👥 Registering users...");
        Student a = new Student("Alice Johnson", "alice@email.com");
        Student b = new Student("Bob Smith", "bob@email.com");
        Student c = new Student("Carol White", "carol@email.com");
        students.add(a); students.add(b); students.add(c);

        System.out.println("  👨‍🎓 Student registered: " + a.getStudentId() + " - " + a.getName());
        System.out.println("  👨‍🎓 Student registered: " + b.getStudentId() + " - " + b.getName());
        System.out.println("  👨‍🎓 Student registered: " + c.getStudentId() + " - " + c.getName());

        Mentor m1 = new Mentor("Dr. Sarah Ahmed", "Java", 2000, 4.8);
        Mentor m2 = new Mentor("Prof. John Doe", "Spring Boot", 2500, 4.9);
        Mentor m3 = new Mentor("Ms. Emily Chen", "React", 1800, 4.7);
        mentors.add(m1); mentors.add(m2); mentors.add(m3);

        System.out.println("\n  👨‍🏫 Mentor registered: " + m1);
        System.out.println("  👨‍🏫 Mentor registered: " + m2);
        System.out.println("  👨‍🏫 Mentor registered: " + m3);
    }

    private static void createBookings() {
        System.out.println("\n📅 Creating bookings...");

        attemptBooking(students.get(0).getStudentId(), mentors.get(0).getMentorId(), "Core Java OOP",
                LocalDateTime.of(2025, 12, 20, 14, 0), 2);

        attemptBooking(students.get(1).getStudentId(), mentors.get(1).getMentorId(), "Spring Boot Basics",
                LocalDateTime.of(2025, 11, 18, 10, 0), 3);

        attemptBooking(students.get(0).getStudentId(), mentors.get(2).getMentorId(), "React Fundamentals",
                LocalDateTime.of(2025, 11, 15, 16, 0), 5); // invalid duration (5)

        // Another valid booking
        attemptBooking(students.get(2).getStudentId(), mentors.get(2).getMentorId(), "React Fundamentals",
                LocalDateTime.now().plusDays(4), 2);
    }

    private static void displayStatistics() {
        System.out.println("\n📊 System Statistics");
        System.out.println("═══════════════════════════════════════");
        int totalStudents = Student.getTotalStudents();
        int totalMentors = mentors.size();
        int totalSubjects = subjects.size();
        int totalBookings = bookings.size();

        double totalRevenue = 0;
        int sumDuration = 0;

        for (Booking b : bookings) {
            double base = FeeCalculator.calculateBaseFee("STANDARD", b.getDurationHours());
            double platform = FeeCalculator.calculatePlatformFee(base);
            totalRevenue += (base + platform);
            sumDuration += b.getDurationHours();
        }

        double avgDuration = totalBookings == 0 ? 0 : ((double) sumDuration / totalBookings);

        System.out.println("  Total Students: " + totalStudents);
        System.out.println("  Total Mentors: " + totalMentors);
        System.out.println("  Total Subjects: " + totalSubjects);
        System.out.println("  Total Bookings: " + totalBookings);
        System.out.println("  Total Revenue: LKR " + String.format("%.2f", totalRevenue));
        System.out.println("  Average Duration: " + String.format("%.1f", avgDuration) + " hours");
    }

    private static void attemptBooking(String studentId, String mentorId, String subject,
                                       LocalDateTime scheduledTime, int duration) {

        System.out.println("\n  Attempting booking:");
        System.out.println("    Student: " + studentId);
        System.out.println("    Mentor: " + mentorId);
        System.out.println("    Subject: " + subject);
        System.out.println("    Time: " + scheduledTime);
        System.out.println("    Duration: " + duration + " hours");

        if (!BookingValidator.isValidBookingTime(scheduledTime)) {
            System.out.println("    ❌ Invalid booking time (must be in future)");
            return;
        }

        if (!BookingValidator.isValidDuration(duration)) {
            System.out.println("    ❌ Invalid duration (must be 1-4 hours)");
            return;
        }

        Booking booking = new Booking(studentId, mentorId, subject, scheduledTime, duration);
        bookings.add(booking);

        double baseFee = FeeCalculator.calculateBaseFee("STANDARD", duration);
        double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
        double total = baseFee + platformFee;

        System.out.println("    ✅ Booking created: " + booking.getBookingId());
        System.out.println("    💰 Fees - Base: LKR " + baseFee +
                " | Platform: LKR " + platformFee +
                " | Total: LKR " + total);
    }
}

