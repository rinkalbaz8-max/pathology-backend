package com.pathology.controller;

import com.pathology.entity.TestMasterEntity;
import com.pathology.service.TestMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
@CrossOrigin("*")
public class TestMasterController {

    @Autowired
    private TestMasterService service;

    @PostMapping
    public TestMasterEntity save(@RequestBody TestMasterEntity testMaster) {
        return service.save(testMaster);
    }

    @GetMapping
    public List<TestMasterEntity> getAll() {
        return service.getAll();
    }
}