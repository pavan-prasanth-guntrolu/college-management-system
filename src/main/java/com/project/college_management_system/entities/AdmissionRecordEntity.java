package com.project.college_management_system.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="AdmissionRecord")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdmissionRecordEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Integer fees;

    @OneToOne
    @JoinColumn(name = "student_id")
    @JsonIgnore
    private StudentEntity student;
}
