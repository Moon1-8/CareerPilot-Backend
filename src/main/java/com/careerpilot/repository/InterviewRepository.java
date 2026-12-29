package com.careerpilot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerpilot.entity.Interview;

public interface InterviewRepository extends JpaRepository<Interview, Long> {

    List<Interview> findByUserEmail(String email);

    Optional<Interview> findByIdAndUserEmail(Long id, String email);

}
