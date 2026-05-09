package com.pathology.service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.pathology.dto.OrderRequestDTO;
import com.pathology.entity.PatientEntity;
import com.pathology.entity.TestMasterEntity;
import com.pathology.entity.TestOrderDetailEntity;
import com.pathology.entity.TestOrderEntity;
import com.pathology.enums.OrderStatus;
import com.pathology.repository.PatientRepository;
import com.pathology.repository.TestMasterRepository;
import com.pathology.repository.TestOrderRepository;


@Service
public class TestOrderService {

    @Autowired
    private TestOrderRepository orderRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private TestMasterRepository testRepository;

    public TestOrderEntity createOrder(OrderRequestDTO dto) {

        PatientEntity patient = patientRepository
                .findById(dto.getPatientId())
                .orElseThrow();

        List<TestOrderDetailEntity> details = new ArrayList<>();

        double total = 0;

        TestOrderEntity order = new TestOrderEntity();

        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);
        order.setPatient(patient);

        for(Long testId : dto.getTestIds()) {

            TestMasterEntity test = testRepository
                    .findById(testId)
                    .orElseThrow();

            total += test.getPrice();

            TestOrderDetailEntity detail = new TestOrderDetailEntity();

            detail.setTestOrder(order);
            detail.setTestMaster(test);

            details.add(detail);
        }

        order.setTotalAmount(total);
        order.setOrderDetails(details);

        return orderRepository.save(order);
    }
    
    public List<TestOrderEntity> getTodayOrders() {

        LocalDateTime start =
                LocalDateTime.now().toLocalDate().atStartOfDay();

        LocalDateTime end =
                LocalDateTime.now().toLocalDate().atTime(23,59,59);

        return orderRepository.findByOrderDateBetween(start, end);
    }
    
    public TestOrderEntity getOrderById(Long id) {

        return orderRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }
    
    public TestOrderEntity completeOrder(Long id) {

        TestOrderEntity order =orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(OrderStatus.COMPLETED);

        return orderRepository.save(order);
    }
    
    
    
	public byte[] generatePdf(Long orderId) {

		TestOrderEntity order = orderRepository.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found"));

		try {

			ByteArrayOutputStream out = new ByteArrayOutputStream();

			com.lowagie.text.Document document = new com.lowagie.text.Document();

			PdfWriter.getInstance(document, out);

			document.open();

			// =========================
			// TITLE
			// =========================

			Paragraph title = new Paragraph("Lab Test Order Report");

			document.add(title);

			document.add(new Paragraph(" "));

			// =========================
			// ORDER DETAILS
			// =========================

			document.add(new Paragraph("Order ID: " + order.getId()));

			document.add(new Paragraph("Patient: " + order.getPatient().getPatientName()));

			document.add(new Paragraph("Status: " + order.getStatus()));

			document.add(new Paragraph("Total Amount: ₹" + order.getTotalAmount()));

			document.add(new Paragraph(" "));

			// =========================
			// TABLE
			// =========================

			com.lowagie.text.Table table = new com.lowagie.text.Table(3);

			table.addCell("Test Code");
			table.addCell("Test Name");
			table.addCell("Price");

			for (TestOrderDetailEntity detail : order.getOrderDetails()) {

				table.addCell(detail.getTestMaster().getTestCode());

				table.addCell(detail.getTestMaster().getTestName());

				table.addCell("₹" + detail.getTestMaster().getPrice());
			}

			document.add(table);

			document.close();

			return out.toByteArray();

		} catch (Exception e) {

			throw new RuntimeException("Failed to generate PDF", e);
		}
	}
	
	public List<TestOrderEntity> getAllOrders() {

	    return orderRepository.findAll();
	}
}