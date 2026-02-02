package com.project.college_management_system.controllers;

import com.project.college_management_system.entities.AdmissionRecordEntity;
import com.project.college_management_system.entities.StudentEntity;
import com.project.college_management_system.repositories.AdmissionRecordRepository;
import com.project.college_management_system.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/admissions")
public class AdmissionRecordController {

    private final AdmissionRecordRepository admissionRecordRepository;

    private final StudentRepository studentRepository;

    @PostMapping
    public AdmissionRecordEntity createAdmission(@RequestParam(name = "studentId") Long id, @RequestBody AdmissionRecordEntity admissionRecord){
        StudentEntity student=studentRepository.findById(id).orElse(null);

        admissionRecord.setStudent(student);

        return admissionRecordRepository.save(admissionRecord);
    }
}
