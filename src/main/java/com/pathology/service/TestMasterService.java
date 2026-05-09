package com.pathology.service;

import com.pathology.entity.TestMasterEntity;
import com.pathology.repository.TestMasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestMasterService {

    @Autowired
    private TestMasterRepository repository;

    public TestMasterEntity save(TestMasterEntity testMaster) {
        return repository.save(testMaster);
    }

    public List<TestMasterEntity> getAll() {
        return repository.findAll();
    }
}