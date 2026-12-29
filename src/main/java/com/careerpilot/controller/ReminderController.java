package com.careerpilot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.careerpilot.entity.Reminder;
import com.careerpilot.service.ReminderService;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {

    @Autowired
    private ReminderService reminderService;

    // Add Reminder
    @PostMapping("/add")
    public ResponseEntity<Reminder> addReminder(
            @RequestBody Reminder reminder) {

        return ResponseEntity.ok(
                reminderService.addReminder(reminder));
    }

    // Get All Reminders
    @GetMapping("/all")
    public ResponseEntity<List<Reminder>> getAllReminders() {

        return ResponseEntity.ok(
                reminderService.getAllReminders());
    }

    // Get Reminder By ID
    @GetMapping("/{id}")
    public ResponseEntity<Reminder> getReminderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                reminderService.getReminderById(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Reminder> updateReminder(
            @PathVariable Long id,
            @RequestBody Reminder reminder) {

        return ResponseEntity.ok(
                reminderService.updateReminder(id, reminder));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReminder(@PathVariable Long id) {

        String message = reminderService.deleteReminder(id);

        return ResponseEntity.ok(message);
    }
}