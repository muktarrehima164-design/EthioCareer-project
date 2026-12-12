package com.ethiocareer.service;

import com.ethiocareer.entity.Application;
import com.ethiocareer.entity.ApplicationStatus;
import com.ethiocareer.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application updateApplicationStatus(
            Integer applicationId,
            ApplicationStatus status) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        application.setApplicationStatus(status);

        return applicationRepository.save(application);
    }
}