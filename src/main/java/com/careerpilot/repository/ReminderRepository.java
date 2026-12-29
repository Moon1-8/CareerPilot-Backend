package com.careerpilot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerpilot.entity.Reminder;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    List<Reminder> findByUserEmail(String email);

    Optional<Reminder> findByIdAndUserEmail(Long id, String email);
}