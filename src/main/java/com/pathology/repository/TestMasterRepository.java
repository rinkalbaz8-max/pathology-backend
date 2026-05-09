package com.pathology.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pathology.entity.TestMasterEntity;

public interface TestMasterRepository extends JpaRepository<TestMasterEntity, Long> {
	
}