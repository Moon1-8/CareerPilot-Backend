package com.careerpilot.repository;

import com.careerpilot.entity.ApplicationStatus;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerpilot.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUserEmail(String email);

    Optional<Application> findByIdAndUserEmail(Long id, String email);

    List<Application> findByUserEmailAndCompanyNameContainingIgnoreCase(
            String email, String companyName);


    List<Application> findByUserEmailAndJobTitleContainingIgnoreCase(
            String email, String jobTitle);
    
    List<Application> findByUserEmailAndStatus(
            String email, ApplicationStatus status);
    
    long countByUserEmail(String email);

    long countByUserEmailAndStatus(String email, ApplicationStatus status);
}
