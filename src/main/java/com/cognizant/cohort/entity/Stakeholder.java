package com.cognizant.cohort.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stakeholder")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Stakeholder {

    @Id
    @Column(name = "emp_id")
    private String empId;

    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    private Type type;

    private boolean active;

    public enum Type {
        INTERNAL, EXTERNAL
    }
}