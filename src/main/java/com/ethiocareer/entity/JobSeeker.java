package com.ethiocareer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "job_seekers")
public class JobSeeker extends User {

    private String education;
    private String experience;
    private String location;

    public JobSeeker() {
        super();
    }

    public JobSeeker(String email, String fullName, String password,
                     String education, String experience, String location) {
        super(email, fullName, password);
        this.education = education;
        this.experience = experience;
        this.location = location;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}


