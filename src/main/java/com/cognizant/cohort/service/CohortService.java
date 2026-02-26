package com.cognizant.cohort.service;

import com.cognizant.cohort.entity.Cohort;
import com.cognizant.cohort.repository.CohortRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CohortService {

    private final CohortRepository cohortRepository;

    public CohortService(CohortRepository cohortRepository) {
        this.cohortRepository = cohortRepository;
    }

    @Transactional(readOnly = true)
    public List<Cohort> getAllCohorts() {
        return cohortRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Cohort> getCohortByCode(String cohortCode) {
        return cohortRepository.findById(cohortCode);
    }

    @Transactional
    public Cohort saveCohort(Cohort cohort) {
        return cohortRepository.save(cohort);
    }

    @Transactional
    public void deleteCohort(String cohortCode) {
        cohortRepository.deleteById(cohortCode);
    }
}