package com.pathology.service;

import com.pathology.entity.PatientEntity;
import com.pathology.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    public PatientEntity save(PatientEntity patient) {
        return repository.save(patient);
    }

    public List<PatientEntity> getAll() {
        return repository.findAll();
    }
}