package com.project.college_management_system.repositories;

import com.project.college_management_system.entities.AdmissionRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecordEntity,Long> {
}
