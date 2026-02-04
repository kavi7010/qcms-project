package com.qc.qcmanagement.controller;

import com.qc.qcmanagement.model.Inspection;
import com.qc.qcmanagement.service.InspectionService;
import com.qc.qcmanagement.repository.InspectionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/inspections")
public class InspectionController {

    private final InspectionService service;
    private final InspectionRepository repository;

    public InspectionController(InspectionService service, InspectionRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    // --- POST: Upload inspection ---
    @PostMapping("/upload")
    public ResponseEntity<Inspection> uploadInspection(
            @RequestParam String batchNumber,
            @RequestParam String productName,
            @RequestParam String notes,
            @RequestParam MultipartFile file) {

        Inspection inspection = service.saveInspection(batchNumber, productName, notes, file);
        return ResponseEntity.ok(inspection);
    }

    // --- GET: List all inspections ---
    @GetMapping
    public List<Inspection> getAllInspections() {
        return repository.findAll();
    }
}
