package com.cognizant.cohort.controller;

import com.cognizant.cohort.entity.Cohort;
import com.cognizant.cohort.service.CohortService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cohorts")
public class CohortController {

    private final CohortService cohortService;

    public CohortController(CohortService cohortService) {
        this.cohortService = cohortService;
    }

    @GetMapping
    public ResponseEntity<List<Cohort>> getAllCohorts() {
        return ResponseEntity.ok(cohortService.getAllCohorts());
    }

    @GetMapping("/{cohortCode}")
    public ResponseEntity<Cohort> getCohortByCode(@PathVariable String cohortCode) {
        Optional<Cohort> cohort = cohortService.getCohortByCode(cohortCode);
        return cohort.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cohort> createCohort(@RequestBody Cohort cohort) {
        return ResponseEntity.ok(cohortService.saveCohort(cohort));
    }

    @DeleteMapping("/{cohortCode}")
    public ResponseEntity<Void> deleteCohort(@PathVariable String cohortCode) {
        cohortService.deleteCohort(cohortCode);
        return ResponseEntity.noContent().build();
    }
}