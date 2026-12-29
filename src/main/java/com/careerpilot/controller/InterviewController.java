package com.careerpilot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.careerpilot.entity.Interview;
import com.careerpilot.service.InterviewService;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @PostMapping("/add")
    public ResponseEntity<Interview> addInterview(
            @RequestBody Interview interview) {

        Interview savedInterview = interviewService.addInterview(interview);

        return ResponseEntity.ok(savedInterview);
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<Interview>> getAllInterviews() {

        return ResponseEntity.ok(interviewService.getAllInterviews());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Interview> getInterviewById(@PathVariable Long id) {

        return ResponseEntity.ok(interviewService.getInterviewById(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Interview> updateInterview(
            @PathVariable Long id,
            @RequestBody Interview interview) {

        return ResponseEntity.ok(
                interviewService.updateInterview(id, interview));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInterview(@PathVariable Long id) {

        String message = interviewService.deleteInterview(id);

        return ResponseEntity.ok(message);
    }
}
