package com.careerpilot.controller;
import org.springframework.http.ResponseEntity;

import com.careerpilot.entity.ApplicationStatusHistory;
import com.careerpilot.service.ApplicationStatusHistoryService;

import org.springframework.web.bind.annotation.RequestParam;
import com.careerpilot.entity.ApplicationStatus;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.careerpilot.entity.Application;
import com.careerpilot.service.ApplicationService;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
	
	@Autowired
	private ApplicationStatusHistoryService historyService;

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/add")
    public Application addApplication(@RequestBody Application application) {
        return applicationService.addApplication(application);
    }

    @GetMapping("/all")
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @GetMapping("/{id}")
    public Application getApplicationById(@PathVariable Long id) {
        return applicationService.getApplicationById(id);
    }

    @PutMapping("/{id}")
    public Application updateApplication(
            @PathVariable Long id,
            @RequestBody Application application) {

        return applicationService.updateApplication(id, application);
    }

    @DeleteMapping("/{id}")
    public String deleteApplication(@PathVariable Long id) {
        applicationService.deleteApplication(id);
        return "Application deleted successfully!";
    }
    
    @GetMapping("/search")
    public List<Application> searchByCompanyName(
            @RequestParam String companyName) {

        return applicationService.searchByCompanyName(companyName);
    }
    
    @GetMapping("/search/job-title")
    public List<Application> searchByJobTitle(
            @RequestParam String jobTitle) {

        return applicationService.searchByJobTitle(jobTitle);
    }
    
    @GetMapping("/filter/status")
    public List<Application> filterByStatus(
            @RequestParam ApplicationStatus status) {

        return applicationService.filterByStatus(status);
    }
    
    @GetMapping("/dashboard")
    public Map<String, Long> getDashboardStatistics() {
        return applicationService.getDashboardStatistics();
    }
    
    @GetMapping("/{id}/history")
    public ResponseEntity<List<ApplicationStatusHistory>> getApplicationHistory(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                historyService.getHistory(id));
    }
    
    
}
