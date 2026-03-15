package com.stemlink.tutor;

import com.stemlink.tutor.model.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private static final List<Student> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   STEM Link Tutor Booking System");
        System.out.println("=================================");

        initializeSubjects();
        registerUsers();
        createBookings();
        displayStatistics();
    }

    private static void initializeSubjects() {

        System.out.println("\nInitializing subjects...");

        subjects.add(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        subjects.add(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        subjects.add(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        subjects.add(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        subjects.add(new Subject("DSA-01", "Data Structures", 48, "PROGRAMMING"));

        for (Subject s : subjects) {
            System.out.println("Added: " + s);
        }
    }

    private static void registerUsers() {

        System.out.println("\nRegistering users...");

        students.add(new Student("Alice Johnson", "alice@email.com"));
        students.add(new Student("Bob Smith", "bob@email.com"));
        students.add(new Student("Carol White", "carol@email.com"));

        for (Student s : students) {
            System.out.println("Student registered: " + s.getDetails());
        }

        mentors.add(new Mentor("Dr. Sarah Ahmed", "Java", 2000, 4.8));
        mentors.add(new Mentor("Prof. John Doe", "Spring Boot", 2500, 4.9));
        mentors.add(new Mentor("Ms. Emily Chen", "React", 1800, 4.7));

        for (Mentor m : mentors) {
            System.out.println("Mentor registered: " + m.getDetails());
        }
    }

    private static void createBookings() {

        System.out.println("\nCreating bookings...");

        attemptBooking(
                students.get(0).getStudentId(),
                mentors.get(0).getMentorId(),
                "Core Java OOP",
                LocalDateTime.now().plusDays(2),
                2
        );

        attemptBooking(
                students.get(1).getStudentId(),
                mentors.get(1).getMentorId(),
                "Spring Boot Basics",
                LocalDateTime.now().plusDays(3),
                3
        );
    }

    private static void displayStatistics() {

        System.out.println("\nSystem Statistics");
        System.out.println("-----------------------------");

        System.out.println("Total Students: " + students.size());
        System.out.println("Total Mentors: " + mentors.size());
        System.out.println("Total Subjects: " + subjects.size());
        System.out.println("Total Bookings: " + bookings.size());

        double totalRevenue = 0;
        int totalDuration = 0;

        for (Booking b : bookings) {
            totalRevenue += b.getDurationHours() * 1500;   // hourly rate
            totalDuration += b.getDurationHours();
        }

        double averageDuration = (double) totalDuration / bookings.size();

        System.out.println("Total Revenue: LKR " + String.format("%,.2f", totalRevenue));
        System.out.println("Average Duration: " + averageDuration + " hours");
    }
    private static void attemptBooking(
            String studentId,
            String mentorId,
            String subject,
            LocalDateTime scheduledTime,
            int duration
    ) {

        System.out.println("\nAttempting booking:");
        System.out.println("Student: " + studentId);
        System.out.println("Mentor: " + mentorId);
        System.out.println("Subject: " + subject);
        System.out.println("Time: " + scheduledTime);
        System.out.println("Duration: " + duration + " hours");

        if (duration < 1 || duration > 4) {
            System.out.println("❌ Invalid duration (must be 1-4 hours)");
            return;
        }

        Booking booking = new Booking(studentId, mentorId, subject, scheduledTime, duration);

        bookings.add(booking);

        System.out.println("✅ Booking created: " + booking.getBookingId());
    }
}