package com.pathology.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pathology.entity.TestOrderEntity;

public interface TestOrderRepository extends JpaRepository<TestOrderEntity, Long> {
	
	List<TestOrderEntity> findByOrderDateBetween(LocalDateTime start,LocalDateTime end);
}	