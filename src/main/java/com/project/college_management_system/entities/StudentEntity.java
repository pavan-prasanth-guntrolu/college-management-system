package com.project.college_management_system.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @OneToOne(mappedBy = "student",cascade = CascadeType.ALL)
    private AdmissionRecordEntity admissionRecord;

    @ManyToMany
    @JoinTable(name = "student_professor",joinColumns=@JoinColumn(name = "student_id"),inverseJoinColumns = @JoinColumn(name = "professor_id"))
    private List<ProfessorEntity> professors = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "student_subject",joinColumns = @JoinColumn(name="student_id"),inverseJoinColumns = @JoinColumn(name = "subject_id"))
    private List<SubjectEntity> subjects=new ArrayList<>();

}
