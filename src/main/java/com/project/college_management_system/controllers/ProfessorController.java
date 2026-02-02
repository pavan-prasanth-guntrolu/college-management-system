package com.project.college_management_system.controllers;


import com.project.college_management_system.entities.ProfessorEntity;
import com.project.college_management_system.entities.SubjectEntity;
import com.project.college_management_system.repositories.ProfessorRepository;
import com.project.college_management_system.repositories.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/professors")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorRepository professorRepository;
    private final SubjectRepository subjectRepository;

    @GetMapping
    public List<ProfessorEntity> getAllProfessors(){
        return professorRepository.findAll();
    }

    @PostMapping
    public ProfessorEntity createProfessor(@RequestBody ProfessorEntity professor){
        return professorRepository.save(professor);
    }

    @PostMapping("/{professorId}/subject")
    public SubjectEntity addSubjectToProfessor(@PathVariable Long professorId,@RequestBody SubjectEntity subject){
        ProfessorEntity professor=professorRepository.findById(professorId).orElse(null);

        subject.setProfessor(professor);

        return subjectRepository.save(subject);
    }
}
