package com.pathology.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pathology.entity.TestOrderDetailEntity;
import com.pathology.entity.TestResultEntity;

public interface TestResultRepository extends JpaRepository<TestResultEntity, Long> {
	
	List<TestResultEntity> findByOrderDetail_TestOrder_Id(Long orderId);
	
	Optional<TestResultEntity> findByOrderDetail(TestOrderDetailEntity detail);
}