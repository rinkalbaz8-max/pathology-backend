package com.pathology.controller;

import java.io.ByteArrayInputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pathology.dto.OrderRequestDTO;
import com.pathology.entity.TestOrderEntity;
import com.pathology.service.TestOrderService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class TestOrderController {

    @Autowired
    private TestOrderService service;


    @PostMapping
    public TestOrderEntity createOrder(@RequestBody OrderRequestDTO dto) {

        return service.createOrder(dto);
    }
    
    @GetMapping("/today")
    public List<TestOrderEntity> getTodayOrders() {
        return service.getTodayOrders();
    }
    
    @GetMapping("/{id}")
    public TestOrderEntity getOrderById(@PathVariable Long id) {

        return service.getOrderById(id);
    }
    
    @PutMapping("/{id}/complete")
    public TestOrderEntity completeOrder(
            @PathVariable Long id) {

        return service.completeOrder(id);
    }
    
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> downloadPdf(
            @PathVariable Long id) {

        byte[] pdf = service.generatePdf(id);

        return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=order_" + id + ".pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    
    @GetMapping("/all")
    public List<TestOrderEntity> getAllOrders() {

        return service.getAllOrders();
    }
}