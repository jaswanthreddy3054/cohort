package com.cognizant.cohort.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "effort_log")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EffortLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cohort_code")
    private Cohort cohort;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_id")
    private Stakeholder stakeholder;

    private LocalDate logDate;
    private double hours;

    @Enumerated(EnumType.STRING)
    private Mode mode;

    private String virtualReason;
    private String areaOfWork;
    private String updatedBy;

    public enum Mode {
        VIRTUAL, IN_PERSON
    }
}