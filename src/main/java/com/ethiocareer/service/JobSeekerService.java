package com.ethiocareer.service;

import com.ethiocareer.entity.JobSeeker;
import com.ethiocareer.repository.JobSeekerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobSeekerService {

    private final JobSeekerRepository jobSeekerRepository;

    public JobSeekerService(JobSeekerRepository jobSeekerRepository) {
        this.jobSeekerRepository = jobSeekerRepository;
    }

    public JobSeeker createProfile(JobSeeker jobSeeker) {
        return jobSeekerRepository.save(jobSeeker);
    }

    public List<JobSeeker> getAllJobSeekers() {
        return jobSeekerRepository.findAll();
    }

    public JobSeeker getJobSeekerById(Integer userId) {
        return jobSeekerRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("Job seeker not found"));
    }

    public JobSeeker updateProfile(Integer userId, JobSeeker updatedJobSeeker) {
        JobSeeker jobSeeker = getJobSeekerById(userId);

        jobSeeker.setFullName(updatedJobSeeker.getFullName());
        jobSeeker.setEmail(updatedJobSeeker.getEmail());
        jobSeeker.setEducation(updatedJobSeeker.getEducation());
        jobSeeker.setExperience(updatedJobSeeker.getExperience());
        jobSeeker.setLocation(updatedJobSeeker.getLocation());

        return jobSeekerRepository.save(jobSeeker);
    }

    public void deleteProfile(Integer userId) {
        jobSeekerRepository.deleteById(userId);
    }
}

