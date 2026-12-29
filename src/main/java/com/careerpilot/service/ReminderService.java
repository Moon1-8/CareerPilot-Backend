package com.careerpilot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.careerpilot.entity.Reminder;
import com.careerpilot.entity.User;
import com.careerpilot.repository.ReminderRepository;
import com.careerpilot.repository.UserRepository;

@Service
public class ReminderService {

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private UserRepository userRepository;

    // Add Reminder
    public Reminder addReminder(Reminder reminder) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        reminder.setUser(user);

        return reminderRepository.save(reminder);
    }

    // Get All Reminders
    public List<Reminder> getAllReminders() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return reminderRepository.findByUserEmail(email);
    }

    // Get Reminder By ID
    public Reminder getReminderById(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return reminderRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));
    }
    
    public Reminder updateReminder(Long id, Reminder updatedReminder) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Reminder existingReminder = reminderRepository
                .findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        existingReminder.setTitle(updatedReminder.getTitle());
        existingReminder.setDescription(updatedReminder.getDescription());
        existingReminder.setReminderDate(updatedReminder.getReminderDate());
        existingReminder.setReminderTime(updatedReminder.getReminderTime());
        existingReminder.setStatus(updatedReminder.getStatus());

        return reminderRepository.save(existingReminder);
    }
    
    public String deleteReminder(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Reminder reminder = reminderRepository
                .findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Reminder not found"));

        reminderRepository.delete(reminder);

        return "Reminder deleted successfully!";
    }
}