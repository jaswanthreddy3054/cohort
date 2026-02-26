package com.cognizant.cohort.repository;

import com.cognizant.cohort.entity.CohortAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CohortAssignmentRepository extends JpaRepository<CohortAssignment, Long> {
}