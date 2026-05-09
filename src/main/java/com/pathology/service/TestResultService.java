package com.pathology.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pathology.dto.ResultEntryDTO;
import com.pathology.entity.TestOrderDetailEntity;
import com.pathology.entity.TestOrderEntity;
import com.pathology.entity.TestResultEntity;
import com.pathology.enums.OrderStatus;
import com.pathology.repository.TestOrderDetailRepository;
import com.pathology.repository.TestResultRepository;

@Service
public class TestResultService {

    @Autowired
    private TestResultRepository resultRepository;

    @Autowired
    private TestOrderDetailRepository detailRepository;

    public TestResultEntity saveResult(ResultEntryDTO dto) {

        TestOrderDetailEntity detail =
                detailRepository.findById(dto.getOrderDetailId())
                .orElseThrow(() ->
                        new RuntimeException("Order Detail not found"));

        // CHECK EXISTING RESULT
        TestResultEntity result =
                resultRepository
                        .findByOrderDetail(detail)
                        .orElse(new TestResultEntity());

        result.setOrderDetail(detail);
        result.setResultValue(dto.getResultValue());
        result.setRemarks(dto.getRemarks());

        return resultRepository.save(result);
    }
    
    public List<TestResultEntity> getResultsByOrder(Long orderId) {

        return resultRepository
                .findByOrderDetail_TestOrder_Id(orderId);
    }
    

}