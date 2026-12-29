package com.careerpilot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.careerpilot.entity.Application;
import com.careerpilot.entity.ApplicationStatus;
import com.careerpilot.entity.ApplicationStatusHistory;
import com.careerpilot.repository.ApplicationStatusHistoryRepository;

@Service
public class ApplicationStatusHistoryService {

    @Autowired
    private ApplicationStatusHistoryRepository historyRepository;

    // Save Application Status History
    public void saveHistory(Application application,
                            ApplicationStatus previousStatus,
                            ApplicationStatus newStatus) {

        ApplicationStatusHistory history = new ApplicationStatusHistory();

        history.setApplication(application);
        history.setPreviousStatus(previousStatus);
        history.setNewStatus(newStatus);

        historyRepository.save(history);
    }

    // Get History By Application ID and email
    public List<ApplicationStatusHistory> getHistory(Long applicationId) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return historyRepository
                .findByApplicationIdAndApplicationUserEmailOrderByChangedAtDesc(
                        applicationId, email);
    }
}