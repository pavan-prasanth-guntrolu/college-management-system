package com.project.college_management_system.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "professor")
@Getter
@Setter
@NoArgsConstructor
public class ProfessorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String title;

    @OneToMany(mappedBy = "professor",cascade=CascadeType.ALL)
    private List<SubjectEntity> subjects=new ArrayList<SubjectEntity>();

    @ManyToMany(mappedBy = "professors")
    @JsonIgnore
    private List<StudentEntity> students = new ArrayList<>();

}
