
package com.careerpilot.service;

import com.careerpilot.service.ApplicationStatusHistoryService;
import com.careerpilot.entity.ApplicationStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.careerpilot.entity.Application;
import com.careerpilot.entity.User;
import com.careerpilot.exception.ResourceNotFoundException;
import com.careerpilot.repository.ApplicationRepository;
import com.careerpilot.repository.UserRepository;

@Service
public class ApplicationService {
	
	@Autowired
	private ApplicationStatusHistoryService historyService;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private UserRepository userRepository;

    // Get logged-in user's email from JWT
    private String getLoggedInUserEmail() {
        return SecurityContextHolder.getContext()
                .getAuthentication().getName();
    }

    // Add Application
    public Application addApplication(Application application) {

        String email = getLoggedInUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!"));

        application.setUser(user);

        return applicationRepository.save(application);
    }

    // Get All Applications of logged-in user
    public List<Application> getAllApplications() {

        String email = getLoggedInUserEmail();

        return applicationRepository.findByUserEmail(email);
    }

    // Get Application by ID
    public Application getApplicationById(Long id) {

        String email = getLoggedInUserEmail();

        return applicationRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found!"));
    }

    // Update Application
    @Transactional
    public Application updateApplication(Long id, Application updatedApplication) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Application existingApplication = applicationRepository
                .findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        ApplicationStatus previousStatus = existingApplication.getStatus();

        existingApplication.setCompanyName(updatedApplication.getCompanyName());
        existingApplication.setJobTitle(updatedApplication.getJobTitle());
        existingApplication.setJobUrl(updatedApplication.getJobUrl());
        existingApplication.setLocation(updatedApplication.getLocation());
        existingApplication.setStatus(updatedApplication.getStatus());

        Application savedApplication = applicationRepository.save(existingApplication);

        if (previousStatus != updatedApplication.getStatus()) {

            historyService.saveHistory(
                    savedApplication,
                    previousStatus,
                    updatedApplication.getStatus()
            );
        }

        return savedApplication;
    }

    // Delete Application
    public void deleteApplication(Long id) {

        Application application = getApplicationById(id);

        applicationRepository.delete(application);
    }
    
    public List<Application> searchByCompanyName(String companyName) {

        String email = getLoggedInUserEmail();

        return applicationRepository
                .findByUserEmailAndCompanyNameContainingIgnoreCase(
                        email, companyName);
    }
    
    public List<Application> searchByJobTitle(String jobTitle) {

        String email = getLoggedInUserEmail();

        return applicationRepository
                .findByUserEmailAndJobTitleContainingIgnoreCase(
                        email, jobTitle);
    }
    
    public List<Application> filterByStatus(ApplicationStatus status) {

        String email = getLoggedInUserEmail();

        return applicationRepository.findByUserEmailAndStatus(email, status);
    }
    
    public Map<String, Long> getDashboardStatistics() {

        String email = getLoggedInUserEmail();

        Map<String, Long> statistics = new HashMap<>();

        statistics.put("totalApplications",
                applicationRepository.countByUserEmail(email));

        statistics.put("applied",
                applicationRepository.countByUserEmailAndStatus(email, ApplicationStatus.APPLIED));

        statistics.put("underReview",
                applicationRepository.countByUserEmailAndStatus(email, ApplicationStatus.UNDER_REVIEW));

        statistics.put("shortlisted",
                applicationRepository.countByUserEmailAndStatus(email, ApplicationStatus.SHORTLISTED));

        statistics.put("interview",
                applicationRepository.countByUserEmailAndStatus(email, ApplicationStatus.INTERVIEW));

        statistics.put("selected",
                applicationRepository.countByUserEmailAndStatus(email, ApplicationStatus.SELECTED));

        statistics.put("rejected",
                applicationRepository.countByUserEmailAndStatus(email, ApplicationStatus.REJECTED));

        statistics.put("offerReceived",
                applicationRepository.countByUserEmailAndStatus(email, ApplicationStatus.OFFER_RECEIVED));

        return statistics;
    }
}
