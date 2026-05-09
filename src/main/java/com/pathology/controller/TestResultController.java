package com.pathology.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pathology.dto.ResultEntryDTO;
import com.pathology.entity.TestResultEntity;
import com.pathology.service.TestResultService;

@RestController
@RequestMapping("/api/results")
@CrossOrigin("*")
public class TestResultController {

    @Autowired
    private TestResultService service;

    @PostMapping
    public TestResultEntity saveResult(@RequestBody ResultEntryDTO dto) {

        return service.saveResult(dto);
    }
    
    @GetMapping("/order/{orderId}")
    public List<TestResultEntity> getResultsByOrder(
            @PathVariable Long orderId) {

        return service.getResultsByOrder(orderId);
    }
    
  
}