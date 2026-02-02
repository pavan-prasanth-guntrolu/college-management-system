package com.project.college_management_system.controllers;

import com.project.college_management_system.entities.ProfessorEntity;
import com.project.college_management_system.entities.StudentEntity;
import com.project.college_management_system.entities.SubjectEntity;
import com.project.college_management_system.repositories.ProfessorRepository;
import com.project.college_management_system.repositories.StudentRepository;
import com.project.college_management_system.repositories.SubjectRepository;
import com.project.college_management_system.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    private final StudentRepository studentRepository;

    private final ProfessorRepository professorRepository;

    private final SubjectRepository subjectRepository;

    @GetMapping(path = "/test-student")
    public String sayHelloStudent(){
        return "Hi this is pavan prasanth from the student route";
    }

    @GetMapping
    public List<StudentEntity> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentEntity createStudent(@RequestBody StudentEntity student){
        return studentService.saveStudent(student);
    }

    @PutMapping("/{studentId}/professors/{professorId}")
    public StudentEntity assignProfessorToStudent(
            @PathVariable Long studentId,
            @PathVariable Long professorId
    ) {
        StudentEntity student = studentRepository.findById(studentId).get();
        ProfessorEntity professor = professorRepository.findById(professorId).get();
        student.getProfessors().add(professor);
        return studentRepository.save(student);
    }

    @PutMapping("/{studentId}/subjects/{subjectId}")
    public StudentEntity enrollStudentInSubject(
            @PathVariable Long studentId,
            @PathVariable Long subjectId
    ) {
        StudentEntity student = studentRepository.findById(studentId).get();
        SubjectEntity subject = subjectRepository.findById(subjectId).get();

        // Add Subject to Student
        student.getSubjects().add(subject);

        return studentRepository.save(student);
    }

}
