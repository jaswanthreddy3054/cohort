package com.cognizant.cohort.repository;

import com.cognizant.cohort.entity.Mentor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MentorRepository extends JpaRepository<Mentor, Long> {
}