package com.qc.qcmanagement.service;
import com.qc.qcmanagement.model.Inspection;

import com.qc.qcmanagement.repository.InspectionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


@Service
public class InspectionService {

    private final InspectionRepository repository;

    public InspectionService(InspectionRepository repository) {
        this.repository = repository;
    }

    public Inspection saveInspection(String batch, String product, String notes, MultipartFile file) {
        // Fake defect detection logic for now
        Inspection inspection = new Inspection();
        inspection.setBatchNumber(batch);
        inspection.setProductName(product);
        inspection.setNotes(notes);
        inspection.setDefectType("Scratch");
        inspection.setConfidence(92.5);
        return repository.save(inspection);
    }
}
