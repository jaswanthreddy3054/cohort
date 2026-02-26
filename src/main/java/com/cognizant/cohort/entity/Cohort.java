package com.cognizant.cohort.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Formula;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cohort {

    @Id
    private String cohortCode;

    private String coachName;
    private String location;
    private LocalDate startDate;
    private LocalDate endDate;

    @Formula("(SELECT COUNT(*) FROM candidate c WHERE c.cohort_code = cohort_code)")
    private Integer activeGencCount;

    @OneToMany(mappedBy = "cohort", cascade = CascadeType.ALL)
    private List<Candidate> candidates;
}