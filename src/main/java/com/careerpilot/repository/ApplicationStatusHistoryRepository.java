package com.careerpilot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerpilot.entity.ApplicationStatusHistory;

public interface ApplicationStatusHistoryRepository
        extends JpaRepository<ApplicationStatusHistory, Long> {

    List<ApplicationStatusHistory> findByApplicationIdAndApplicationUserEmailOrderByChangedAtDesc(
            Long applicationId, String email);
}