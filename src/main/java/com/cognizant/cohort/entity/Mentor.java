package com.cognizant.cohort.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Mentor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String empId;
    private String email;
    private String skills;
    private String experience;
    
    // One mentor manages many cohorts
    @OneToMany(mappedBy = "mentor")
    private List<Cohort> cohorts;
}