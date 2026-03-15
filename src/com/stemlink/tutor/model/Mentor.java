package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public class Mentor {

    private final String mentorId;
    private final String name;
    private final String specialization;
    private final double hourlyRate;
    private double rating = 5.0;

    public Mentor(String name, String specialization, double hourlyRate, double rating) {
        this.mentorId = IdGenerator.generateMentorId();
        this.name = name;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.rating = rating;
    }
    public String getDetails() {
        return "Name: " + name +
                ", Specialization: " + specialization +
                ", Hourly Rate: " + hourlyRate +
                ", Rating: " + rating;
    }

    public String getMentorId() {
        return mentorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getRating() {
        return rating;
    }
}
