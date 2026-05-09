package com.pathology.repository;

import com.pathology.entity.PatientEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<PatientEntity, Long> {
}