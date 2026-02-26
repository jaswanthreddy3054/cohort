package com.cognizant.cohort.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "cohort_assignment")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CohortAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cohort_code")
    private Cohort cohort;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_id")
    private Stakeholder stakeholder;

    @Enumerated(EnumType.STRING)
    private Role role;

    private LocalDate assignedDate;
    private LocalDate unassignedDate;
    private boolean isActive;

    public enum Role {
        TECH_TRAINER, MENTOR, BUDDY_MENTOR, BH_TRAINER
    }
}