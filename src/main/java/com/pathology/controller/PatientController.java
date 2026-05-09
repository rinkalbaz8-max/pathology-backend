package com.pathology.controller;

import com.pathology.entity.PatientEntity;
import com.pathology.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin("*")
public class PatientController {

    @Autowired
    private PatientService service;

    @PostMapping
    public PatientEntity save(@RequestBody PatientEntity patient) {
        return service.save(patient);
    }

    @GetMapping
    public List<PatientEntity> getAll() {
        return service.getAll();
    }
}