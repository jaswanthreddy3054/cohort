package com.cognizant.cohort.repository;

import com.cognizant.cohort.entity.EffortLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EffortLogRepository extends JpaRepository<EffortLog, Long> {
}