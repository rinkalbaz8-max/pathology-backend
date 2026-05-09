package com.pathology.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pathology.entity.TestOrderDetailEntity;

public interface TestOrderDetailRepository extends JpaRepository<TestOrderDetailEntity, Long> {
}