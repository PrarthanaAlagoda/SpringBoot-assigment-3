package com.stemlink.tutor.model;

public class Student {

    private String studentId;
    private String name;
    private String email;

    private static int totalStudents = 0;
    private static int studentCounter = 1;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;

        studentId = String.format("STU-%03d", studentCounter);

        studentCounter++;
        totalStudents++;
    }
    public String getStudentId() {
        return studentId;
    }

    public String getDetails() {
        return studentId + ", " + name + ", " + email;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}
