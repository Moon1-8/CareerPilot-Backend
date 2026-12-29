package com.careerpilot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.careerpilot.entity.Interview;
import com.careerpilot.entity.User;
import com.careerpilot.repository.InterviewRepository;
import com.careerpilot.repository.UserRepository;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private UserRepository userRepository;

    public Interview addInterview(Interview interview) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        interview.setUser(user);

        return interviewRepository.save(interview);
    }
    
    public List<Interview> getAllInterviews() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return interviewRepository.findByUserEmail(email);
    }
    
    public Interview getInterviewById(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return interviewRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Interview not found"));
    }
    
    public Interview updateInterview(Long id, Interview updatedInterview) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Interview existingInterview = interviewRepository
                .findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        existingInterview.setCompanyName(updatedInterview.getCompanyName());
        existingInterview.setJobTitle(updatedInterview.getJobTitle());
        existingInterview.setInterviewRound(updatedInterview.getInterviewRound());
        existingInterview.setInterviewDate(updatedInterview.getInterviewDate());
        existingInterview.setInterviewTime(updatedInterview.getInterviewTime());
        existingInterview.setInterviewMode(updatedInterview.getInterviewMode());
        existingInterview.setMeetingLink(updatedInterview.getMeetingLink());
        existingInterview.setStatus(updatedInterview.getStatus());

        return interviewRepository.save(existingInterview);
    }
    
    public String deleteInterview(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Interview interview = interviewRepository
                .findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        interviewRepository.delete(interview);

        return "Interview deleted successfully!";
    }
}